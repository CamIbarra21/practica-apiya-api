package com.pagoya.pagoyaapi.transfer.service;

import com.pagoya.pagoyaapi.transfer.model.Transfer;

import java.util.List;

public interface ITransferService {
    Transfer transfer(Transfer transfer);
    List<Transfer> findByAccountNumber(String accountNumber);
}
