package com.surelock.surelockapplication.customersmicroservice.mappers;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.entitites.AccountDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper
public interface CustomerMapper {
    CustomerMapper instance = Mappers.getMapper(CustomerMapper.class);
    CustomerDTO customerEntityToCustomerDTO(CustomerEntity customer);
    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "accounts.accountNumber", target = "accountNumber")
    List<Long> map(List<Account> accounts);
}
