package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;

import java.util.List;
import java.util.UUID;

public interface TransactionService {
    List<Transaction> getAllTransactionsByAccount(UUID id);
    Transaction addTransactionToAccount(UUID id);

}
