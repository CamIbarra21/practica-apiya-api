package com.pagoya.pagoyaapi.account.controller;

import com.pagoya.pagoyaapi.account.dto.AccountSummaryReport;
import com.pagoya.pagoyaapi.account.service.IAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/accounts/reports")
@RequiredArgsConstructor
public class AccountReportController {
    private final IAccountService accountService;

    @GetMapping("/summary")
    public List<AccountSummaryReport> summary() {
        return accountService.reportSummary();
    }
}
