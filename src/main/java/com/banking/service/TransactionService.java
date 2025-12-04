package com.banking.service;

import com.banking.dto.TransactionDto;
import java.util.List;

public interface TransactionService {
    List<TransactionDto> getTransactionsByAccountNumber(String accountNumber);
    List<TransactionDto> getAllTransactions();
}