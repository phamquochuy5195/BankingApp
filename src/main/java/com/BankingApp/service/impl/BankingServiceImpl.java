package com.BankingApp.service.impl;

import com.BankingApp.entities.Account;
import com.BankingApp.entities.Transaction;
import com.BankingApp.enums.TransactionStatus;
import com.BankingApp.enums.TransactionType;
import com.BankingApp.repository.AccountRepository;
import com.BankingApp.repository.TransactionRepository;
import com.BankingApp.service.BankingService;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class BankingServiceImpl implements BankingService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public BankingServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {

        //Check fromAccount exist
        Optional<Account> optionalFromAccount = accountRepository.findById(fromAccountId);

        Account fromAccount;

        if(optionalFromAccount.isPresent()) {
            fromAccount = optionalFromAccount.get();
        } else {
            throw new RuntimeException("From Account not found");
        }

        //Check toAccount exist
        Optional<Account> optionalToAccount = accountRepository.findById(toAccountId);

        Account toAccount;

        if(optionalToAccount.isPresent()) {
            toAccount = optionalToAccount.get();
        } else {
            throw new RuntimeException("To Account not found");
        }

        //Check from account balance
        if(fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("From balance is insufficient");
        }

        //Balance calculation
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        //Transaction Log
        Transaction tx = new Transaction();

        tx.setFromAccountId(fromAccount);
        tx.setToAccountId(toAccount);
        tx.setAmount(amount);
        tx.setType(TransactionType.TRANSFER);
        tx.setStatus(TransactionStatus.SUCCESS);
        tx.setCreatedTime(LocalDateTime.now());

        transactionRepository.save(tx);

    }

    @Override
    public void deposit(Long accountId, BigDecimal amount) {
        //Check account exist
        Optional<Account> optionalAccount = accountRepository.findById(accountId);

        Account account;

        if(optionalAccount.isPresent()) {
            account = optionalAccount.get();
        } else {
            throw new RuntimeException("Account not found");
        }

        //Balance deposit calculation
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        //Transaction Log
        Transaction tx = new Transaction();

        tx.setToAccountId(account);
        tx.setAmount(amount);
        tx.setType(TransactionType.DEPOSIT);
        tx.setStatus(TransactionStatus.SUCCESS);
        tx.setCreatedTime(LocalDateTime.now());

        transactionRepository.save(tx);

    }

    @Override
    public void withdraw(Long accountId, BigDecimal amount) {
        //Check account exist
        Optional<Account> optionalAccount = accountRepository.findById(accountId);

        Account account;

        if(optionalAccount.isPresent()) {
            account = optionalAccount.get();
        } else {
            throw new RuntimeException("Account not found");
        }

        //Check account balance
        if(account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Balance is insufficient");
        }

        //Balance withdraw calculation
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        //Transaction Log
        Transaction tx = new Transaction();

        tx.setFromAccountId(account);
        tx.setAmount(amount);
        tx.setType(TransactionType.WITHDRAW);
        tx.setStatus(TransactionStatus.SUCCESS);
        tx.setCreatedTime(LocalDateTime.now());

        transactionRepository.save(tx);

    }

}
