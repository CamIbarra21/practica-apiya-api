package com.pagoya.pagoyaapi.transfer.service;

import com.pagoya.pagoyaapi.transfer.dto.*;
import com.pagoya.pagoyaapi.transfer.model.Transfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface ITransferService {
    TransferResponse transfer(CreateTransferRequest transfer);
    Page<TransferResponse> findByAccountNumber(String accountNumber, Pageable pageable);
    List<TransferByCurrencyReport> reportByCurrency();
    List<TransferByDayReport> reportByDay(LocalDate from, LocalDate to);
    List<TransferByStatusReport> reportByStatus();
}
