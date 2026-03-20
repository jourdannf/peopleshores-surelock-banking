package com.surelock.surelockapplication.transactionsmicroservice.entitites;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;

import java.util.Date;

public class Transaction {
    public Date date;
    public String type;
    public Account from;
    public Account to;

    Transaction(){}

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Account getFrom() {
        return from;
    }

    public void setFrom(Account from) {
        this.from = from;
    }

    public Account getTo() {
        return to;
    }

    public void setTo(Account to) {
        this.to = to;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "date=" + date +
                ", type='" + type + '\'' +
                ", from=" + from +
                ", to=" + to +
                '}';
    }
}
