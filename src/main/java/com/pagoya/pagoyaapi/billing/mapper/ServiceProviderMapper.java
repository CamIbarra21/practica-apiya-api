package com.pagoya.pagoyaapi.billing.mapper;

import com.pagoya.pagoyaapi.billing.dto.CreateServiceProviderRequest;
import com.pagoya.pagoyaapi.billing.dto.ServiceProviderResponse;
import com.pagoya.pagoyaapi.billing.model.ServiceProvider;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServiceProviderMapper {
    @Mapping(target = "id", ignore = true)
    ServiceProvider toEntity(CreateServiceProviderRequest request);

    //@Mapping(target = "category", expression = "java(p.getCategory().name())")
    ServiceProviderResponse toResponse(ServiceProvider serviceProvider);
}
