package com.banking.service;

import com.banking.dto.AccountDto;
import com.banking.dto.AccountCreateRequest;
import java.util.List;
import java.math.BigDecimal;

public interface AccountService {
    AccountDto createAccount(AccountCreateRequest request);
    AccountDto getAccount(String accountNumber);
    List<AccountDto> getAllAccounts();
    void deposit(String accountNumber, BigDecimal amount);
    void withdraw(String accountNumber, BigDecimal amount);
    void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount);
    void deleteAccount(String accountNumber);
}