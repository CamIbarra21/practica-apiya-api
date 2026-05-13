package com.pagoya.pagoyaapi.transfer.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record CreateTransferRequest(
        @NotBlank(message = "El numero de cuenta de origen es obligatoria")
        String sourceAccountNumber,

        @NotBlank(message = "El numero de cuenta de destino es obligatoria")
        String targetAccountNumber,

        @NotNull(message = "El mondo de transferencia es obligatorio")
        @DecimalMin(value = "1.00", message = "El mondo debe ser mayor a S/1.0.")
        BigDecimal amount,

        @NotBlank(message = "El tipo de moneda es obligatorio")
        @Pattern(regexp = "PEN|USD|EUR|GBP", message = "la moneda debe ser PEN, USD, EUR o GBP")
        String currency
) {
}
