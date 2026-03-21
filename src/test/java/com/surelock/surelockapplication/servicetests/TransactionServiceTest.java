package com.surelock.surelockapplication.servicetests;

import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.services.LocalTransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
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
    void addValidDepositToNoHistoryAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        mockTransaction.setId(transactionId);
        mockTransaction.setType("deposit");
        mockTransaction.setDate(LocalDateTime.of(2026,2,14,13,0));

        when(transactionRepo.addDepositToAccount(id)).thenReturn(mockTransaction);

        Transaction addedTransaction = transactionService.addTransactionToAccount(id);

        assertNotNull(addedTransaction);
        assertEquals("deposit", addedTransaction.getType().toLowerCase());
        assertEquals(mockTransaction, addedTransaction);
    }

    @Test
    void addInvalidDepositToNoHistoryAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        mockTransaction.setId(transactionId);

        when(transactionRepo.addDepositToAccount(id)).thenThrow(IllegalArgumentException.class);

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransactionToAccount(id);
        });
    }

    @Test
    void addValidWithdrawToNoHistoryAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        mockTransaction.setId(transactionId);

        when(transactionRepo.addWithdrawToAccount(id)).thenReturn(mockTransaction);

        Transaction addedTransaction = transactionService.addTransactionToAccount(id);

        assertNotNull(addedTransaction);
        assertEquals(mockTransaction, addedTransaction);
    }

    @Test
    void addTransactionToHistoryAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();
    }
}
