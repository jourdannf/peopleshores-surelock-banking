package com.surelock.surelockapplication.accountsmicroservice.response;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface AccountMapper {

//    AccountMapper instance = Mappers.getMapper(AccountMapper.class);

    AccountResponse toResponse(Account account);

//    Account toEntity(OpenAccountRequest request);

    default AccountResponse toResponse(Optional<Account> account) {
        return account.map(this::toResponse).orElse(null);
    }
}


