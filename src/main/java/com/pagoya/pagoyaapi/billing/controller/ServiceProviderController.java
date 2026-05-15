package com.pagoya.pagoyaapi.billing.controller;

import com.pagoya.pagoyaapi.billing.dto.CreateServiceProviderRequest;
import com.pagoya.pagoyaapi.billing.dto.ServiceProviderResponse;
import com.pagoya.pagoyaapi.billing.service.IServiceProviderService;
import com.pagoya.pagoyaapi.shared.pagination.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/services")
@RequiredArgsConstructor
public class ServiceProviderController {
    private final IServiceProviderService serviceService;

    @PostMapping
    public ResponseEntity<ServiceProviderResponse> create(@Valid @RequestBody CreateServiceProviderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                serviceService.create(request)
        );
    }

    @GetMapping("/active")
    public ResponseEntity<PageResponse<ServiceProviderResponse>> findAlActive(
            @PageableDefault(size = 10, sort = "createdAt")Pageable pageable
            ) {
        return ResponseEntity.ok(PageResponse.from(serviceService.findAllActive(pageable)));
    }
}
