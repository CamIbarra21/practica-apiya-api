package com.pagoya.pagoyaapi.customer.service;

import com.pagoya.pagoyaapi.customer.model.Customer;

public interface ICustomerService {
    Customer create(Customer customer);
    Customer findById(Long id);
}
