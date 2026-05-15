package com.pagoya.pagoyaapi.billing.dto;

import com.pagoya.pagoyaapi.billing.model.BillingStatus;
import com.pagoya.pagoyaapi.billing.model.ServiceProvider;
import com.pagoya.pagoyaapi.customer.model.Customer;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateBillingRequest(
        @NotBlank(message = "El código de billing es obligatorio)")
        @Size(max = 50)
        String billCode,

        @NotNull(message = "El monto es obligatorio")
        @DecimalMin(value = "0.01", message = "El monto debe ser mayor a S/.0.01")
        @DecimalMax(value = "5000.00", message = "El motno máximo es de S/.5000.0")
        BigDecimal amount,

        @NotNull(message = "El cliente es obligatorio")
        Long customerId,

        @NotNull(message = "El servicio a pagar es obligatorio")
        Long serviceProviderId
) {
}
