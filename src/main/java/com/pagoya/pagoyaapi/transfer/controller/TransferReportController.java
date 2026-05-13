package com.pagoya.pagoyaapi.transfer.controller;

import com.pagoya.pagoyaapi.transfer.dto.TransferByCurrencyReport;
import com.pagoya.pagoyaapi.transfer.dto.TransferByDayReport;
import com.pagoya.pagoyaapi.transfer.dto.TransferByStatusReport;
import com.pagoya.pagoyaapi.transfer.service.ITransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/transfers/reports")
@RequiredArgsConstructor

public class TransferReportController {
    private final ITransferService transferService;

    @GetMapping("/by-currency")
    public List<TransferByCurrencyReport> byCurrency() {
        return transferService.reportByCurrency();
    }

    @GetMapping("/by-day")
    public List<TransferByDayReport> byDay(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        return transferService.reportByDay(from, to);
    }

    @GetMapping("by-status")
    public List<TransferByStatusReport> byStatus() {
        return transferService.reportByStatus();
    }
}
