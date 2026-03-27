package com.surelock.surelockapplication.transactionsmicroservice.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class TransactionRespDTO extends TransactionReqDTO {
    @Schema(hidden = true)
    public UUID id;
    public LocalDateTime time;


    public TransactionRespDTO(){}

    public TransactionRespDTO(UUID id, LocalDateTime time, String type, Long fromAccount, Integer fromAccountSortCode, Long toAccount, Integer toAccountSortCode, BigDecimal amount) {
        super(type, fromAccount, fromAccountSortCode, toAccount, toAccountSortCode, amount);
        this.id = id;
        this.time = time;

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setDate(LocalDateTime time) {
        this.time = time;
    }


    @Override
    public String toString() {
        return "Transaction "+ id + "{" +
                "time=" + time +
                ", type='" + type + '\'' +
                ", fromAccount=" + super.fromAccount +
                ", toAccount=" + super.toAccount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionRespDTO that = (TransactionRespDTO) o;
        return Objects.equals(time, that.time) && Objects.equals(type, that.type) && Objects.equals(super.fromAccount, that.fromAccount) && Objects.equals(super.toAccount, that.toAccount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, type, fromAccount, toAccount);
    }
}
