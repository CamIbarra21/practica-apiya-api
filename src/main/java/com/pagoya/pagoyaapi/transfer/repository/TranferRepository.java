package com.pagoya.pagoyaapi.transfer.repository;

import com.pagoya.pagoyaapi.transfer.model.Transfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TranferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findBySourceAccount_AccountNumber(String accountNumber);
    Page<Transfer> findBySourceAccount_AccountNumber(String accountNumber, Pageable pageable);
}
