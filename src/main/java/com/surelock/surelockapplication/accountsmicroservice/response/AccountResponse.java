package com.surelock.surelockapplication.accountsmicroservice.response;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

public class AccountResponse {
    private Long accountNumber;
    private String sortCode;
    private String accountName;
    private BigDecimal openingBalance;
    private List<Transaction> transactions;
    private BigDecimal balance;
    private Long customerId;

    public AccountResponse(String sortCode, String accountName, BigDecimal openingBalance, BigDecimal balance, Long customerId) {
        this.sortCode = sortCode;
        this.accountName = accountName;
        this.openingBalance = openingBalance;
        this.balance = balance;
        this.customerId = customerId;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getSortCode() {
        return sortCode;
    }

    public void setSortCode(String sortCode) {
        this.sortCode = sortCode;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public BigDecimal getOpeningBalance() {
        return openingBalance;
    }

    public void setOpeningBalance(BigDecimal openingBalance) {
        this.openingBalance = openingBalance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
