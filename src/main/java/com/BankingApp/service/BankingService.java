package com.BankingApp.service;

import java.math.BigDecimal;

public interface BankingService {
    void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount);

    void deposit(Long accountId, BigDecimal amount);

    void withdraw(Long accountId, BigDecimal amount);
}
