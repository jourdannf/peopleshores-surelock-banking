package com.surelock.surelockapplication.accountsmicroservice.controllers;

import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import com.surelock.surelockapplication.accountsmicroservice.response.DeleteAccountResponse;
import com.surelock.surelockapplication.accountsmicroservice.services.AccountService;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;

@RestController
@RequestMapping("/account")
@CrossOrigin
public class AccountController {
    @Autowired
    AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> postAccount(@RequestBody OpenAccountRequest request) {
        AccountResponse response = accountService.addAccount(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("{accountNumber}")
    public AccountResponse getAccount(@PathVariable Long accountNumber) {
        return accountService.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNonexistentException("Account Not Found"));
    }

    @DeleteMapping("{accountNumber}")
    public ResponseEntity<DeleteAccountResponse> deletebyAccountNumber(@PathVariable Long accountNumber) {

        BigDecimal response = accountService.deleteByAccountNumber(accountNumber);
        DeleteAccountResponse result = new DeleteAccountResponse();
        result.setBalance(response);
        return new ResponseEntity<>(result, HttpStatus.NO_CONTENT);
    }



}