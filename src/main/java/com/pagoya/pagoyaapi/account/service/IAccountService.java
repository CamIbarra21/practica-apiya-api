package com.pagoya.pagoyaapi.account.service;

import com.pagoya.pagoyaapi.account.dto.AccountBalanceResponse;
import com.pagoya.pagoyaapi.account.dto.AccountResponse;
import com.pagoya.pagoyaapi.account.dto.AccountSummaryReport;
import com.pagoya.pagoyaapi.account.dto.CreateAccountRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IAccountService {
    AccountResponse create(CreateAccountRequest account);
    AccountBalanceResponse getBalance(String accountNumber);
    Page<AccountResponse> findByCustomer(String customerDni, Pageable pageable);
    List<AccountSummaryReport> reportSummary();
}
