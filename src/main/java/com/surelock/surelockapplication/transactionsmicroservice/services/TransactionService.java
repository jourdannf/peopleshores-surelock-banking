package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;

import java.util.List;

public interface TransactionService {
    List<Transaction> getAllTransactionsByAccount(Account account);
    Transaction addTransactionToAccount(Account account);

}
