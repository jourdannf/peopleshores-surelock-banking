package com.surelock.surelockapplication.customersmicroservice.repos;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CustomerRepo extends JpaRepository<CustomerEntity, UUID>{
    CustomerDTO findById();
}
