package com.surelock.surelockapplication.customersmicroservice.mappers;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper (uses={AccountNumberMapper.class})
public interface CustomerMapper {
    CustomerMapper instance = Mappers.getMapper(CustomerMapper.class);
    CustomerDTO customerEntityToCustomerDTO(CustomerEntity customer);
}
