package com.pagoya.pagoyaapi.billing.dto;

import com.pagoya.pagoyaapi.billing.model.ServiceProviderCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateServiceProviderRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name,

        @NotNull(message = "La categoría es obligatoria")
        ServiceProviderCategory category
) {
}
