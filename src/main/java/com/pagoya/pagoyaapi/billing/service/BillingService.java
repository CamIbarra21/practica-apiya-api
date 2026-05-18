package com.pagoya.pagoyaapi.billing.service;

import com.pagoya.pagoyaapi.billing.dto.BillingByCategoryResponse;
import com.pagoya.pagoyaapi.billing.dto.BillingResponse;
import com.pagoya.pagoyaapi.billing.dto.CreateBillingRequest;
import com.pagoya.pagoyaapi.billing.mapper.BillingMapper;
import com.pagoya.pagoyaapi.billing.model.Billing;
import com.pagoya.pagoyaapi.billing.model.BillingStatus;
import com.pagoya.pagoyaapi.billing.model.ServiceProvider;
import com.pagoya.pagoyaapi.billing.model.ServiceProviderCategory;
import com.pagoya.pagoyaapi.billing.repository.BillingRepository;
import com.pagoya.pagoyaapi.billing.repository.ServiceProviderRepository;
import com.pagoya.pagoyaapi.customer.model.Customer;
import com.pagoya.pagoyaapi.customer.repository.CustomerRepository;
import com.pagoya.pagoyaapi.shared.exception.DuplicateBillingException;
import com.pagoya.pagoyaapi.shared.exception.InactiveProviderException;
import com.pagoya.pagoyaapi.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService implements IBillingService {
    private final BillingRepository billingRepository;
    private final CustomerRepository customerRepository;
    private final BillingMapper billingMapper;
    private final ServiceProviderRepository serviceRepository;

    @Override
    @Transactional
    public BillingResponse create(CreateBillingRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        ServiceProvider service = serviceRepository.findById(request.serviceProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));

        if(!service.getActive())
            throw new InactiveProviderException();

        if(billingRepository.existsByCustomer_IdAndServiceProvider_IdAndBillCode(customer.getId(), service.getId(), request.billCode()))
            throw new DuplicateBillingException();

        Billing billing = Billing.builder()
                .billCode(request.billCode())
                .amount(request.amount())
                .status(BillingStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .customer(customer)
                .serviceProvider(service)
                .build();

        return billingMapper.toResponse(billingRepository.save(billing));
    }

    @Override
    public Page<BillingResponse> findByCustomer(Long customerId, Pageable pageable) {
        if(!customerRepository.existsById(customerId))
            throw new ResourceNotFoundException("No existe este cliente");
        return billingRepository.findByCustomer_Id(customerId, pageable)
                .map(billingMapper::toResponse);
    }

    @Override
    public List<BillingByCategoryResponse> getByCategory(Long customerId) {
        if(!customerRepository.existsById(customerId))
            throw new ResourceNotFoundException("No existe el cliente indicado");
        return  billingRepository.getByCategoriesRaw(customerId).stream()
                .map(r -> new BillingByCategoryResponse(
                        //(String) r[0],
                        ServiceProviderCategory.values()[Integer.parseInt((String) r[0])].name(),
                        ((Number) r[1]).longValue(),
                        (BigDecimal) r[2]
                )).toList();
    }
}
