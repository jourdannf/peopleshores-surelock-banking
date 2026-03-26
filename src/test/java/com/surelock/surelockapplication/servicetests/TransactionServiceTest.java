package com.surelock.surelockapplication.servicetests;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionDTO;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.repos.BankRepository;
import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import com.surelock.surelockapplication.transactionsmicroservice.services.LocalTransactionService;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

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

//    @Value("${sort_code}")
//    int sortCode;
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

        TransactionDTO transactionDTO = new TransactionDTO(null, null, "DEPOSIT", null, 0, 123456789L, 0, BigDecimal.valueOf(165.89));

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(fakeAcct.deposit(any(BigDecimal.class))).thenReturn(true);
        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(transaction);

        TransactionDTO addedTransactionDTO = transactionService.addDepositToAccount(transactionDTO);
        System.out.println(addedTransactionDTO);

        assertNotNull(addedTransactionDTO);
        assertNotNull(addedTransactionDTO.getId());
        assertEquals(123456789L, addedTransactionDTO.getToAccount());
        assertEquals("DEPOSIT", addedTransactionDTO.getType());
        assertEquals(date, addedTransactionDTO.getDate());
        assertEquals(sortCode, addedTransactionDTO.getToAccountSortCode());
        verify(transactionRepo).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithFromAccountToValidAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "DEPOSIT", null, 0, 123456789L, 0, BigDecimal.valueOf(165.89));


        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithToNullAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "DEPOSIT", null, 0, null, sortCode, BigDecimal.TEN);
        UUID transactionId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionDTO);
        });

        verify(acctRepo, never()).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithNegativeAmountToValidAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "DEPOSIT", null, 0, 123456789L, sortCode, BigDecimal.valueOf(-100.00));
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionDTO);
        });

        verify(fakeAcct, never()).deposit(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidDepositWithNullAmountToValidAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null,"DEPOSIT", null, 0, 123456789L, sortCode, null);
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addDepositToAccount(transactionDTO);
        });

        verify(fakeAcct, never()).deposit(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addValidWithdrawToValidAccount(){
        LocalDateTime date = LocalDateTime.now();
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.TEN);
        Transaction transaction = new Transaction(UUID.randomUUID(), date, "WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.TEN);;
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(fakeAcct.withdraw(any(BigDecimal.class))).thenReturn(true);
        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(transaction);

        TransactionDTO addedTransactionDTO = transactionService.addWithdrawToAccount(transactionDTO);

        assertNotNull(addedTransactionDTO);
        assertEquals(123456789L, transaction.getFromAccountNumber());
        assertEquals(sortCode, transaction.getFromAccountSortCode());
        assertEquals("WITHDRAWAL", transaction.getType());
        assertEquals(BigDecimal.TEN, transaction.getAmount());
        verify(transactionRepo).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithValidToAccount() {
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "WITHDRAWAL", 123456789L, sortCode, 1234L, 0, BigDecimal.TEN);

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionDTO);
        });
        verify(fakeAcct, never()).withdraw(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithNullFromAccount() {
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "WITHDRAWAL", null, sortCode, null, 0, BigDecimal.TEN);

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionDTO);
        });
        verify(acctRepo, never()).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithNegativeAmount() {
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "WITHDRAWAL", 123456789L, sortCode, null, 0, BigDecimal.valueOf(-150.89));
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionDTO);
        });
        verify(fakeAcct, never()).withdraw(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidWithdrawWithNullAmount() {
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "WITHDRAWAL", 123456789L, sortCode, null, 0, null);

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addWithdrawToAccount(transactionDTO);
        });
        verify(fakeAcct, never()).withdraw(any(BigDecimal.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }


    // Come back to later once I've figured out how the process for transfering between banks is gonna work
//    @Test
//    void addValidTransferToValidAccount(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getToAccount()).thenReturn(374682933L);
//        when(mockTransactionDTO.getFromAccountSortCode()).thenReturn(sortCode);
//        when(mockTransactionDTO.getToAccountSortCode()).thenReturn(1234);
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(1345));
//        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
//
//        TransactionDTO addedTransactionDTO = transactionService.addTransferToAccount(mockTransactionDTO);
//
//        assertNotNull(addedTransactionDTO);
//        assertEquals(mockTransactionDTO, addedTransactionDTO);
//        verify(transactionRepo).saveAndFlush(any(Transaction.class));
//    }

    @Test
    void addValidTransferToValidAccountFromSameBank(){
        LocalDateTime date = LocalDateTime.now();
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, 374682933L, sortCode, BigDecimal.TEN);
        Transaction transaction = new Transaction(UUID.randomUUID(), date, "TRANSFER", 123456789L, sortCode, 374682933L, sortCode, BigDecimal.TEN);

        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(transaction);

        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(acctRepo.findById(374682933L)).thenReturn(Optional.of(fakeAcct2));
        when(fakeAcct.withdraw(any(BigDecimal.class))).thenReturn(true);
        when(fakeAcct2.deposit(any(BigDecimal.class))).thenReturn(true);

        TransactionDTO addedTransactionDTO = transactionService.addTransferToAccount(transactionDTO);

        assertNotNull(addedTransactionDTO);
        assertNotNull(addedTransactionDTO.getId());
        assertEquals("TRANSFER", addedTransactionDTO.getType());
        assertEquals(123456789L, addedTransactionDTO.getFromAccount());
        assertEquals(374682933L, addedTransactionDTO.getToAccount());
        assertEquals(BigDecimal.TEN, addedTransactionDTO.getAmount());
        verify(transactionRepo).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidTransferToValidAccountFromSameAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, 123456789L, sortCode, BigDecimal.TEN);


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
        verify(acctRepo, never()).findById(any(Long.class));
    }

