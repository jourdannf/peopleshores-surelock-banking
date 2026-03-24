package com.surelock.surelockapplication.reposTest;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest

public class AccountRepositoryTest {

    @Autowired
    private TestEntityManager testEntityManager;

    @Autowired
    private AccountRepository repository;

    @BeforeEach
    public void BeforeEach() {
        Account account = new Account ();
        account.setBalance(BigDecimal.valueOf(500.00));
        account.setAccHolder("John Doe");
        testEntityManager.persistAndFlush(account);
    }

    @Test
//    @Disabled
    public void saveAccountAndFindById() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));
        account.setAccHolder("John Doe");

        Account saved = repository.saveAndFlush(account);

        Optional<Account> found = repository.findById(saved.getAccountNumber());
//        assertTrue(found.isPresent());
        assertThat(found.get()).isEqualTo(saved);
//        assertEquals("John Doe", found.get().getAccHolder());
    }

    @Test
//    @Disabled
    public void saveAccountAndFindByAccountNumber() {
        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(500.00));
        account.setAccHolder("John Doe");

        Account saved = repository.save(account);

        Optional<Account> found = repository.findById(saved.getAccountNumber());

        assertTrue(found.isPresent());
        assertEquals("John Doe", found.get().getAccHolder());
    }

    @Test
    public void returnEmptyAccount() {
        Optional<Account> found = repository.findById(99L);
        assertThat(found).isEmpty();
    }

    @Test
    public void shouldReturnAllAccounts() {
        Account acc = new Account();
        acc.setBalance(BigDecimal.valueOf(500.00));
        acc.setAccHolder("Jane Doe");

        Account account = new Account();
        account.setBalance(BigDecimal.valueOf(100.00));
        account.setAccHolder("John Doe");


        repository.save(acc);
        repository.save(account);

        List<Account> accounts = repository.findAll();

        assertNotNull(accounts);
        assertEquals(3, accounts.size());
        assertEquals(accounts, repository.findAll());
    }

    @Test
    public void findById_shouldReturnEmpty_whenIdDoesNotExist() {
        Optional<Account> found = repository.findById(999L);
        assertTrue(found.isEmpty());
    }

}

