package com.BankingApp.service;

import com.BankingApp.entities.Account;

import java.util.List;
import java.util.Optional;

public interface AccountService {
    Account createAccount(Account account);

    Optional<Account> getAccountById(Long id);

    List<Account> getAllAccount();

    Account updateAccount(Long id,Account account);

    void deleteAccount(Long id);
}
