package com.surelock.surelockapplication.entitiesTest;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

public class AccountTest {

    @Mock
    private CustomerInterface mockCustomer;

    @Test
    void testGetIDDelegation() {
        when(mockCustomer.getId()).thenReturn(100L);

        Account account = new Account(mockCustomer);

        assertEquals(100L, account.getID());
    }

    @Test
    void testGetAccountDelegation() {
        Account account = new Account();
        account.setName();
        account.setBalance(BigDecimal.TEN);
        account.setSortCode("123-123");

        assertEquals(100L, account.getAccountNumber());
        assertEquals(BigDecimal.TEN, account.getBalance());
        assertEquals(BigDecimal.TEN, account.getSortCode());
    }


    @Test
    void withdrawalMethod() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.withdraw(BigDecimal.valueOf(200.00));

        assertNotNull(account);
        assertEquals(BigDecimal.valueOf(300.00), account.getBalance());

    }

    @Test
    void shouldDepositMoney() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));

        account.deposit(BigDecimal.valueOf(300.00));
        assertEquals(BigDecimal.valueOf(800.00), account.getBalance());
    }
}


