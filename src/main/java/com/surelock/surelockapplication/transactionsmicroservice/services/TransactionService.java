package com.surelock.surelockapplication.transactionsmicroservice.services;



import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionDTO;

import java.util.List;
import java.util.UUID;

public interface TransactionService {
    List<TransactionDTO> getAllTransactionsByAccount(UUID id);
    TransactionDTO addDepositToAccount(TransactionDTO transactionDTOToAdd);
    TransactionDTO addWithdrawToAccount(TransactionDTO transactionDTOToAdd);
    TransactionDTO addTransferToAccount(TransactionDTO transactionDTOToAdd);

}
