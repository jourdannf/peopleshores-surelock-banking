package com.surelock.surelockapplication.accountsmicroservice.response;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class AccountResponse {
    private Long accountNumber;
    @Value("${sort_code}")
    private int sortCode;
    private String accountName;
    private BigDecimal openingBalance;
    private List<Transaction> transactions;
    private BigDecimal balance;
    private UUID customerId;
    private CustomerEntity customer;

    public AccountResponse() {}

    public AccountResponse(int sortCode, String accountName, BigDecimal openingBalance, BigDecimal balance, UUID customerId) {
        this.sortCode = 543410697;
        this.accountName = accountName;
        this.openingBalance = openingBalance;
        this.balance = balance;
        this.customerId = customerId;
    }

    public AccountResponse(Account account) {
        this.accountNumber = account.getAccountNumber();
        this.sortCode = account.getSortCode();
        this.openingBalance = account.getBalance();
        this.balance = account.getBalance();
    }


    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getSortCode() {
        return sortCode;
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

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }
}

