package com.pagoya.pagoyaapi.billing.dto;

import java.math.BigDecimal;

public record BillingByCategoryResponse(
        String category,
        Long count,
        BigDecimal totalAmount
) {
}
