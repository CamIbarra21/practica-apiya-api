package com.pagoya.pagoyaapi.transfer.mapper;

import com.pagoya.pagoyaapi.transfer.dto.CreateTransferRequest;
import com.pagoya.pagoyaapi.transfer.dto.TransferResponse;
import com.pagoya.pagoyaapi.transfer.model.Transfer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransferMapper {
    @Mapping(target = "id", ignore = true)
    Transfer toEntity(CreateTransferRequest request);

    @Mapping(target = "sourceAccountNumber", source = "sourceAccount.accountNumber")
    @Mapping(target = "targetAccountNumber", source = "targetAccount.accountNumber")
    TransferResponse toResponse(Transfer transfer);
}
