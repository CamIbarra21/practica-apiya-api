package com.pagoya.pagoyaapi.transfer.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransferByDayReport(
        LocalDate day,
        Long totalTransfers,
        BigDecimal totalAmount
) {
}
