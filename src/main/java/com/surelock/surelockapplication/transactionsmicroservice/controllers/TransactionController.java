package com.surelock.surelockapplication.transactionsmicroservice.controllers;

import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionReqDTO;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionRespDTO;
import com.surelock.surelockapplication.transactionsmicroservice.services.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.security.auth.login.AccountNotFoundException;

@RestController
@RequestMapping("/transaction")
@CrossOrigin
public class TransactionController {
    @Autowired
    TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionRespDTO> makeTransaction(@RequestBody(required = false) TransactionReqDTO transactionDTO) {
        TransactionRespDTO response = null;

        switch(transactionDTO.type) {
            case "DEPOSIT":
                try {
                    response = transactionService.addDepositToAccount(transactionDTO);

                } catch (AccountNonexistentException e) {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
                }
                break;
            case "WITHDRAWAL":
                try {
                    response = transactionService.addWithdrawToAccount(transactionDTO);

                } catch (AccountNonexistentException e) {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
                } catch (RuntimeException e) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
                }
                break;
            case "TRANSFER":
                try {
                    response = transactionService.addTransferToAccount(transactionDTO);

                } catch (AccountNonexistentException e) {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
                } catch (RuntimeException e) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
                }
                break;
            default:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This request is of an invalid type");
        }

        if (response != null) {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }

        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
