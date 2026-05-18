package com.pagoya.pagoyaapi.billing.dto;

import com.pagoya.pagoyaapi.billing.model.BillingStatus;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BillingResponse(
        Long id,
        String billCode,
        BigDecimal amount,
        BillingStatus status,
        LocalDateTime paidAt,
        String serviceProviderName
) {
}
