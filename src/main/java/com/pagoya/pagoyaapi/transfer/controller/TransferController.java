package com.pagoya.pagoyaapi.transfer.controller;

import com.pagoya.pagoyaapi.transfer.model.Transfer;
import com.pagoya.pagoyaapi.transfer.service.ITransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/transfers")
@RequiredArgsConstructor

public class TransferController {
    private final ITransferService transferService;

    @PostMapping
    public ResponseEntity<Transfer> transfer(@RequestBody Transfer transfer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                transferService.transfer(transfer));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<Transfer>> findByAccountNumber(@PathVariable String accountNumber) {
        return ResponseEntity.ok(transferService.findByAccountNumber(accountNumber));
    }
}
