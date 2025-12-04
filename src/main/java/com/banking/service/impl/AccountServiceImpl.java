package com.banking.service.impl;

import com.banking.dto.AccountDto;
import com.banking.dto.AccountCreateRequest;
import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    
    @Autowired
    private AccountRepository accountRepository;
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Override
    public AccountDto createAccount(AccountCreateRequest request) {
        // Generate unique account number
        String accountNumber = generateAccountNumber();
        
        // Create new account
        Account account = new Account(
            accountNumber,
            request.getAccountHolderName(),
            request.getInitialDeposit(),
            request.getAccountType()
        );
        
        // Save account
        Account savedAccount = accountRepository.save(account);
        
        // Record initial deposit transaction if applicable
        if (request.getInitialDeposit().compareTo(BigDecimal.ZERO) > 0) {
            Transaction transaction = new Transaction(
                "DEPOSIT",
                request.getInitialDeposit(),
                accountNumber,
                "Initial deposit"
            );
            transactionRepository.save(transaction);
        }
        
        return mapToDto(savedAccount);
    }
    
    @Override
    public AccountDto getAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account not found with account number: " + accountNumber));
        return mapToDto(account);
    }
    
    @Override
    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll().stream()
            .map(this::mapToDto)
            .collect(Collectors.toList());
    }
    
    @Transactional
    @Override
    public void deposit(String accountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }
        
        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account not found with account number: " + accountNumber));
        
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        
        // Record transaction
        Transaction transaction = new Transaction(
            "DEPOSIT",
            amount,
            accountNumber,
            "Deposit"
        );
        transactionRepository.save(transaction);
    }
    
    @Transactional
    @Override
    public void withdraw(String accountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }
        
        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account not found with account number: " + accountNumber));
        
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
        
        // Record transaction
        Transaction transaction = new Transaction(
            "WITHDRAWAL",
            amount,
            accountNumber,
            "Withdrawal"
        );
        transactionRepository.save(transaction);
    }
    
    @Transactional
    @Override
    public void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }
        
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        
        Account fromAccount = accountRepository.findByAccountNumber(fromAccountNumber)
            .orElseThrow(() -> new RuntimeException("Source account not found"));
        
        Account toAccount = accountRepository.findByAccountNumber(toAccountNumber)
            .orElseThrow(() -> new RuntimeException("Destination account not found"));
        
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds in source account");
        }
        
        // Perform transfer
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));
        
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
        
        // Record transactions
        Transaction debitTransaction = new Transaction(
            "TRANSFER_OUT",
            amount,
            fromAccountNumber,
            "Transfer to " + toAccountNumber
        );
        transactionRepository.save(debitTransaction);
        
        Transaction creditTransaction = new Transaction(
            "TRANSFER_IN",
            amount,
            toAccountNumber,
            "Transfer from " + fromAccountNumber
        );
        transactionRepository.save(creditTransaction);
    }
    
    @Override
    public void deleteAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account not found with account number: " + accountNumber));
        accountRepository.delete(account);
    }
    
    // Helper methods
    private String generateAccountNumber() {
        // Generate a unique 12-digit account number
        return "ACC" + UUID.randomUUID().toString().replace("-", "").substring(0, 9).toUpperCase();
    }
    
    private AccountDto mapToDto(Account account) {
        return new AccountDto(
            account.getId(),
            account.getAccountNumber(),
            account.getAccountHolderName(),
            account.getBalance(),
            account.getAccountType()
        );
    }
}