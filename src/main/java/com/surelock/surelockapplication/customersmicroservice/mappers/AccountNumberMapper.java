package com.surelock.surelockapplication.customersmicroservice.mappers;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.ArrayList;
import java.util.List;

@Mapper
public interface AccountNumberMapper {
    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "accountNumber", target = "accountNumber")
    default List<Long> accountEntityToAccountDTO(List<Account> accounts) {
        List<Long> accountNumbers = new ArrayList<>();
        for (Account account : accounts) {
            accountNumbers.add(account.getAccountNumber());
        }
        return accountNumbers;
    }

}
