package com.pagoya.pagoyaapi.account.controller;

import com.pagoya.pagoyaapi.account.dto.AccountBalanceResponse;
import com.pagoya.pagoyaapi.account.dto.AccountResponse;
import com.pagoya.pagoyaapi.account.dto.CreateAccountRequest;
import com.pagoya.pagoyaapi.account.dto.UpdateAccountAmountRequest;
import com.pagoya.pagoyaapi.account.model.Account;
import com.pagoya.pagoyaapi.account.service.IAccountService;
import com.pagoya.pagoyaapi.shared.pagination.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final IAccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest account) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.create(account));
    }

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<AccountBalanceResponse> getBalance(@PathVariable String accountNumber) {
        return ResponseEntity.ok(accountService.getBalance(accountNumber));
    }

    @GetMapping("/customer/{customerDni}")
    public ResponseEntity<PageResponse<AccountResponse>> findByCustomer(
            @PathVariable String customerDni,
            @PageableDefault(size = 10, sort = "id") Pageable pageable
    ) {
        return ResponseEntity.ok(PageResponse.from(accountService.findByCustomer(customerDni, pageable)));
    }

    @PutMapping("/balance")
    public ResponseEntity<AccountBalanceResponse> updateBalance(@Valid @RequestBody UpdateAccountAmountRequest request) {
        return ResponseEntity.ok(accountService.updateBalance(request));
    }
}
