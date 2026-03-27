package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    List<Account> findAll();

    AccountResponse findByAccountNumber(Long accountNumber);

    BigDecimal deleteByAccountNumber(Long accountNumber);

    AccountResponse addAccount(OpenAccountRequest request);
}
