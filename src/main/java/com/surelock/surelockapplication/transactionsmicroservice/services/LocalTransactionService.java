package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;

import java.util.List;
import java.util.UUID;

public class LocalTransactionService implements TransactionService{
    public LocalTransactionService(TransactionRepository transactionRepository){

    }

    @Override
    public List<Transaction> getAllTransactionsByAccount(UUID id){
        return null;
    }

    @Override
    public Transaction addDepositToAccount(UUID id, Transaction transactionToAdd){
        return null;
    }

    @Override
    public Transaction addWithdrawToAccount(UUID id, Transaction transactionToAdd){
        return null;
    }

    @Override
    public Transaction addTransferToAccount(UUID id, Transaction transactionToAdd){
        return null;
    }

}
