package com.surelock.surelockapplication.servicetests;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionReqDTO;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionRespDTO;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.repos.BankRepository;
import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import com.surelock.surelockapplication.transactionsmicroservice.services.LocalTransactionService;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class TransactionServiceTest {
    LocalTransactionService transactionService;

    TransactionRepository transactionRepo;
    AccountRepository acctRepo;
    BankRepository bankRepo;

    Account fakeAcct, fakeAcct2;

    Dotenv dotenv = Dotenv.configure().load();

    int sortCode = Integer.parseInt(dotenv.get("SORT_CODE"));


    UUID id;

    @BeforeEach
    void setup(){
        id = UUID.randomUUID();

        transactionRepo = mock(TransactionRepository.class);
        acctRepo = mock(AccountRepository.class);
        bankRepo = mock(BankRepository.class);
        fakeAcct = mock(Account.class);
        fakeAcct2 = mock(Account.class);

        transactionService = new LocalTransactionService(transactionRepo, acctRepo, bankRepo);
    }

    @Test
    void addValidDepositToValidAccount(){

        LocalDateTime date = LocalDateTime.now();
        Transaction transaction = new Transaction(UUID.randomUUID(), date, "DEPOSIT", null, 0, 123456789L, sortCode, BigDecimal.valueOf(165.89));

        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("DEPOSIT", null, 0, 123456789L, sortCode, BigDecimal.valueOf(165.89));

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(fakeAcct.deposit(any(BigDecimal.class))).thenReturn(true);
        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(transaction);

        TransactionRespDTO addedTransactionRespDTO = transactionService.addDepositToAccount(transactionReqDTO);
        System.out.println(addedTransactionRespDTO);

        assertNotNull(addedTransactionRespDTO);
        assertNotNull(addedTransactionRespDTO.getId());
        assertEquals(123456789L, addedTransactionRespDTO.getToAccount());
        assertEquals("DEPOSIT", addedTransactionRespDTO.getType());
        assertEquals(date, addedTransactionRespDTO.getTime());
        assertEquals(sortCode, addedTransactionRespDTO.getToAccountSortCode());
        verify(transactionRepo).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithFromAccountToValidAccount(){
        TransactionRespDTO transactionDTO = new TransactionRespDTO(null, null, "DEPOSIT", null, 0, 123456789L, 0, BigDecimal.valueOf(165.89));


        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithToNullAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("DEPOSIT", null, 0, null, sortCode, BigDecimal.TEN);

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionReqDTO);
        });

        verify(acctRepo, never()).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithNegativeAmountToValidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("DEPOSIT", null, 0, 123456789L, sortCode, BigDecimal.valueOf(-100.00));
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionReqDTO);
        });

        verify(fakeAcct, never()).deposit(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithNullAmountToValidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("DEPOSIT", null, 0, 123456789L, sortCode, null);
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionReqDTO);
        });

        verify(fakeAcct, never()).deposit(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addValidWithdrawToValidAccount(){
        LocalDateTime date = LocalDateTime.now();
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.TEN);
        Transaction transaction = new Transaction(UUID.randomUUID(), date, "WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.TEN);;
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(fakeAcct.withdraw(any(BigDecimal.class))).thenReturn(true);
        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(transaction);

        TransactionRespDTO addedTransactionRespDTO = transactionService.addWithdrawToAccount(transactionReqDTO);

        assertNotNull(addedTransactionRespDTO);
        assertEquals(123456789L, transaction.getFromAccountNumber());
        assertEquals(sortCode, transaction.getFromAccountSortCode());
        assertEquals("WITHDRAWAL", transaction.getType());
        assertEquals(BigDecimal.TEN, transaction.getAmount());
        verify(transactionRepo).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithValidToAccount() {
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("WITHDRAWAL", 123456789L, sortCode, 1234L, 0, BigDecimal.TEN);

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionReqDTO);
        });
        verify(fakeAcct, never()).withdraw(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithNullFromAccount() {
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("WITHDRAWAL", null, sortCode, null, 0, BigDecimal.TEN);

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionReqDTO);
        });
        verify(acctRepo, never()).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithNegativeAmount() {
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.valueOf(-150.89));
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionReqDTO);
        });
        verify(fakeAcct, never()).withdraw(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithNullAmount() {
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("WITHDRAWAL", 123456789L, sortCode, null, 0, null);

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionReqDTO);
        });
        verify(fakeAcct, never()).withdraw(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }


    // Come back to later once I've figured out how the process for transfering between banks is gonna work
