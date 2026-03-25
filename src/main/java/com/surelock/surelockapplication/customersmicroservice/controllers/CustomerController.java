package com.surelock.surelockapplication.customersmicroservice.controllers;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.services.CustomerService;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
@CrossOrigin
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable UUID id) {
        try {
            CustomerDTO response = customerService.getCustomer(id);
            if (response != null) {
                return new ResponseEntity<>(response, HttpStatus.OK);
            }
        } catch (AccountNonexistentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PostMapping("/customer")
    public ResponseEntity<CustomerDTO> createCustomer(String name) {
        try {
            CustomerDTO response = customerService.createCustomer(name);
            if (response != null) {
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            }
        } catch (AccountNonexistentException e) {
            throw new ResponseStatusException(HttpStatus.ALREADY_REPORTED, e.getMessage());
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BigDecimal> deleteCustomer(@PathVariable UUID id) {
        try {
            BigDecimal response = customerService.deleteCustomer(id);
            if (response != null) {
                return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
            }
        } catch (AccountNonexistentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
