package com.surelock.surelockapplication.accountsmicroservice.response;

import java.math.BigDecimal;

public class DeleteAccountResponse {
    private BigDecimal balance;

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
