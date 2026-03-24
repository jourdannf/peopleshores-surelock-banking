package com.surelock.surelockapplication.customersmicroservice.services;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface CustomerService {
    CustomerDTO getCustomer();
    CustomerDTO createCustomer(String name);
    BigDecimal deleteCustomer();
}
