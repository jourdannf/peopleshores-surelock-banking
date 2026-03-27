package com.surelock.surelockapplication.customertests;
import com.surelock.surelockapplication.customersmicroservice.controllers.CustomerController;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.services.CustomerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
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

    // GETs
    @Test
    void getCustomerByIdTypical() {
        when(customerService.getCustomer(id)).thenReturn(customerDTO);
        // response
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/"+id))
                    .andExpect((MockMvcResultMatchers.jsonPath("id").value(id.toString())))
                    .andExpect((MockMvcResultMatchers.jsonPath("fullName").value("Kelly")))
                    .andExpect((MockMvcResultMatchers.jsonPath("accounts").isArray()))
                    .andExpect((MockMvcResultMatchers.jsonPath("accounts").exists()))
                    .andExpect(status().isOk());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void getCustomerByIdBoundary() {
        when(customerService.getCustomer(id)).thenReturn(customerDTO);
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/'-5'"))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void getCustomerByIdErroneous () {
        when(customerService.getCustomer(id)).thenReturn(customerDTO);
        try {
            mockMvc.perform(MockMvcRequestBuilders.get("/customer/-5"))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
