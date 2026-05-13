package com.pagoya.pagoyaapi.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateCustomerRequest(
        @NotBlank(message = "El nombre compelto es obligatorio")
        @Size(max = 100)
        String fullName,

        @NotBlank(message = "El DNI es obligatorio")
        @Pattern(regexp = "\\d{8}", message = "El telefono debe tener 8 digitos")
        String dni,

        //@NotBlank(message = "El número de celular es obligatorio")
        @Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos")
        String phone,

        @NotNull(message = "El userId es obligatorio")
        Long userId
) {
}
