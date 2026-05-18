package com.pagoya.pagoyaapi.transfer.repository;

import com.pagoya.pagoyaapi.transfer.model.Transfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findBySourceAccount_AccountNumber(String accountNumber);
    Page<Transfer> findBySourceAccount_AccountNumber(String accountNumber, Pageable pageable);

    @Query(value = "SELECT * FROM fn_transfer_report_by_currency()",
            nativeQuery = true)
    List<Object[]> reportByCurrencyRaw();

    @Query(value = "SELECT * FROM fn_transfer_report_by_day(:p_from, :p_from)",
            nativeQuery = true)
    List<Object[]> reportByDayRaw(@Param("p_from") java.sql.Date from,
                                  @Param("p_from") java.sql.Date to);

    @Query(value = "SELECT * FROM fn_transfer_report_by_status()",
            nativeQuery = true)
    List<Object[]> reportByStatusRaw();
}
