package com.pagoya.pagoyaapi.billing.mapper;

import com.pagoya.pagoyaapi.billing.dto.BillingResponse;
import com.pagoya.pagoyaapi.billing.dto.CreateBillingRequest;
import com.pagoya.pagoyaapi.billing.model.Billing;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BillingMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "paidAt", ignore = true)
    Billing toEntity(CreateBillingRequest request);

    @Mapping(target = "serviceProviderName", source = "serviceProvider.name")
    //@Mapping(target = "status", expression = "java(billing.getStatus().name())")
    BillingResponse toResponse(Billing billing);
}
