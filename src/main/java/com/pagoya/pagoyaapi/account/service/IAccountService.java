package com.pagoya.pagoyaapi.account.service;

import com.pagoya.pagoyaapi.account.model.Account;

public interface IAccountService {
    Account create(Account account);
    Account findByAccountNumber(String accountNumber);
}
