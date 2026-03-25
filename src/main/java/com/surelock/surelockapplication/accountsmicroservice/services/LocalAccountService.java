package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import org.springframework.stereotype.Service;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class LocalAccountService implements AccountService {

    private final AccountRepository repository;
    private final CustomerRepo customerRepo;

    public LocalAccountService(AccountRepository repository,  CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
        this.repository = repository;
    }

    @Override
    public List<Account> findAll() {

        return repository.findAll();
    }

    @Override
    public Optional<AccountResponse> findByAccountNumber(Long accountNumber) {

//        Optional<Account> accountEntity = repository.findById(accountNumber);

        return repository.findById(accountNumber).map(AccountResponse::new);

    }

    @Override
    public BigDecimal deleteByAccountNumber(Long accountNumber) {
        Optional<Account> accOptional = repository.findById(accountNumber);

        BigDecimal balance;

        if (accOptional.isPresent()) {
                Account acc = accOptional.get();
                balance = acc.getBalance();
                repository.delete(acc);
                return balance;
        }else {
           throw new AccountNonexistentException("Account with " + accountNumber + " not found!");
        }

    }


//    @Override
//    public AccountResponse addAccount(OpenAccountRequest request) {
//
//        return repository.save(request);
//    }

    @Override
    public AccountResponse addAccount(OpenAccountRequest request) {
        CustomerEntity customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Account accountToSave = new Account();
        accountToSave.setAccountName(request.getAccountName());
        accountToSave.setOpeningBalance(request.getOpeningBalance());
        accountToSave.getSortCode();
        accountToSave.setCustomerId(request.getCustomerId());


        Account savedAccount = repository.save(accountToSave);
        return new AccountResponse(savedAccount);
    }


}
