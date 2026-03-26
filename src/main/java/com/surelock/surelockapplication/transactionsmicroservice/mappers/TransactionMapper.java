package com.surelock.surelockapplication.transactionsmicroservice.mappers;

import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionDTO;
import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TransactionMapper {
    TransactionMapper instance = Mappers.getMapper(TransactionMapper.class);

    @Mapping(source="toAccountNumber", target="toAccount")
    @Mapping(source="fromAccountNumber", target="fromAccount")
    TransactionDTO transactionToTransactionDTO(Transaction transaction);

    @Mapping(source="toAccount", target="toAccountNumber")
    @Mapping(source="fromAccount", target="fromAccountNumber")
    Transaction transctionDTOToTransaction(TransactionDTO transactionDTO);

}
