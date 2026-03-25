package com.surelock.surelockapplication.accountsmicroservice.requests;

import java.math.BigDecimal;
import java.util.UUID;

public class OpenAccountRequest {
    private UUID customerId;
    private String accountName;
    private BigDecimal openingBalance;


    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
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
}
