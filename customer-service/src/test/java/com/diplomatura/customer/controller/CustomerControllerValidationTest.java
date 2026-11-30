package com.diplomatura.customer.controller;

import com.diplomatura.customer.exception.GlobalExceptionHandler;
import com.diplomatura.customer.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CustomerControllerValidationTest {
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        CustomerController controller = new CustomerController(mock(CustomerService.class));
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void rejectsInvalidIndividualRequest() throws Exception {
        mockMvc.perform(post("/customers/individuals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"lastName\":\"\",\"email\":\"bad\",\"document\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
