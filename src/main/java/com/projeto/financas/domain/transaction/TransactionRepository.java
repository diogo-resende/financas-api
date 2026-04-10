package com.projeto.financas.domain.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    List<Transaction> findAllByUserId(UUID userId);

    Optional<Transaction> findByIdAndUserId(UUID id, UUID userId);

    List<Transaction> findAllByUserIdAndDateBetween(
            UUID userId,
            java.time.LocalDate start,
            java.time.LocalDate end
    );

    @Query("""
            SELECT t FROM Transaction t
            WHERE t.user.id = :userId
            AND YEAR(t.date) = :year
            AND MONTH(t.date) = :month
            """)
    List<Transaction> findAllByUserIdAndYearAndMonth(
            @Param("userId") UUID userId,
            @Param("year") int year,
            @Param("month") int month
    );
}