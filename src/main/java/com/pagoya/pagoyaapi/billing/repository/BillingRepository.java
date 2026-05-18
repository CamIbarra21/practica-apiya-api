package com.pagoya.pagoyaapi.billing.repository;

import com.pagoya.pagoyaapi.billing.model.Billing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BillingRepository extends JpaRepository<Billing, Long> {
    Page<Billing> findByCustomer_Id(Long customerId, Pageable pageable);
    boolean existsByCustomer_IdAndServiceProvider_IdAndBillCode(Long customerId, Long serviceId, String billCode);

    @Query(value = "SELECT * FROM fn_get_by_categories(:p_customer_id)",
           nativeQuery = true)
    List<Object[]> getByCategoriesRaw(@Param("p_customer_id") Long customerId);
}
