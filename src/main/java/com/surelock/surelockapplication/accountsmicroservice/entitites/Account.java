package com.surelock.surelockapplication.accountsmicroservice.entitites;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Value;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class Account implements Serializable {
    private String accHolder;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountNumber;

    private String accName;
    private BigDecimal balance;
    private BigDecimal overdraftLimit;

    @Value("${sort_code}")
    private String sortCode;

    @OneToMany(cascade= CascadeType.ALL)
    @JoinColumn(name="accountNumber")
    private List<Transaction> transactions = new ArrayList<>();

    public Account() {
    }

    public Account(String AccHolder, String sortCode, BigDecimal balance,  BigDecimal overdraftLimit, String AccName) {
        this.accHolder = AccHolder;
        this.sortCode = sortCode;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;

    }
    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getAccHolder() {
        return accHolder;
    }

    public void setAccHolder(String accHolder) {
        this.accHolder = accHolder;
    }

    public String getAccName() {
        return accName;
    }

    public void setAccName(String accName) {
        this.accName = accName;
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
        this.overdraftLimit = BigDecimal.valueOf(-500.00);

        if (this.balance.subtract(amount).compareTo(overdraftLimit) <= 0) {
            throw new IllegalStateException("Insufficient balance");
        }

        this.balance = this.balance.subtract(amount);
    }

    @Override
    public String toString() {
        return "Account{" +
                "name='" + accHolder + '\'' +
                ", accountNumber=" + accountNumber +
                ", sortCode='" + sortCode + '\'' +
                ", Balance=" + balance +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(accHolder, account.accHolder) && Objects.equals(accountNumber, account.accountNumber) && Objects.equals(accName, account.accName) && Objects.equals(balance, account.balance) && Objects.equals(overdraftLimit, account.overdraftLimit) && Objects.equals(sortCode, account.sortCode) && Objects.equals(transactions, account.transactions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accHolder, accountNumber, accName, balance, overdraftLimit, sortCode, transactions);
    }
}
