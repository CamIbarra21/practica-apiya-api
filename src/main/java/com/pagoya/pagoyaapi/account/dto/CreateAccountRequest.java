package com.pagoya.pagoyaapi.account.dto;

import com.pagoya.pagoyaapi.account.model.AccountType;
import jakarta.validation.constraints.NotNull;

public record CreateAccountRequest(
        @NotNull(message = "El tipo de cuenta es obligatorio")
        AccountType type,

        @NotNull(message = "El dni de cliente es obligatorio")
        String customerDni
) {
}
