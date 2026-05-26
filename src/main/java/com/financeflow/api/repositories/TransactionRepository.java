package com.financeflow.api.repositories;

import com.financeflow.api.models.Transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    List<Transaction> findByUserId(UUID userId);
    Transaction findByIdAndUserId(UUID id, UUID userId);

    @Transactional
    void deleteByIdAndUserId(UUID id, UUID userId);
}
