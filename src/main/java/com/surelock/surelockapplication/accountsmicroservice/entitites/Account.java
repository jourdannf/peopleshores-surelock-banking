package com.surelock.surelockapplication.accountsmicroservice.entitites;

import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
public class Account {
    private final CustomerIdentity customerIdentity;
    private Long accountNumber;
    private String sortCode;
    private BigDecimal balance;
    private BigDecimal overdraftLimit;

    public Account() {}


    public Account(CustomerIdentity customerIdentity, Long accountNumber, String sortCode, BigDecimal balance) {
        this.customerIdentity = customerIdentity;
        this.accountNumber = accountNumber;
        this.sortCode = sortCode;
        this.balance = balance;
        this.overdraftLimit = BigDecimal.valueOf(-500.00);

    }

    public  BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }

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

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }
    public void setOverdraftLimit(BigDecimal overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public void deposit(BigDecimal amount) {
        this.balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (this.balance.subtract(amount).compareTo(overdraftLimit) <= 0) {
            throw new IllegalStateException("Insufficient balance");
        }

        this.balance = this.balance.subtract(amount);
    }

    @Override
    public String toString() {
        return "Account{" +
                "name='" + customer.getName() + '\'' +
                ", accountNumber=" + accountNumber +
                ", sortCode='" + sortCode + '\'' +
                ", Balance=" + balance +
                '}';
    }
}
