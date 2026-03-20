package com.surelock.surelockapplication.reposTest;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.math.BigDecimal.*;
import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class AccountRepositoryTest {
    @Autowired
    private AccountRepository accountRepository;

    @Test
    public void saveAccountAndFindById() {
        Account acc1 = new Account("Bob", 53726171L, "5762-3636",
                                       valueOf(500.00));
        Account acc2 = new Account("Bob", 53726171L, "5762-3636",
                                       valueOf(500.00));

        Account savedA = accountRepository.save(acc1);
        Account savedB = accountRepository.save(acc2);

        Optional<Account> found = accountRepository.findAccountById(saved.getId());
        assertEquals(found.get(), acc1);
        assertTrue(found.isPresent());

    }

    @Test
    public void returnEmptyAccount() {


    }
}
