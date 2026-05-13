package com.pagoya.pagoyaapi.transfer.dto;

public record TransferByStatusReport(
        String status,
        Long countTransfers
) {
}
