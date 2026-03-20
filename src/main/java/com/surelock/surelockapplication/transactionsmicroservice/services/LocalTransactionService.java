package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.controllers.TransactionRepository;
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
    public Transaction addTransactionToAccount(UUID id){
        return null;
    }
}
