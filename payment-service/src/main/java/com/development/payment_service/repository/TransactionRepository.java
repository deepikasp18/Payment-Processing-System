package com.development.payment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.development.payment_service.model.Transaction;

@Repository
public interface TransactionRepository extends  JpaRepository<Transaction, Long> {
    public boolean existsByIdempotencyKey(String idempotencyKey);
}
