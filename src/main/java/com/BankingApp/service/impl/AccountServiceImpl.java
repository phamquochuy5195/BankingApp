package com.BankingApp.service.impl;

import com.BankingApp.entities.Account;
import com.BankingApp.repository.AccountRepository;
import com.BankingApp.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }

    @Override
    public List<Account> getAllAccount() {
        return accountRepository.findAll();
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        Optional<Account> optional = accountRepository.findById(id);

        if(optional.isPresent()) {
            Account existingAccount = optional.get();

            existingAccount.setType(account.getType());
            existingAccount.setStatus(account.getStatus());

            return accountRepository.save(existingAccount);

        } else {
            throw new RuntimeException("Account not found");
        }
    }

    @Override
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }
}
