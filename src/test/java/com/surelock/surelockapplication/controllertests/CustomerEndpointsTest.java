package com.surelock.surelockapplication.customertests;
import com.surelock.surelockapplication.customersmicroservice.controllers.CustomerController;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.services.CustomerService;
import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@Import(CustomerController.class)
@WebMvcTest(CustomerController.class)
public class CustomerEndpointsTest {
    @Autowired
    private MockMvc mockMvc; // fake server
    UUID id = UUID.randomUUID();
    CustomerDTO customerDTO = new CustomerDTO(id, "Kelly", new ArrayList<>());

    @MockitoBean
    CustomerService customerService;

    // ====================
    //  GET
    // ====================
    @Test
    void gotCustomerById() {
        when(customerService.getCustomer(id)).thenReturn(customerDTO);
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/"+id))
                    .andExpect((MockMvcResultMatchers.jsonPath("id").value(id.toString())))
                    .andExpect((MockMvcResultMatchers.jsonPath("fullName").value("Kelly")))
                    .andExpect((MockMvcResultMatchers.jsonPath("accounts").exists()))
                    .andExpect((MockMvcResultMatchers.jsonPath("accounts").isArray()))
                    .andExpect(status().isOk());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void nonExistentCustomer() {
        when(customerService.getCustomer(id)).thenThrow(new AccountNonexistentException("Account doesn't exists"));
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/"+id))
                    .andExpect(status().isNotFound());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void negativeCustomerId() {
        when(customerService.getCustomer(id)).thenReturn(customerDTO);
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/-5"))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void stringCustomerId () {
        when(customerService.getCustomer(id)).thenReturn(customerDTO);
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/'-5'"))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ====================
    //  CREATE
    // ====================
    @Test
    void createNewCustomer() {
        when(customerService.createCustomer("Kelly")).thenReturn(customerDTO);
        try {
            mockMvc.perform(MockMvcRequestBuilders.post("/customer")
                            .content("Kelly")
                            .contentType(MediaType.TEXT_PLAIN)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect((MockMvcResultMatchers.jsonPath("id").value(id.toString())))
                    .andExpect((MockMvcResultMatchers.jsonPath("fullName").value("Kelly")))
                    .andExpect((MockMvcResultMatchers.jsonPath("accounts").exists()))
                    .andExpect((MockMvcResultMatchers.jsonPath("accounts").isArray()))
                    .andExpect(status().isCreated());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void createPreExistingCustomer() {
        when(customerService.createCustomer("Kelly")).thenThrow(new IllegalArgumentException("Customer already exists"));
        try {
            mockMvc.perform(MockMvcRequestBuilders.post("/customer")
                            .content("Kelly")
                            .contentType(MediaType.TEXT_PLAIN)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isAlreadyReported());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void customerIsNull() {
        when(customerService.createCustomer("")).thenThrow(new NullPointerException("Name cannot be null"));
        try {
            mockMvc.perform(MockMvcRequestBuilders.post("/customer"))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ====================
    //  DELETE
    // ====================
    @Test
    void deleteCustomer() {
        when(customerService.deleteCustomer(id)).thenReturn(BigDecimal.TEN);
        try {
            mockMvc.perform(MockMvcRequestBuilders.delete("/customer/"+id))
                    .andExpect(status().isNoContent());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void deleteNonExistingCust() {
        when(customerService.deleteCustomer(id)).thenThrow(new AccountNonexistentException("Customer by this " +
                "ID doesn't exist."));
        try {
            mockMvc.perform(MockMvcRequestBuilders.delete("/customer/"+id))
                    .andExpect(status().isNotFound());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
