package com.surelock.surelockapplication.servicetests;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.services.LocalTransactionService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TransactionServiceTest {
    LocalTransactionService transactionService;

    @Mock
    TransactionRepository transactionRepo;

    @Mock
    AccountService invalidAcct;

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
    void getAllTransactionsWithUnknownAccount(){
        when(invalidAcct.getAccountById(id)).thenThrow(new EntityNotFoundException());

//        when(transactionRepo.getAllTransactionsByAccount(id)).thenThrow(new EntityNotFoundException());

        List<Transaction> addedTransaction = transactionService.getAllTransactionsByAccount(id);

        assertNull(addedTransaction);
        verify(transactionRepo, never()).getAllTransactionsByAccount(id);

//        assertThrows(RuntimeException.class, () -> {
//            transactionService.getAllTransactionsByAccount(id);
//        });

    }

    @Test
    void addValidDepositToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        mockTransaction.setType("deposit");

        when(mockTransaction.getId()).thenReturn(transactionId);
        when(mockTransaction.getFrom()).thenReturn(null);
        when(mockTransaction.getTo()).thenReturn(mock(Account.class));
//        when(mockTransaction.getDate()).transactionIdhenReturn(LocalDateTime.of(2026,2,14,13,0));
        when(transactionRepo.addDepositToAccount(id, mockTransaction)).thenReturn(mockTransaction);

        Transaction addedTransaction = transactionService.addDepositToAccount(id, mockTransaction);

        assertNotNull(addedTransaction);
        assertEquals(transactionId, addedTransaction.getId());
        assertEquals(mockTransaction, addedTransaction);
        verify(transactionRepo).addDepositToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidDepositWithFromAccountToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(id, mockTransaction);
        });

        verify(transactionRepo, never()).addDepositToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidDepositWithToNullAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(id, mockTransaction);
        });

        verify(transactionRepo, never()).addDepositToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidDepositWithNegativeAmountToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(-1110.26));
        when(mockTransaction.getTo()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(id, mockTransaction);
        });

        verify(transactionRepo, never()).addDepositToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidDepositWithNullAmountToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getTo()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(id, mockTransaction);
        });

        verify(transactionRepo, never()).addDepositToAccount(id, mockTransaction);
    }

    @Test
    void addValidWithdrawToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        mockTransaction.setType("withdraw");

//        when(mockTransaction.getDate()).thenReturn(LocalDateTime.of(2026,1,3,12,15));
        when(mockTransaction.getId()).thenReturn(transactionId);
        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));
        when(transactionRepo.addWithdrawToAccount(id, mockTransaction)).thenReturn(mockTransaction);

        Transaction addedTransaction = transactionService.addWithdrawToAccount(id, mockTransaction);

        assertNotNull(addedTransaction);
        assertEquals(mockTransaction, addedTransaction);
        verify(transactionRepo.addWithdrawToAccount(id, mockTransaction));
    }

    @Test
    void addInvalidWithdrawWithNoNullToAccount() {
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getTo()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addWithdrawToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidWithdrawWithNullFromAccount() {
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addWithdrawToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidWithdrawWithNegativeAmount() {
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));
        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(-1187.27));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addWithdrawToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidWithdrawWithNullAmount() {
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addWithdrawToAccount(id, mockTransaction);
    }

    @Test
    void addValidTransferToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionRepo.addTransferToAccount(id, mockTransaction)).thenReturn(mockTransaction);
        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));
        when(mockTransaction.getTo()).thenReturn(mock(Account.class));
        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(1345));

        Transaction addedTransaction = transactionService.addTransferToAccount(id, mockTransaction);

        assertNotNull(addedTransaction);
        assertEquals(mockTransaction, addedTransaction);
        verify(transactionRepo).addTransferToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidTransferWithNullToAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(18273.43));
        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addTransferToAccount(id, mockTransaction);

    }

    @Test
    void addInvalidTransferWithNullFromAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(18273.43));
        when(mockTransaction.getTo()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(id, mockTransaction);
        });

        verify(transactionRepo, never()).addTransferToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidTransferWithNullToAndFromAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(18273.43));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addTransferToAccount(id, mockTransaction);
    }

    @Test
    void addInvalidTransferWithNegativeValueToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getValue()).thenReturn(BigDecimal.valueOf(-18273.43));
        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));
        when(mockTransaction.getTo()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addTransferToAccount(id, mockTransaction);

    }

    @Test
    void addInvalidTransferWithNullValueToValidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransaction.getValue()).thenReturn(null);
        when(mockTransaction.getFrom()).thenReturn(mock(Account.class));
        when(mockTransaction.getTo()).thenReturn(mock(Account.class));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(id, mockTransaction);
        });
        verify(transactionRepo, never()).addTransferToAccount(id, mockTransaction);

    }

    @Test
    void addValidDepositToInvalidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(invalidAcct.getAccountById(any(UUID.class))).thenReturn(new EntityNotFoundException());

        Transaction addedTransaction = transactionService.addDepositToAccount(id, mockTransaction);

        assertNull(addedTransaction);
        verify(invalidAcct).getAccountById(any(UUID.class));
        verify(transactionRepo, never()).addDepositToAccount(any(UUID.class), any(Transaction.class));
    }

    @Test
    void addValidWithdrawToInvalidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(invalidAcct.getAccountById(any(UUID.class))).thenReturn(new EntityNotFoundException());

        Transaction addedTransaction = transactionService.addWithdrawToAccount(id, mockTransaction);

        assertNull(addedTransaction);
        verify(invalidAcct).getAccountById(any(UUID.class));
        verify(transactionRepo, never()).addWithdrawToAccount(any(UUID.class), any(Transaction.class));
    }

    @Test
    void addValidTransferToInvalidAccount(){
        Transaction mockTransaction = mock(Transaction.class);
        UUID transactionId = UUID.randomUUID();

        when(invalidAcct.getAccountById(any(UUID.class))).thenReturn(new EntityNotFoundException());

        Transaction addedTransaction = transactionService.addTransferToAccount(id, mockTransaction);

        assertNull(addedTransaction);
        verify(invalidAcct).getAccountById(any(UUID.class));
        verify(transactionRepo, never()).addTransferToAccount(any(UUID.class), any(Transaction.class));
    }
}
