package com.pagoya.pagoyaapi.account.dto;

import com.pagoya.pagoyaapi.account.model.AccountType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UpdateAccountAmountRequest(
        @NotNull(message = "El monto a ingresar es obligatorio")
        @DecimalMin(value = "0.0", message = "El monto minimo a ingresar es S/. 0")
        BigDecimal amount,

        @NotBlank(message = "El numero de cuenta a depositar es obligatorio")
        String accountNumber
) {
}
