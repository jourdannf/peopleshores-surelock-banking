package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionReqDTO;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionRespDTO;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import com.surelock.surelockapplication.transactionsmicroservice.mappers.TransactionMapper;
import com.surelock.surelockapplication.transactionsmicroservice.repos.BankRepository;
import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class LocalTransactionService implements TransactionService{
    Dotenv dotenv = Dotenv.configure().load();
    int sortCode = Integer.parseInt(dotenv.get("SORT_CODE"));

    @Autowired
    TransactionRepository transactionRepo;
    @Autowired
    AccountRepository accountRepo;
    @Autowired
    BankRepository bankRepo;

    public LocalTransactionService(TransactionRepository transactionRepo, AccountRepository accountRepo, BankRepository bankRepo){
        this.transactionRepo = transactionRepo;
        this.accountRepo = accountRepo;
        this.bankRepo = bankRepo;
    }

    @Override
    public List<TransactionRespDTO> getAllTransactionsByAccount(UUID id){
        return null;
    }

    @Override
    public TransactionRespDTO addDepositToAccount(TransactionReqDTO transactionDTOToAdd){
        Long toAccountNumber = transactionDTOToAdd.getToAccount();
        Integer toAccountSortCode = transactionDTOToAdd.getToAccountSortCode();
        Long fromAccountNumber = transactionDTOToAdd.getFromAccount();
        Integer fromAccountSortCode = transactionDTOToAdd.getFromAccountSortCode();
        BigDecimal amount = transactionDTOToAdd.getAmount();

        if (toAccountSortCode != sortCode) {
            throw new IllegalArgumentException("The account you're trying to deposit into is not associated with our bank.");
        }

        if (toAccountNumber == null) {
            throw new IllegalArgumentException("To Account should not be a null value");
        }

        Optional<Account> foundAccount = accountRepo.findById(toAccountNumber);
        if (foundAccount.isEmpty()) {
            throw new AccountNonexistentException("The account you're tyring to deposit into doesn't exist in our bank.");
        }

        if (fromAccountNumber != null) {
            throw new IllegalArgumentException("The From Account should be null");
        }

        if(fromAccountSortCode != null) {

            throw new IllegalArgumentException("The From Account sort code should be null");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be a negative value");
        }

        boolean successfulDeposit = foundAccount.get().deposit(amount);

        if (!successfulDeposit) {
            throw new RuntimeException("Unable to process deposit");
        }

        Transaction transactionEntity = transactionRepo.saveAndFlush(TransactionMapper.instance.transctionDTOToTransaction(transactionDTOToAdd));

        return TransactionMapper.instance.transactionToTransactionRespDTO(transactionEntity);
    }

    @Override
    public TransactionRespDTO addWithdrawToAccount(TransactionReqDTO transactionDTOToAdd){
        Long toAccountNumber = transactionDTOToAdd.getToAccount();
        Integer toAccountSortCode = transactionDTOToAdd.getToAccountSortCode();
        Long fromAccountNumber = transactionDTOToAdd.getFromAccount();
        Integer fromAccountSortCode = transactionDTOToAdd.getFromAccountSortCode();
        BigDecimal amount = transactionDTOToAdd.getAmount();

        if (fromAccountSortCode != sortCode) {
            throw new IllegalArgumentException("The account you're trying to withdraw from is not associated with our bank");
        }

        if (fromAccountNumber == null){
            throw new IllegalArgumentException("From account must not be null");
        }

        Optional<Account> foundAccount = accountRepo.findById(fromAccountNumber);
        if (foundAccount.isEmpty()){
            throw new AccountNonexistentException("The account you're trying to withdraw from doesn't exist in our bank");
        }

        if (toAccountNumber != null) {
            throw new IllegalArgumentException("To Account must be null for a withdrawal");
        }
        if (toAccountSortCode != null) {
            throw new IllegalArgumentException("To Account sort code must be null");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be null or a negative value");
        }

        boolean successfulWithdrawal = foundAccount.get().withdraw(amount);

        if (!successfulWithdrawal) {
            throw new RuntimeException("Unable to complete withdrawal");
        }

        Transaction transactionEntity = transactionRepo.saveAndFlush(TransactionMapper.instance.transctionDTOToTransaction(transactionDTOToAdd));

        return TransactionMapper.instance.transactionToTransactionRespDTO(transactionEntity);
    }

    @Override
    public TransactionRespDTO addTransferToAccount(TransactionReqDTO transactionDTOToAdd){
        Long toAccountNumber = transactionDTOToAdd.getToAccount();
        int toAccountSortCode = transactionDTOToAdd.getToAccountSortCode();
        Long fromAccountNumber = transactionDTOToAdd.getFromAccount();
        int fromAccountSortCode = transactionDTOToAdd.getFromAccountSortCode();
        BigDecimal amount = transactionDTOToAdd.getAmount();

        if (toAccountNumber == null || fromAccountNumber == null){
            throw new IllegalArgumentException("To Account number and From Account number must both be non null for transactions");
        }

        if (toAccountSortCode <= 0 || fromAccountSortCode <= 0) {
            throw new IllegalArgumentException("To Account sort code and From Account sort code must both be non null or positive for transactions");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must be a non-null positive number");
        }

        if (toAccountSortCode == sortCode && fromAccountSortCode == sortCode) {

            if (toAccountNumber.equals(fromAccountNumber)) {
                throw new IllegalArgumentException("You cannot transfer between the same accounts from the same bank");
            }

            Optional<Account> depositAccount = accountRepo.findById(toAccountNumber);
            Optional<Account> withdrawalAccount = accountRepo.findById(fromAccountNumber);

            if (depositAccount.isEmpty() || withdrawalAccount.isEmpty()) {
                throw new AccountNonexistentException("Transfer unable to be processed because one of the accounts is not a part of our bank");
            }

            boolean successfulDeposit = depositAccount.get().deposit(amount);
            boolean successfulWithdraw = withdrawalAccount.get().withdraw(amount);

            if (!(successfulDeposit && successfulWithdraw)) {
                throw new RuntimeException("One of the transactions in the transfer was unsuccessful. Try again.");
            }

            Transaction transactionEntity = transactionRepo.saveAndFlush(TransactionMapper.instance.transctionDTOToTransaction(transactionDTOToAdd));
            return TransactionMapper.instance.transactionToTransactionRespDTO(transactionEntity);

        }else if (!(toAccountSortCode != sortCode && fromAccountSortCode != sortCode)) {
            //Do some work for transfers between different banks; otherwise just throw an error
            Optional<Account> depositAccount = toAccountSortCode == sortCode ? accountRepo.findById(toAccountNumber): Optional.ofNullable(getAccountFromOtherBank(toAccountSortCode, toAccountNumber)); //in actual code we will return whatever we get from the actual bank
            Optional<Account> withdrawalAccount = fromAccountSortCode == sortCode ? accountRepo.findById(fromAccountNumber) : Optional.ofNullable(getAccountFromOtherBank(fromAccountSortCode, fromAccountNumber));


            return null;
        }else {

            throw new IllegalArgumentException("We cannot perform transaction for accounts that are not from our bank");
        }
    }

    private Account getAccountFromOtherBank(int sortCode, Long acctNumber) {
        if (bankRepo.findById(sortCode).isEmpty()) {
            throw new IllegalArgumentException("The bank you're requesting to transfer to or from is not a bank we do transfers with");
        }

        return null;
    }

}
