package com.surelock.surelockapplication.customersmicroservice.services;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public interface CustomerService {
    CustomerDTO getCustomer(UUID id);
    CustomerDTO createCustomer(String name);
    BigDecimal deleteCustomer(UUID id);
}
