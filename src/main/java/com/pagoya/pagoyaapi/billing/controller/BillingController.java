package com.pagoya.pagoyaapi.billing.controller;

import com.pagoya.pagoyaapi.billing.dto.BillingByCategoryResponse;
import com.pagoya.pagoyaapi.billing.dto.BillingResponse;
import com.pagoya.pagoyaapi.billing.dto.CreateBillingRequest;
import com.pagoya.pagoyaapi.billing.service.IBillingService;
import com.pagoya.pagoyaapi.shared.pagination.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/billings")
@RequiredArgsConstructor
public class BillingController {
    private final IBillingService billingService;

    @PostMapping
    public ResponseEntity<BillingResponse> create(@Valid @RequestBody CreateBillingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                billingService.create(request)
        );
    }

    @GetMapping("/customers/{customer_id}")
    public ResponseEntity<PageResponse<BillingResponse>> getByCustomerId (
            @PageableDefault(size = 10, sort = "createdAt")Pageable pageable,
            @PathVariable Long customer_id) {
        return ResponseEntity.ok(PageResponse.from(billingService.findByCustomer(customer_id, pageable)));
    }

    @GetMapping("/customer/{customer_id}/by-category")
    public List<BillingByCategoryResponse> getByCategory(
            @PathVariable Long customer_id
    ) {
        return billingService.getByCategory(customer_id);
    }
}
