package com.surelock.surelockapplication.accountsmicroservice.response;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class AccountResponse {
    private Long accountNumber;
    private int sortCode;
    private String accountName;
    private BigDecimal openingBalance;
    private List<Transaction> transactions;
    private BigDecimal balance;
    private UUID customerId;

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
}

