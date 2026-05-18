package com.pagoya.pagoyaapi.transfer.service;

import com.pagoya.pagoyaapi.account.model.Account;
import com.pagoya.pagoyaapi.account.model.AccountStatus;
import com.pagoya.pagoyaapi.account.repository.AccountRepository;
import com.pagoya.pagoyaapi.shared.exception.*;
import com.pagoya.pagoyaapi.transfer.dto.*;
import com.pagoya.pagoyaapi.transfer.mapper.TransferMapper;
import com.pagoya.pagoyaapi.transfer.model.Transfer;
import com.pagoya.pagoyaapi.transfer.model.TransferStatus;
import com.pagoya.pagoyaapi.transfer.repository.TransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TransferService implements ITransferService{
    private final TransferRepository transferRepository;
    private final AccountRepository accountRepository;
    private final TransferMapper transferMapper;
    private final RestTemplate restTemplate;

    @Override
    @Transactional
    public TransferResponse transfer(CreateTransferRequest transferRequest) {
        /*
        if (transferRequest.sourceAccountNumber() == null) {
            throw new ResourceNotFoundException("La cuenta origen es obligatoria");
        }
        if (transferRequest.targetAccountNumber() == null) {
            throw new ResourceNotFoundException("La cuenta destino es obligatoria");
        }*/
        String sourceNumber = transferRequest.sourceAccountNumber();
        String targetNumber = transferRequest.targetAccountNumber();

        // RN-10: No se puede transferir a la misma cuenta de origen
        if (sourceNumber.equals(targetNumber)) {
            throw new SameAccountTransferException();
        }

        // RN-09: El monto minimo es S/. 1.00
        /*
        if (transferRequest.amount().compareTo(BigDecimal.ONE) < 0) {
            throw new BusinessRuleException("El monto minimo de transferencia es S/.1.00");
        }*/
        Account source = accountRepository.findByAccountNumber(sourceNumber)
                .orElseThrow(() -> new RuntimeException("Cuenta origen no encontrada"));
        Account target = accountRepository.findByAccountNumber(targetNumber)
                .orElseThrow(() -> new RuntimeException("Cuenta destino no encontrada"));

        // RN-05: La cuenta origen debe estar activa
        if (source.getStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotOperativeException();
        }

        // RN-11: Validar saldo antes de consultar tipo de cambio
        if (source.getBalance().compareTo(transferRequest.amount()) < 0) {
            throw new InsufficientBalanceException();
        }
        BigDecimal finalAmount = transferRequest.amount();
        BigDecimal rate = null;

        // RN-12: Calcular monto con tipo de cambio del momento
        if (transferRequest.currency() != null && !transferRequest.currency().equals("PEN")) {
            rate = getExchangeRate(transferRequest.currency());
            finalAmount = transferRequest.amount().multiply(rate);
        }
        source.setBalance(source.getBalance().subtract(transferRequest.amount()));
        target.setBalance(target.getBalance().add(finalAmount));
        accountRepository.save(source);
        accountRepository.save(target);

        Transfer transfer = Transfer.builder()
                .sourceAccount(source)
                .targetAccount(target)
                .amount(transferRequest.amount())
                .currency(transferRequest.currency())
                .exchangeRate(rate)
                .status(TransferStatus.COMPLETED)
                .createdAt(LocalDateTime.now())
                .build();

        // RN-14: Registrar fecha, hora y tipo de cambio
        //transfer.setSourceAccount(source);
        //transfer.setTargetAccount(target);
        //transfer.setExchangeRate(rate);
        //transfer.setStatus(TransferStatus.COMPLETED);
        //transfer.setCreatedAt(LocalDateTime.now());

        // transferRepository.save(transfer)
        return transferMapper.toResponse(transferRepository.save(transfer));
    }

    private BigDecimal getExchangeRate(String currency) {
        String url = "https://api.frankfurter.dev/v2/rates?base=PEN&quotes=" + currency;
        Map response = restTemplate.getForObject(url, Map.class);
        Map rates = (Map) response.get("rates");
        return new BigDecimal(rates.get(currency).toString());
    }

    /*
    @Override
    public List<TransferResponse> findByAccountNumber(String accountNumber) {
        return transferRepository.findBySourceAccount_AccountNumber(accountNumber);
    }*/

    @Override
    public Page<TransferResponse> findByAccountNumber(String accountNumber, Pageable pageable) {
        return transferRepository.findBySourceAccount_AccountNumber(accountNumber, pageable)
                .map(transferMapper::toResponse);
    }

    @Override
    public List<TransferByCurrencyReport> reportByCurrency() {
        return transferRepository.reportByCurrencyRaw().stream()
                .map(r -> new TransferByCurrencyReport(
                        (String) r[0],
                        ((Number) r[1]).longValue(),
                        (BigDecimal) r[2]))
                .toList();
    }

    @Override
    public List<TransferByDayReport> reportByDay(LocalDate from, LocalDate to) {
        return transferRepository.reportByDayRaw(java.sql.Date.valueOf(from), java.sql.Date.valueOf(to)).stream()
                .map(r -> new TransferByDayReport(
                        ((java.sql.Date) r[0]).toLocalDate(),
                        ((Number) r[1]).longValue(),
                        (BigDecimal) r[2]))
                .toList();
    }

    @Override
    public List<TransferByStatusReport> reportByStatus() {
        return transferRepository.reportByStatusRaw().stream()
                .map(r -> new TransferByStatusReport(
                        (String) r[0],
                        ((Number) r[1]).longValue()))
                .toList();
    }
}
