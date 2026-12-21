package com.BankingApp.repository;

import com.BankingApp.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountId(Long accountId);

    List<Transaction> findByFromAccountIdToAccountId(Long fromId, Long toId);

    List<Transaction> findByCreatedTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
}
