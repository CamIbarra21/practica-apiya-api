package com.pagoya.pagoyaapi.account.service;

import com.pagoya.pagoyaapi.account.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IAccountService {
    AccountResponse create(CreateAccountRequest account);
    AccountBalanceResponse getBalance(String accountNumber);
    Page<AccountResponse> findByCustomer(String customerDni, Pageable pageable);
    List<AccountSummaryReport> reportSummary();
    AccountBalanceResponse updateBalance(UpdateAccountAmountRequest request);
}
