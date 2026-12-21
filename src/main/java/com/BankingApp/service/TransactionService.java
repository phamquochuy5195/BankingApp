package com.BankingApp.service;

import com.BankingApp.entities.Transaction;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionService {
    Transaction createTransaction(Transaction transaction);

    Optional<Transaction> getTransactionById(Long id);

    List<Transaction> getAllTransaction();

    List<Transaction> getByAccountId(Long accountId);

    List<Transaction> getByFromAccountIdToAccountId(Long fromId, Long toId);

    List<Transaction> getByCreatedTimeBetween(LocalDateTime startTime, LocalDateTime endTime);

}
