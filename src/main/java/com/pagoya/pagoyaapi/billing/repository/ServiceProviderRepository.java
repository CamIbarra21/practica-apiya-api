package com.pagoya.pagoyaapi.billing.repository;

import com.pagoya.pagoyaapi.billing.model.ServiceProvider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ServiceProviderRepository extends JpaRepository<ServiceProvider, Long> {
    Page<ServiceProvider> findByActiveTrue(Pageable pageable);
}
