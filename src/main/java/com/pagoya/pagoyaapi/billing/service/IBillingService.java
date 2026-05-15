package com.pagoya.pagoyaapi.billing.service;

import com.pagoya.pagoyaapi.billing.dto.BillingByCategoryResponse;
import com.pagoya.pagoyaapi.billing.dto.BillingResponse;
import com.pagoya.pagoyaapi.billing.dto.CreateBillingRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IBillingService {
    BillingResponse create(CreateBillingRequest request);
    Page<BillingResponse> findByCustomer(Long customerId, Pageable pageable);
    List<BillingByCategoryResponse> getByCategory(Long customerId);
}
