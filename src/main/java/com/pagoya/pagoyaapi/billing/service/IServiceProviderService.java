package com.pagoya.pagoyaapi.billing.service;

import com.pagoya.pagoyaapi.billing.dto.CreateServiceProviderRequest;
import com.pagoya.pagoyaapi.billing.dto.ServiceProviderResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IServiceProviderService {
    ServiceProviderResponse create(CreateServiceProviderRequest request);
    Page<ServiceProviderResponse> findAllActive(Pageable pageable);
}
