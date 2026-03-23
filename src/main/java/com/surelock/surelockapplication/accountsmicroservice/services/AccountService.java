package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;

import java.util.UUID;

public interface AccountService {
    Account getAccountByAccountNumber(Long accountNumber);
}
