package com.pagoya.pagoyaapi.billing.service;

import com.pagoya.pagoyaapi.billing.dto.CreateServiceProviderRequest;
import com.pagoya.pagoyaapi.billing.dto.ServiceProviderResponse;
import com.pagoya.pagoyaapi.billing.mapper.ServiceProviderMapper;
import com.pagoya.pagoyaapi.billing.model.ServiceProvider;
import com.pagoya.pagoyaapi.billing.repository.ServiceProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ServiceProviderService implements IServiceProviderService {
    private final ServiceProviderRepository serviceRepository;
    private final ServiceProviderMapper serviceMapper;

    @Override
    @Transactional
    public ServiceProviderResponse create(CreateServiceProviderRequest request) {
        ServiceProvider serviceProvider = ServiceProvider.builder()
                .name(request.name())
                .category(request.category())
                .active(true)
                .createdAt(LocalDateTime.now())
        .build();

        return serviceMapper.toResponse(serviceRepository.save(serviceProvider));
    }

    @Override
    public Page<ServiceProviderResponse> findAllActive(Pageable pageable) {
        return serviceRepository.findByActiveTrue(pageable)
                .map(serviceMapper::toResponse);
    }
}
