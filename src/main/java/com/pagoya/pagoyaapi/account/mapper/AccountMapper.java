package com.pagoya.pagoyaapi.account.mapper;

import com.pagoya.pagoyaapi.account.dto.AccountResponse;
import com.pagoya.pagoyaapi.account.dto.CreateAccountRequest;
import com.pagoya.pagoyaapi.account.model.Account;
import com.pagoya.pagoyaapi.account.dto.AccountBalanceResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    @Mapping(target = "id", ignore = true)
    Account toEntity(CreateAccountRequest request);

    @Mapping(target = "customerId", source = "customer.id")
    AccountResponse toResponse(Account account);

    AccountBalanceResponse toBalance(Account account);
}
