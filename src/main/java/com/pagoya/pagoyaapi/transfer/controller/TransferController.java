package com.pagoya.pagoyaapi.transfer.controller;

import com.pagoya.pagoyaapi.shared.pagination.PageResponse;
import com.pagoya.pagoyaapi.transfer.dto.*;
import com.pagoya.pagoyaapi.transfer.model.Transfer;
import com.pagoya.pagoyaapi.transfer.service.ITransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("api/transfers")
@RequiredArgsConstructor

public class TransferController {
    private final ITransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody CreateTransferRequest transfer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                transferService.transfer(transfer));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<PageResponse<TransferResponse>> findByAccountNumber(
            @PathVariable String accountNumber,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable
    ) {
        return ResponseEntity.ok(PageResponse.from(transferService.findByAccountNumber(accountNumber, pageable)));
    }
}
