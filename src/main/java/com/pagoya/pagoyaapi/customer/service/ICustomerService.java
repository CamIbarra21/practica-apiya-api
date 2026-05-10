package com.pagoya.pagoyaapi.customer.service;

import com.pagoya.pagoyaapi.customer.dto.CreateCustomerRequest;
import com.pagoya.pagoyaapi.customer.dto.CustomerResponse;
import com.pagoya.pagoyaapi.customer.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICustomerService {
    CustomerResponse create(CreateCustomerRequest customer);
    CustomerResponse findById(Long id);
    CustomerResponse findByDni(String dni);
    Page<CustomerResponse> findAll(Pageable pageable);
}
