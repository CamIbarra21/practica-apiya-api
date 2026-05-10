package com.pagoya.pagoyaapi.account.dto;

import com.pagoya.pagoyaapi.account.model.AccountStatus;
import com.pagoya.pagoyaapi.account.model.AccountType;

import java.math.BigDecimal;

public record AccountResponse(
        Long id,
        String accountNumber,
        BigDecimal balance,
        AccountStatus status,
        AccountType type,
        Long customerId
) {
}
