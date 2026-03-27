package com.surelock.surelockapplication.transactionsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.services.AccountService;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionDTO;
import com.surelock.surelockapplication.transactionsmicroservice.repos.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LocalTransactionService implements TransactionService{
    //might change dependency to accountRepo if accountService doesn't return the information I need: whether or not an account exists in the database
    public LocalTransactionService(TransactionRepository transactionRepository, AccountService accountService){

    }

    @Override
    public List<TransactionDTO> getAllTransactionsByAccount(UUID id){
        return null;
    }

    @Override
    public TransactionDTO addDepositToAccount(TransactionDTO transactionDTOToAdd){
        return null;
    }

    @Override
    public TransactionDTO addWithdrawToAccount(TransactionDTO transactionDTOToAdd){
        return null;
    }

    @Override
    public TransactionDTO addTransferToAccount(TransactionDTO transactionDTOToAdd){
        return null;
    }

}
