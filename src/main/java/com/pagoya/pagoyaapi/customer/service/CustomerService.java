package com.pagoya.pagoyaapi.customer.service;

import com.pagoya.pagoyaapi.customer.model.Customer;
import com.pagoya.pagoyaapi.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {
    private final CustomerRepository customerRepository;

    @Override
    public Customer create(Customer customer) {
        if (customerRepository.existsByDni((customer.getDni()))) {
            throw new RuntimeException("El DNI ya está registrado");
        }

        if (customer.getUser() == null || customer.getUser().getId() == null) {
            throw new RuntimeException("El usuario es obligatorio");
        }

        if (customerRepository.existsByUser_Id(customer.getUser().getId())) {
            throw new RuntimeException("El usuario ya tiene un perfil de cliente");
        }

        return customerRepository.save(customer);
    }

    @Override
    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }
}