//    @Test
//    void addValidTransferWithSameAccountNumberDifferentBanks(){
//        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
//        UUID transactionId = UUID.randomUUID();
//
//        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
//        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getToAccount()).thenReturn(123456789L);
//        when(mockTransactionDTO.getValue()).thenReturn(BigDecimal.valueOf(1345));
//        when(mockTransactionDTO.getFromAccountSortCode()).thenReturn(sortCode);
//        when(mockTransactionDTO.getFromAccountSortCode()).thenReturn(1234);
//        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
//        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct2));
//
//        TransactionDTO addedTransactionDTO = transactionService.addTransferToAccount(mockTransactionDTO);
//
//
//    }

    @Test
    void addInvalidTransferWithDifferentBanksOneNonexistent(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, 123456789L, 5000, BigDecimal.TEN);
        UUID transactionId = UUID.randomUUID();

        when(transactionRepo.saveAndFlush(any(Transaction.class))).thenReturn(mock(Transaction.class));
        when(acctRepo.findById(123456789L)).thenReturn(Optional.of(fakeAcct));
        when(bankRepo.findById(5000)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }


    @Test
    void addInvalidTransferWithNullToAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, null, sortCode, BigDecimal.TEN);

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));

    }

    @Test
    void addInvalidTransferWithNullFromAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", null, sortCode, 123456789L, sortCode, BigDecimal.TEN);


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });

        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidTransferWithNullToAndFromAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", null, sortCode, null, sortCode, BigDecimal.TEN);


        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addInvalidTransferWithNegativeValueToValidAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, 736589076L, sortCode, BigDecimal.valueOf(-100.00));
        UUID transactionId = UUID.randomUUID();

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));

    }

    @Test
    void addInvalidTransferWithNullValueToValidAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, 736589076L, sortCode, null);

        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.of(fakeAcct));

        assertThrows(IllegalArgumentException.class, () -> {
            transactionService.addTransferToAccount(transactionDTO);
        });
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));

    }

    @Test
    void addValidDepositToInvalidAccount(){
        TransactionDTO transactionDTO = new TransactionDTO(null, null, "TRANSFER", 123456789L, sortCode, null, 0, BigDecimal.TEN);
        UUID transactionId = UUID.randomUUID();


        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());

        assertThrows(AccountNonexistentException.class, () -> {
            transactionService.addDepositToAccount(transactionDTO);
        });
        verify(acctRepo).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addValidWithdrawToInvalidAccount(){
        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransactionDTO.getFromAccount()).thenReturn(123456789L);
        when(mockTransactionDTO.getFromAccountSortCode()).thenReturn(sortCode);
        when(mockTransactionDTO.getAmount()).thenReturn(BigDecimal.valueOf(3000));
        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());

        assertThrows(AccountNonexistentException.class, () -> {
            transactionService.addDepositToAccount(mockTransactionDTO);
        });
        verify(acctRepo).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    @Test
    void addValidTransferToInvalidAccount(){
        TransactionDTO mockTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(mockTransactionDTO.getToAccount()).thenReturn(123456789L);
        when(mockTransactionDTO.getToAccountSortCode()).thenReturn(sortCode);
        when(mockTransactionDTO.getFromAccount()).thenReturn(763876543L);
        when(mockTransactionDTO.getFromAccountSortCode()).thenReturn(sortCode);
        when(mockTransactionDTO.getAmount()).thenReturn(BigDecimal.valueOf(3000));
        when(acctRepo.findById(any(Long.class))).thenReturn(Optional.empty());

        assertThrows(AccountNonexistentException.class, () -> {
            transactionService.addDepositToAccount(mockTransactionDTO);
        });
        verify(acctRepo).findById(any(Long.class));
        verify(transactionRepo, never()).saveAndFlush(any(Transaction.class));
    }

    //Need to add tests for incorrect sort codes
}
