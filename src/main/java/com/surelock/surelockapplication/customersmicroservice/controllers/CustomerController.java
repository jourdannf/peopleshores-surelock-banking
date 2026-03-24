package com.surelock.surelockapplication.customersmicroservice.controllers;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
@CrossOrigin
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    // try-catch of what CustomerService returns, also check if response is null...
    // if it's a exception, handle it by throwing ResponseStatusException
    // if it's good, return a ResponseEntity with the correct status code and content
    @GetMapping("/{id}")
    public CustomerDTO getCustomer(@PathVariable UUID id) {
        return customerService.getCustomer(id);
    }

    @PostMapping("/customer")
    public CustomerDTO createCustomer(String name) {
        return customerService.createCustomer(name);
    }

    @DeleteMapping("/{id}")
    public BigDecimal deleteCustomer(@PathVariable UUID id) {
        return customerService.deleteCustomer(id);
    }
}
