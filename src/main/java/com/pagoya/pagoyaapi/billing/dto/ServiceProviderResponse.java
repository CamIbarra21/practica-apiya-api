package com.pagoya.pagoyaapi.billing.dto;

import com.pagoya.pagoyaapi.billing.model.ServiceProviderCategory;

public record ServiceProviderResponse(
        Long id,
        String name,
        ServiceProviderCategory category,
        Boolean active
) {
}
