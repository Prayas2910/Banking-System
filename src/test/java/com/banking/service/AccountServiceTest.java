package com.banking.service;

import com.banking.dto.AccountCreateRequest;
import com.banking.dto.AccountDto;
import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.impl.AccountServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateAccount() {
        // Given
        AccountCreateRequest request = new AccountCreateRequest("John Doe", new BigDecimal("1000.00"), "SAVINGS");
        Account account = new Account("ACC123456789", "John Doe", new BigDecimal("1000.00"), "SAVINGS");
        account.setId(1L);

        when(accountRepository.save(any(Account.class))).thenReturn(account);
                when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        AccountDto result = accountService.createAccount(request);

        // Then
        assertNotNull(result);
        assertEquals("ACC123456789", result.getAccountNumber());
        assertEquals("John Doe", result.getAccountHolderName());
        assertEquals(new BigDecimal("1000.00"), result.getBalance());
        assertEquals("SAVINGS", result.getAccountType());

        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void testGetAccount() {
        // Given
        String accountNumber = "ACC123456789";
        Account account = new Account(accountNumber, "John Doe", new BigDecimal("1000.00"), "SAVINGS");
        account.setId(1L);

        when(accountRepository.findByAccountNumber(accountNumber)).thenReturn(Optional.of(account));

        // When
        AccountDto result = accountService.getAccount(accountNumber);

        // Then
        assertNotNull(result);
        assertEquals(accountNumber, result.getAccountNumber());
        assertEquals("John Doe", result.getAccountHolderName());
        assertEquals(new BigDecimal("1000.00"), result.getBalance());
        assertEquals("SAVINGS", result.getAccountType());
    }

    @Test
    void testGetAccountNotFound() {
        // Given
        String accountNumber = "NONEXISTENT";

        when(accountRepository.findByAccountNumber(accountNumber)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            accountService.getAccount(accountNumber);
        });

        assertEquals("Account not found with account number: " + accountNumber, exception.getMessage());
    }
}