package com.pagoya.pagoyaapi.customer.mapper;

import com.pagoya.pagoyaapi.customer.dto.CreateCustomerRequest;
import com.pagoya.pagoyaapi.customer.dto.CustomerResponse;
import com.pagoya.pagoyaapi.customer.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(target = "id", ignore = true)
    Customer toEntity(CreateCustomerRequest request);

    @Mapping(target = "userId", source = "user.id")
    CustomerResponse toResponse(Customer customer);
}
