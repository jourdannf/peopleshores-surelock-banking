package com.surelock.surelockapplication.repotests;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.mock;

@DataJpaTest
public class TransactionRepoTest {
    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TransactionRepository transactionRepo;

    Transaction transaction;

    @BeforeEach
    void beforeEach() {
        transaction = mock(Transaction.class);
    }

    @Test
    void createNewTransaction() {
        Transaction t1 = transactionRepo.saveAndFlush(transaction);
        //Check based on entity class
    }
}
