package com.surelock.surelockapplication.transactionsmicroservice.services;



import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionReqDTO;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionRespDTO;

import java.util.List;
import java.util.UUID;

public interface TransactionService {
    List<TransactionRespDTO> getAllTransactionsByAccount(UUID id);
    TransactionRespDTO addDepositToAccount(TransactionReqDTO transactionDTOToAdd);
    TransactionRespDTO addWithdrawToAccount(TransactionReqDTO transactionDTOToAdd);
    TransactionRespDTO addTransferToAccount(TransactionReqDTO transactionDTOToAdd);

}
