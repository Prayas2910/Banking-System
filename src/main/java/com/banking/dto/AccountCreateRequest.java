package com.banking.dto;

import java.math.BigDecimal;

public class AccountCreateRequest {
    private String accountHolderName;
    private BigDecimal initialDeposit;
    private String accountType;
    
    // Constructors
    public AccountCreateRequest() {}
    
    public AccountCreateRequest(String accountHolderName, BigDecimal initialDeposit, String accountType) {
        this.accountHolderName = accountHolderName;
        this.initialDeposit = initialDeposit;
        this.accountType = accountType;
    }
    
    // Getters and Setters
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public BigDecimal getInitialDeposit() {
        return initialDeposit;
    }
    
    public void setInitialDeposit(BigDecimal initialDeposit) {
        this.initialDeposit = initialDeposit;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}