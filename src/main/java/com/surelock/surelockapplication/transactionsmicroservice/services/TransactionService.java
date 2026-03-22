package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;

import java.util.List;
import java.util.UUID;

public interface TransactionService {
    List<Transaction> getAllTransactionsByAccount(UUID id);
    Transaction addDepositToAccount(UUID id, Transaction transactionToAdd);
    Transaction addWithdrawToAccount(UUID id, Transaction transactionToAdd);
    Transaction addTransferToAccount(UUID id, Transaction transactionToAdd);

}
