package com.surelock.surelockapplication.entitiesTest;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EntitiesTest {

    @Test
    void withdrawalMethod() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.withdraw(BigDecimal.valueOf(200.00));

        assertNotNull(account);
        assertEquals(BigDecimal.valueOf(300.00), account.getBalance());

    }

    @Test
    void depositMethod() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.deposit(BigDecimal.valueOf(300.00));
        assertEquals(BigDecimal.valueOf(800.00), account.getBalance());
    }
}