//    @Test
//    void addValidTransferToValidAccount(){
//        TransactionRespDTO mockTransactionRespDTO = mock(TransactionRespDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
//        when(mockTransactionRespDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionRespDTO.getToAccount()).thenReturn(374682933L);
//        when(mockTransactionRespDTO.getFromAccountSortCode()).thenReturn(sortCode);
//        when(mockTransactionRespDTO.getToAccountSortCode()).thenReturn(1234);
//        when(mockTransactionRespDTO.getValue()).thenReturn(BigDecimal.valueOf(1345));
//        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
//
//        TransactionRespDTO addedTransactionRespDTO = transactionService.addTransferToAccount(mockTransactionRespDTO);
//
//        assertNotNull(addedTransactionRespDTO);
//        assertEquals(mockTransactionRespDTO, addedTransactionRespDTO);
//        verify(transactionRepo).saveAndFlush(any(Transaction.class));
//    }

    @Test
    void addValidTransferToValidAccountFromSameBank(){
        LocalDateTime date = LocalDateTime.now();
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 123456789L, sortCode, 374682933L, sortCode, BigDecimal.TEN);
        Transaction transaction = new Transaction(UUID.randomUUID(), date, "TRANSFER", 123456789L, sortCode, 374682933L, sortCode, BigDecimal.TEN);

        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(transaction);

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(acctRepo.findById(374682933L)).thenReturn(Optional.of(fakeAcct2));
        when(fakeAcct.withdraw(any(BigDecimal.class))).thenReturn(true);
        when(fakeAcct2.deposit(any(BigDecimal.class))).thenReturn(true);

        TransactionRespDTO addedTransactionRespDTO = transactionService.addTransferToAccount(transactionReqDTO);

        assertNotNull(addedTransactionRespDTO);
        assertNotNull(addedTransactionRespDTO.getId());
        assertEquals("TRANSFER", addedTransactionRespDTO.getType());
        assertEquals(123456789L, addedTransactionRespDTO.getFromAccount());
        assertEquals(374682933L, addedTransactionRespDTO.getToAccount());
        assertEquals(BigDecimal.TEN, addedTransactionRespDTO.getAmount());
        verify(transactionRepo).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidTransferToValidAccountFromSameAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 123456789L, sortCode, 123456789L, sortCode, BigDecimal.TEN);


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
        verify(acctRepo, never()).findById(any(Long.class));
    }

//    @Test
//    void addValidTransferWithSameAccountNumberDifferentBanks(){
//        TransactionRespDTO mockTransactionRespDTO = mock(TransactionRespDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
//        when(mockTransactionRespDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionRespDTO.getToAccount()).thenReturn(123456789L);
//        when(mockTransactionRespDTO.getValue()).thenReturn(BigDecimal.valueOf(1345));
//        when(mockTransactionRespDTO.getFromAccountSortCode()).thenReturn(sortCode);
//        when(mockTransactionRespDTO.getFromAccountSortCode()).thenReturn(1234);
//        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
//        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct2));
//
//        TransactionRespDTO addedTransactionRespDTO = transactionService.addTransferToAccount(mockTransactionRespDTO);
//
//
//    }

    @Test
    void addInvalidTransferWithDifferentBanksOneNonexistent(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 123456789L, sortCode, 123456789L, 5000, BigDecimal.TEN);
        UUID transactionId = UUID.randomUUID();

        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(bankRepo.findById(5000)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }


    @Test
    void addInvalidTransferWithNullToAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 123456789L, sortCode, null, sortCode, BigDecimal.TEN);

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));

    }

    @Test
    void addInvalidTransferWithNullFromAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", null, sortCode, 123456789L, sortCode, BigDecimal.TEN);


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidTransferWithNullToAndFromAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", null, sortCode, null, sortCode, BigDecimal.TEN);


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidTransferWithNegativeValueToValidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 123456789L, sortCode, 736589076L, sortCode, BigDecimal.valueOf(-100.00));
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));

    }

    @Test
    void addInvalidTransferWithNullValueToValidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 123456789L, sortCode, 736589076L, sortCode, null);

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionReqDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));

    }

    @Test
    void addValidDepositToInvalidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", null, 0, 123456789L, sortCode, BigDecimal.TEN);
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());

        assertThrows(AccountNonexistentException.class, () -> {
            transactionService.addDepositToAccount(transactionReqDTO);
        });
        verify(acctRepo).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addValidWithdrawToInvalidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.TEN);

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());

        assertThrows(AccountNonexistentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionReqDTO);
        });
        verify(acctRepo).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addValidTransferToInvalidAccount(){
        TransactionReqDTO transactionReqDTO = new TransactionReqDTO("TRANSFER", 763876543L, sortCode, 123456789L, sortCode, BigDecimal.TEN);

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());

        assertThrows(AccountNonexistentException.class, () -> {
            transactionService.addDepositToAccount(transactionReqDTO);
        });
        verify(acctRepo).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

}
