package com.surelock.surelockapplication.transactionsmicroservice.mappers;

import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionReqDTO;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionRespDTO;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TransactionMapper {
    TransactionMapper instance = Mappers.getMapper(TransactionMapper.class);

    @Mapping(source="toAccountNumber", target="toAccount")
    @Mapping(source="fromAccountNumber", target="fromAccount")
    @Mapping(source="date", target="time")
    TransactionRespDTO transactionToTransactionRespDTO(Transaction transaction);

    @Mapping(source="toAccount", target="toAccountNumber")
    @Mapping(source="fromAccount", target="fromAccountNumber")
    Transaction transctionDTOToTransaction(TransactionReqDTO transactionDTO);

}
