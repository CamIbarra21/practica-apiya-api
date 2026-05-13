package com.pagoya.pagoyaapi.transfer.dto;

import java.math.BigDecimal;

public record TransferByCurrencyReport(
        String currency,
        Long totalTransfers,
        BigDecimal totalAmount
) {
}
