package com.pagoya.pagoyaapi.account.service;

import com.pagoya.pagoyaapi.account.dto.AccountBalanceResponse;
import com.pagoya.pagoyaapi.account.dto.AccountResponse;
import com.pagoya.pagoyaapi.account.dto.AccountSummaryReport;
import com.pagoya.pagoyaapi.account.dto.CreateAccountRequest;
import com.pagoya.pagoyaapi.account.mapper.AccountMapper;
import com.pagoya.pagoyaapi.account.model.Account;
import com.pagoya.pagoyaapi.account.model.AccountStatus;
import com.pagoya.pagoyaapi.account.repository.AccountRepository;
import com.pagoya.pagoyaapi.customer.model.Customer;
import com.pagoya.pagoyaapi.customer.repository.CustomerRepository;
import com.pagoya.pagoyaapi.shared.exception.BusinessRuleException;
import com.pagoya.pagoyaapi.shared.exception.DuplicateAccountTypeException;
import com.pagoya.pagoyaapi.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public AccountResponse create(CreateAccountRequest accountRequest) {
        if (accountRequest.customerDni() == null)
        {
            throw new BusinessRuleException("El cliente es obligatorio");
        }
        Customer customer = customerRepository.findByDni(accountRequest.customerDni())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente con DNI " + accountRequest.customerDni() + " no encontrado"));

        // RN-07: Un cliente no puede tener dos cuentas del mismo tipo
        if
        (accountRepository.existsByCustomer_DniAndType(accountRequest.customerDni(),
                accountRequest.type())) {
            throw new DuplicateAccountTypeException();
        }

        Account account = Account.builder()
                        .accountNumber(UUID.randomUUID().toString().substring(0,12).toUpperCase())
                        .balance(BigDecimal.ZERO)
                        .status(AccountStatus.ACTIVE)
                        .type(accountRequest.type())
                        .customer(customer)
                        .build();

        return accountMapper.toResponse(accountRepository.save(account));
    }

    @Override
    public AccountBalanceResponse getBalance(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .map(accountMapper::toBalance)
                .orElseThrow(() -> new ResourceNotFoundException("cuenta " + accountNumber + " no encontrada"));
    }

    @Override
    public Page<AccountResponse> findByCustomer(String customerDni, Pageable pageable) {
        return accountRepository.findByCustomer_Dni(customerDni, pageable)
                .map(accountMapper::toResponse);
    }

    @Override
    public List<AccountSummaryReport> reportSummary() {
        return accountRepository.reportSummaryRaw().stream()
                .map(r -> new AccountSummaryReport(
                        (String) r[0],
                        (String) r[1],
                        ((Number) r[2]).longValue(),
                        (BigDecimal) r[3]))
                .toList();
    }
}
