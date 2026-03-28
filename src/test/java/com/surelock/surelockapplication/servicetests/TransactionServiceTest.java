//package com.surelock.surelockapplication.servicetests;
//import com.surelock.surelockapplication.accountsmicroservice.services.AccountService;
//import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
//import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionDTO;
//import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
//import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
//import com.surelock.surelockapplication.transactionsmicroservice.services.LocalTransactionService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mock;
//
//import java.math.BigDecimal;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//public class TransactionServiceTest {
//    LocalTransactionService transactionService;
//
//    @Mock
//    TransactionRepository transactionRepo;
//
//    @Mock
//    AccountService invalidAcct;
//
//    UUID id;
//
//    @BeforeEach
//    void setup(){
//        id = UUID.randomUUID();
//
//        transactionService = new LocalTransactionService(transactionRepo, invalidAcct);
//    }
//
////    @Test
////    void getAllTransactionWithNoHistoryAccount(){
////        when(transactionRepo.getAllTransactionsByAccount(id)).thenReturn(new ArrayList<Transaction>());
////
////        List<Transaction> allTransactions = transactionService.getAllTransactionsByAccount(id);
////
////        assertTrue(allTransactions.isEmpty(), "All transactions list should be empty");
////    }
//
////    @Test
////    void getAllTransactionsWithHistoryAccount(){
////        List<Transaction> expectedTransactions = new ArrayList<>();
////        Transaction t1 = mock(Transaction.class);
////        expectedTransactions.add(t1);
////
////        when(transactionRepo.getAllTransactionsByAccount(id)).thenReturn(expectedTransactions);
////
////        List<Transaction> allTransactions = transactionService.getAllTransactionsByAccount(id);
////        assertFalse(allTransactions.isEmpty(), "All transactions list should not be empty");
////        assertEquals(1, allTransactions.size());
////        assertArrayEquals(expectedTransactions.toArray(), allTransactions.toArray());
////    }
//
////    @Test
////    void getAllTransactionsWithUnknownAccount(){
////        when(invalidAcct.getAccountByAccountNumber(123456789L)).thenReturn(null);
////
//////        when(transactionRepo.getAllTransactionsByAccount(id)).thenThrow(new EntityNotFoundException());
////
////        List<Transaction> addedTransaction = transactionService.getAllTransactionsByAccount(id);
////
////        assertNull(addedTransaction);
////        verify(transactionRepo, never()).getAllTransactionsByAccount(id);
////
//////        assertThrows(RuntimeException.class, () -> {
//////            transactionService.getAllTransactionsByAccount(id);
//////        });
////
////    }
//
//    @Test
//    void addValidDepositToValidAccount(){
//        Transaction mockTransaction = mock(Transaction.class);
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
////        when(mockTransaction.getDate()).transactionIdhenReturn(LocalDateTime.of(2026,2,14,13,0));
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mockTransaction);
//
//        TransactionDTO addedTransactionDTO = transactionService.addDepositToAccount(mockTransactionDTO);
//
//        assertNotNull(addedTransactionDTO);
//        assertEquals(mockTransactionDTO, addedTransactionDTO);
//        verify(transactionRepo).saveAndFlush(mockTransaction);
//    }
//
//    @Test
//    void addInvalidDepositWithFromAccountToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidDepositWithToNullAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidDepositWithNegativeAmountToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(-1110.26));
//        when(mockTransactionDTO.getToAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidDepositWithNullAmountToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getToAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addValidWithdrawToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        Transaction mockTransaction = mock(Transaction.class);
//        UUID transactionId = UUID.randomUUID();
//
//        mockTransactionDTO.setType("withdraw");
//
////        when(mockTransaction.getDate()).thenReturn(LocalDateTime.of(2026,1,3,12,15));
//        when(mockTransactionDTO.getId()).thenReturn(transactionId);
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mockTransaction);
//
//        TransactionDTO addedTransactionDTO = transactionService.addWithdrawToAccount(mockTransactionDTO);
//
//        assertNotNull(addedTransactionDTO);
//        assertEquals(mockTransactionDTO, addedTransactionDTO);
//        verify(transactionRepo).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidWithdrawWithNoNullToAccount() {
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getToAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addWithdrawToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidWithdrawWithNullFromAccount() {
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addWithdrawToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidWithdrawWithNegativeAmount() {
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(-1187.27));
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addWithdrawToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidWithdrawWithNullAmount() {
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addWithdrawToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addValidTransferToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getToAccount()).thenReturn(374682933L);
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(1345));
//
//        TransactionDTO addedTransactionDTO = transactionService.addTransferToAccount(mockTransactionDTO);
//
//        assertNotNull(addedTransactionDTO);
//        assertEquals(mockTransactionDTO, addedTransactionDTO);
//        verify(transactionRepo).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidTransferWithNullToAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(18273.43));
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addTransferToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//
//    }
//
//    @Test
//    void addInvalidTransferWithNullFromAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(18273.43));
//        when(mockTransactionDTO.getToAccount()).thenReturn(123456789L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addTransferToAccount(mockTransactionDTO);
//        });
//
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidTransferWithNullToAndFromAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(18273.43));
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addTransferToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addInvalidTransferWithNegativeValueToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(-18273.43));
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getToAccount()).thenReturn(736589076L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addTransferToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//
//    }
//
//    @Test
//    void addInvalidTransferWithNullValueToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(mockTransactionDTO.getValue()).thenReturn(null);
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getToAccount()).thenReturn(578776354L);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            transactionService.addTransferToAccount(mockTransactionDTO);
//        });
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//
//    }
//
//    @Test
//    void addValidDepositToInvalidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(invalidAcct.getAccountByAccountNumber(any(Long.class))).thenReturn(null);
//
//        assertThrows(AccountNonexistentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//        verify(invalidAcct).getAccountByAccountNumber(any(Long.class));
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addValidWithdrawToInvalidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(invalidAcct.getAccountByAccountNumber(any(Long.class))).thenReturn(null);
//
//        assertThrows(AccountNonexistentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//        verify(invalidAcct).getAccountByAccountNumber(any(Long.class));
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//
//    @Test
//    void addValidTransferToInvalidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(invalidAcct.getAccountByAccountNumber(any(Long.class))).thenReturn(null);
//
//        assertThrows(AccountNonexistentException.class, () -> {
//            transactionService.addDepositToAccount(mockTransactionDTO);
//        });
//        verify(invalidAcct).getAccountByAccountNumber(any(Long.class));
//        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
//    }
//}
