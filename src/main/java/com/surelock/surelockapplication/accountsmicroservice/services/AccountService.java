package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface AccountService {
    List<Account> findAll();

    Optional<AccountResponse> findByAccountNumber(Long accountNumber);

    BigDecimal deleteByAccountNumber(Long accountNumber);

    AccountResponse addAccount(OpenAccountRequest request);
}
