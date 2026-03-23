package com.surelock.surelockapplication.reposTest;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.math.BigDecimal.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class AccountRepositoryTest {

    @Autowired
    private AccountRepository repository;

    @Autowired
    private Account account;

    @Test
    public void saveAccountAndFindById() {
        Account acc = new Account();
        acc.setCustomer("test");
        acc.setBalance(BigDecimal.TEN);
        acc.setSortCode("123-123");
        acc.setAccountNumber(123456789L);

        Account saved = repository.save(acc);

        Optional<Account> found = repository.findAccountById(saved.getId());
        assertEquals(found.get(), acc);
        assertTrue(found.isPresent());

//        Account found = accountRepository.findById(customer.getId()).orElseThrow();
//        assertEquals(customer.getId(), found.getID());

    }

    @Test
    public void returnEmptyAccount() {
        Optional<Account> found = repository.findAccountById(99L);
        assertThat(found).isEmpty();

    }

//    @Test
//    public void batchInsert() {
//        List<Account> accounts = new ArrayList<>();
//
//        Optional<List<Account>> batch = repository.batchInsert(accounts);
//
//        assertTrue(batch.isPresent(), "Optional should be present");
//        assertTrue(batch.get().isEmpty(), "Resulting list should be empty");
//        assertThat(batch.get()).isInstanceOf(List.class);
//
//    }
}
