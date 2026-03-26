package com.surelock.surelockapplication.transactionsmicroservice.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class TransactionDTO {
    public UUID id;
    public LocalDateTime date;
    public String type;
    public Long fromAccount;
    public int fromAccountSortCode;
    public Long toAccount;
    public int toAccountSortCode;
    public BigDecimal amount;

    public TransactionDTO(){}

    public TransactionDTO(UUID id, LocalDateTime date, String type, Long fromAccount, int fromAccountSortCode, Long toAccount, int toAccountSortCode, BigDecimal amount) {

        this.id = id;
        this.date = date;
        this.type = type;
        this.fromAccount = fromAccount;
        this.fromAccountSortCode = fromAccountSortCode;
        this.toAccount = toAccount;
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

    public Long getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(Long fromAccount) {
        this.fromAccount = fromAccount;
    }

    public Long getToAccount() {
        return toAccount;
    }

    public void setToAccount(Long toAccount) {
        this.toAccount = toAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public int getFromAccountSortCode() {
        return fromAccountSortCode;
    }

    public void setFromAccountSortCode(int fromAccountSortCode) {
        this.fromAccountSortCode = fromAccountSortCode;
    }

    public int getToAccountSortCode() {
        return toAccountSortCode;
    }

    public void setToAccountSortCode(int toAccountSortCode) {
        this.toAccountSortCode = toAccountSortCode;
    }

    @Override
    public String toString() {
        return "Transaction "+ id + "{" +
                "date=" + date +
                ", type='" + type + '\'' +
                ", fromAccount=" + fromAccount +
                ", toAccount=" + toAccount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionDTO that = (TransactionDTO) o;
        return Objects.equals(date, that.date) && Objects.equals(type, that.type) && Objects.equals(fromAccount, that.fromAccount) && Objects.equals(toAccount, that.toAccount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, type, fromAccount, toAccount);
    }
}
