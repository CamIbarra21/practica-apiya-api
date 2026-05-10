package com.pagoya.pagoyaapi.customer.repository;

import com.pagoya.pagoyaapi.customer.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByDni(String dni);
    boolean existsByUser_Id(Long userId);
    Optional<Customer> findByUser_Id(Long userId);
    Optional<Customer> findByDni(String dni);
}
