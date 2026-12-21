package com.BankingApp.service.impl;

import com.BankingApp.entities.Transaction;
import com.BankingApp.repository.TransactionRepository;
import com.BankingApp.service.TransactionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    @Override
    public Optional<Transaction> getTransactionById(Long id) {
        return transactionRepository.findById(id);
    }

    @Override
    public List<Transaction> getAllTransaction() {
        return transactionRepository.findAll();
    }

    @Override
    public List<Transaction> getByAccountId(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    @Override
    public List<Transaction> getByFromAccountIdToAccountId(Long fromId, Long toId) {
        return transactionRepository.findByFromAccountIdToAccountId(fromId, toId);
    }

    @Override
    public List<Transaction> getByCreatedTimeBetween(LocalDateTime startTime, LocalDateTime endTime) {
        return transactionRepository.findByCreatedTimeBetween(startTime, endTime);
    }
}
