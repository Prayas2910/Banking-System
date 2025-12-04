package com.banking.service.impl;

import com.banking.dto.TransactionDto;
import com.banking.entity.Transaction;
import com.banking.repository.TransactionRepository;
import com.banking.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Override
    public List<TransactionDto> getTransactionsByAccountNumber(String accountNumber) {
        List<Transaction> transactions = transactionRepository.findByAccountNumberOrderByTransactionDateDesc(accountNumber);
        return transactions.stream()
            .map(this::mapToDto)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<TransactionDto> getAllTransactions() {
        List<Transaction> transactions = transactionRepository.findAll();
        return transactions.stream()
            .map(this::mapToDto)
            .collect(Collectors.toList());
    }
    
    private TransactionDto mapToDto(Transaction transaction) {
        return new TransactionDto(
            transaction.getId(),
            transaction.getTransactionType(),
            transaction.getAmount(),
            transaction.getAccountNumber(),
            transaction.getDescription(),
            transaction.getTransactionDate()
        );
    }
}