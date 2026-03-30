package com.surelock.surelockapplication.transactionsmicroservice.dtos;

import jakarta.annotation.Nullable;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class TransactionReqDTO {
    public String type;
    @Nullable
    public Long fromAccount;
    @Nullable
    public Integer fromAccountSortCode;
    @Nullable
    public Long toAccount;
    @Nullable
    public Integer toAccountSortCode;
    public BigDecimal amount;

    public TransactionReqDTO(){}

    public TransactionReqDTO(String type, Long fromAccount, Integer fromAccountSortCode, Long toAccount, Integer toAccountSortCode, BigDecimal amount) {
        this.type = type;
        this.fromAccount = fromAccount;
        this.fromAccountSortCode = fromAccountSortCode;
        this.toAccount = toAccount;
        this.toAccountSortCode = toAccountSortCode;
        this.amount = amount;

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

    public Integer getFromAccountSortCode() {
        return fromAccountSortCode;
    }

    public void setFromAccountSortCode(Integer fromAccountSortCode) {
        this.fromAccountSortCode = fromAccountSortCode;
    }

    public Integer getToAccountSortCode() {
        return toAccountSortCode;
    }

    public void setToAccountSortCode(Integer toAccountSortCode) {
        this.toAccountSortCode = toAccountSortCode;
    }

    @Override
    public String toString() {
        return "TransactionRequest" + "{" +
                ", type='" + type + '\'' +
                ", fromAccount=" + fromAccount +
                ", toAccount=" + toAccount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionReqDTO that = (TransactionReqDTO) o;
        return Objects.equals(type, that.type) && Objects.equals(fromAccount, that.fromAccount) && Objects.equals(fromAccountSortCode, that.fromAccountSortCode) && Objects.equals(toAccount, that.toAccount) && Objects.equals(toAccountSortCode, that.toAccountSortCode) && Objects.equals(amount, that.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, fromAccount, fromAccountSortCode, toAccount, toAccountSortCode, amount);
    }
}
