package com.surelock.surelockapplication.entitiesTest;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {


    @BeforeEach
    void init() {
        Account  account = new Account();
        account.setAccHolder("John Doe");
        account.setBalance(BigDecimal.valueOf(100.00));
        account.setAccountNumber(123456L);
        System.out.println("Account Created");
    }

    @Test
    void testGetAccountCreation() {
        Account  account = new Account();
        account.setAccHolder("John Doe");
        account.setBalance(BigDecimal.valueOf(100.00));
        account.setAccountNumber(123456L);

        assertNotNull(account);
        assertEquals(123456L, account.getAccountNumber());
        assertEquals(BigDecimal.valueOf(100.0), account.getBalance());
        assertEquals(123456L, account.getAccountNumber());
    }


    @Test
    void withdrawalMethod() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.withdraw(BigDecimal.valueOf(200.00));

        assertEquals(BigDecimal.valueOf(300.00), account.getBalance());

    }

    @Test
    void shouldAllowOverdrawalWithinLimit() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.withdraw(BigDecimal.valueOf(700.00));

        assertEquals(BigDecimal.valueOf(-200.00), account.getBalance());
    }

    @Test
    void shouldLimitOverdrawal() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        assertThrows(IllegalStateException.class, () ->
                account.withdraw(BigDecimal.valueOf(1200.00)));
    }

    @Test
    void shouldDepositMoney() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.deposit(BigDecimal.valueOf(300.00));
        assertEquals(BigDecimal.valueOf(800.00), account.getBalance());
    }
}


