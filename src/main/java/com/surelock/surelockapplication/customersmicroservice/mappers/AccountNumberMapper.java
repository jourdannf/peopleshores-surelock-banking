package com.surelock.surelockapplication.customersmicroservice.mappers;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.entitites.AccountDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface AccountNumberMapper {
    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "accountNumber", target = "accountNumber")
    AccountDTO accountEntityToAccountDTO(Account accountEntity);
}
