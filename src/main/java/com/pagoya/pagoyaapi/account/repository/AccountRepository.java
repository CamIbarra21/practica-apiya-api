package com.pagoya.pagoyaapi.account.repository;

import com.pagoya.pagoyaapi.account.model.Account;
import com.pagoya.pagoyaapi.account.model.AccountType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByCustomer_DniAndType(String customerId, AccountType type);
    boolean existsByAccountNumber(String accountNumber);
    Optional<Account> findByAccountNumber(String accountNumber);
    Page<Account> findByCustomer_Dni(String dni, Pageable pageable);

    @Query(value = "SELECT * FROM fn_account_report_summary()",
            nativeQuery = true)
    List<Object[]> reportSummaryRaw();
}
