package com.surelock.surelockapplication.accountsmicroservice.controllers;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;

import java.util.List;
import java.util.UUID;

public interface TransactionRepository {
    List<Transaction> getAllTransactionsByAccount(UUID id);
}
