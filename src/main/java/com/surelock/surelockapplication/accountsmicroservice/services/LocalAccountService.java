package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.exceptions.CustomerNotFoundException;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountMapper;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class LocalAccountService implements AccountService {

    private final AccountRepository repository;
    private final CustomerRepo customerRepo;
    private final AccountMapper mapper;

    Dotenv dotenv = Dotenv.configure().load();
    private final int sortCode = Integer.parseInt(dotenv.get("SORT_CODE"));


    public LocalAccountService(AccountRepository repository, CustomerRepo customerRepo, AccountMapper mapper) {
        this.customerRepo = customerRepo;
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<Account> findAll() {

        return repository.findAll();
    }

    @Override
    public AccountResponse findByAccountNumber(Long accountNumber) {
        Account account = repository.findById(accountNumber)
                .orElseThrow(() -> new AccountNonexistentException("Account not found"));

        return (mapper.toResponse(account));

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
           throw new AccountNonexistentException("Account with account number " + accountNumber + " not found!");
        }

    }


    @Override
    @Transactional
    public AccountResponse addAccount(OpenAccountRequest request) {
        CustomerEntity customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer doesn't exist!"));

        Account accountToSave = new Account();
        accountToSave.setOpeningBalance(request.getOpeningBalance());
        accountToSave.setAccountName(request.getAccountName());
        accountToSave.setSortCode(sortCode);
        accountToSave.setCustomerId(customer.getId());
        accountToSave.setAccHolder(customer.getFullName());
        accountToSave.setBalance(request.getOpeningBalance());

        Account savedAccount = repository.save(accountToSave);

        return mapper.toResponse(savedAccount);
    }



}
