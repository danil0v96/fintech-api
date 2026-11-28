package com.diplomatura.customer.controller;

import com.diplomatura.customer.exception.GlobalExceptionHandler;
import com.diplomatura.customer.service.CustomerService;
import feign.FeignException;
import feign.Request;
import feign.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.charset.StandardCharsets;
import java.util.Map;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProductServiceUnavailableTest {
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        CustomerService service = mock(CustomerService.class);
        Request request = Request.create(Request.HttpMethod.GET, "/products/customer/1", Map.of(), null, StandardCharsets.UTF_8, null);
        FeignException exception = FeignException.errorStatus("ProductClient#findByCustomerId",
                Response.builder().request(request).status(503).reason("Unavailable").headers(Map.of()).build());
        when(service.findWithProducts(1L)).thenThrow(exception);
        mockMvc = MockMvcBuilders.standaloneSetup(new CustomerController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void returnsServiceUnavailableWhenProductServiceFails() throws Exception {
        mockMvc.perform(get("/customers/1/products"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value(503));
    }
}
