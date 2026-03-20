package com.surelock.surelockapplication.servicetests;

import com.surelock.surelockapplication.accountsmicroservice.controllers.TransactionRepository;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.services.LocalTransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TransactionServiceTest {
    LocalTransactionService transactionService;

    @Mock
    TransactionRepository transactionRepo;

    UUID id;

    @BeforeEach
    void setup(){
        id = UUID.randomUUID();

        transactionRepo = mock(TransactionRepository.class);
        transactionService = new LocalTransactionService(transactionRepo);
    }

    @Test
    void getAllTransactionWithNoHistoryAccount(){
        when(transactionRepo.getAllTransactionsByAccount(id)).thenReturn(new ArrayList<Transaction>());

        List<Transaction> allTransactions = transactionService.getAllTransactionsByAccount(id);

        assertTrue(allTransactions.isEmpty(), "All transactions list should be empty");
    }

    @Test
    void getAllTransactionsWithHistoryAccount(){
        List<Transaction> expectedTransactions = new ArrayList<>();
        Transaction t1 = mock(Transaction.class);
        expectedTransactions.add(t1);

        when(transactionRepo.getAllTransactionsByAccount(id)).thenReturn(expectedTransactions);

        List<Transaction> allTransactions = transactionService.getAllTransactionsByAccount(id);
        assertFalse(allTransactions.isEmpty(), "All transactions list should not be empty");
        assertEquals(1, allTransactions.size());
        assertArrayEquals(expectedTransactions.toArray(), allTransactions.toArray());
    }

    @Test
    void getAllTransactionsWithUnknownAccount(){ //I don't think RUNTIME EXCEPTION IS CORRECT HERE
        when(transactionRepo.getAllTransactionsByAccount(id)).thenThrow(new RuntimeException());

        assertThrows(RuntimeException.class, () -> {
            transactionService.getAllTransactionsByAccount(id);
        });

    }

    @Test
    void addTransactionToNoHistoryAccount(){
        when(transactionRepo.addTransactionToAccount(id)).thenReturn();
    }


}
