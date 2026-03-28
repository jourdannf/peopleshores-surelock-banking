package com.surelock.surelockapplication.transactionsmicroservice.entitites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Transaction implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @NotNull
    private UUID id;
    @NotNull
    @CreationTimestamp
    private LocalDateTime date;
    @NotNull
    private String type;
    private Long fromAccountNumber, toAccountNumber;
    private int fromAccountSortCode, toAccountSortCode;
    @NotNull
    private BigDecimal amount;

    public Transaction(){}

    public Transaction(UUID id, LocalDateTime date, String type, Long fromAccountNumber, int fromAccountSortCode, Long toAccountNumber, int toAccountSortCode, BigDecimal amount){
        this.id = id;
        this.date = date;
        this.type =type;
        this.fromAccountNumber = fromAccountNumber;
        this.fromAccountSortCode = fromAccountSortCode;
        this.toAccountNumber = toAccountNumber;
        this.toAccountSortCode = toAccountSortCode;
        this.amount = amount;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getFromAccountNumber() {
        return fromAccountNumber;
    }

    public void setFromAccountNumber(Long fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }

    public int getFromAccountSortCode() {
        return fromAccountSortCode;
    }

    public void setFromAccountSortCode(int fromAccountSortCode) {
        this.fromAccountSortCode = fromAccountSortCode;
    }

    public Long getToAccountNumber() {
        return toAccountNumber;
    }

    public void setToAccountNumber(Long toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }

    public int getToAccountSortCode() {
        return toAccountSortCode;
    }

    public void setToAccountSortCode(int toAccountSortCode) {
        this.toAccountSortCode = toAccountSortCode;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
