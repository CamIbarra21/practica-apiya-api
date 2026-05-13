package com.pagoya.pagoyaapi.customer.service;

import com.pagoya.pagoyaapi.auth.model.User;
import com.pagoya.pagoyaapi.auth.repository.UserRepository;
import com.pagoya.pagoyaapi.customer.dto.CreateCustomerRequest;
import com.pagoya.pagoyaapi.customer.dto.CustomerResponse;
import com.pagoya.pagoyaapi.customer.mapper.CustomerMapper;
import com.pagoya.pagoyaapi.customer.model.Customer;
import com.pagoya.pagoyaapi.customer.repository.CustomerRepository;
import com.pagoya.pagoyaapi.shared.exception.BusinessRuleException;
import com.pagoya.pagoyaapi.shared.exception.CustomerProfileAlreadyExistsException;
import com.pagoya.pagoyaapi.shared.exception.DniAlreadyExistsException;
import com.pagoya.pagoyaapi.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public CustomerResponse create(CreateCustomerRequest customerRequest) {
        if (customerRepository.existsByDni(customerRequest.dni())) {
            throw new DniAlreadyExistsException(customerRequest.dni());
        }

        if (customerRepository.existsByDni(customerRequest.dni())) {
            throw new CustomerProfileAlreadyExistsException();
        }

        if (customerRepository.existsByUser_Id(customerRequest.userId())) {
            throw new BusinessRuleException("El usuario ya tiene un perfil de cliente");
        }

        Customer customer = customerMapper.toEntity((customerRequest));

        User user = userRepository.findById(customerRequest.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        customer.setUser(user);

        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse findById(Long id) {
        return customerRepository.findById(id)
                .map(customerMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente con id " + id + " no encontrado"));
    }

    @Override
    public CustomerResponse findByDni(String dni) {
        return customerRepository.findByDni(dni)
                .map(customerMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente con DNI " + dni + " no encontrado"));
    }

    @Override
    public Page<CustomerResponse> findAll(Pageable pageable) {
        return customerRepository.findAll(pageable)
                .map(customerMapper::toResponse);
    }
}
