package com.lickees.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.lickees.entity.PaymentMode;
import com.lickees.entity.Sale;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Query("""
        SELECT COALESCE(SUM(s.totalAmount), 0)
        FROM Sale s
        WHERE s.saleDate BETWEEN :start AND :end
    """)
    Double getTotalSales(@Param("start") LocalDateTime start,
                         @Param("end") LocalDateTime end);

    @Query("""
        SELECT COALESCE(SUM(s.totalAmount), 0)
        FROM Sale s
        WHERE s.paymentMode = :mode
        AND s.saleDate BETWEEN :start AND :end
    """)
    Double getTotalByMode(@Param("mode") PaymentMode mode,
                          @Param("start") LocalDateTime start,
                          @Param("end") LocalDateTime end);

    @Query("""
        SELECT si.productName, SUM(si.quantity)
        FROM Sale s
        JOIN s.items si
        WHERE s.saleDate BETWEEN :start AND :end
        GROUP BY si.productName
    """)
    List<Object[]> getProductWiseStats(@Param("start") LocalDateTime start,
                                       @Param("end") LocalDateTime end);
}
