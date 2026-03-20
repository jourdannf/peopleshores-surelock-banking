package com.surelock.surelockapplication.controllertests;


import com.surelock.surelockapplication.controllers.SortCodeController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@Import(SortCodeController.class)
@WebMvcTest(SortCodeController.class)
public class SortCodeEndpointsTest {
    @Autowired
    private MockMvc mockMvc;

    @Value("${sort_code}")
    private String sortCode;

    @Test
    void getSortCode() {
        try {
            mockMvc.perform(get("/sortCode"))
                    .andExpect(MockMvcResultMatchers.content().string(sortCode))
                    .andExpect(status().isOk());
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
