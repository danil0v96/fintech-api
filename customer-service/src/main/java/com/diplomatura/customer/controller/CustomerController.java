package com.diplomatura.customer.controller;

import com.diplomatura.customer.dto.CreateIndividualCustomerRequest;
import com.diplomatura.customer.dto.CreateLegalEntityCustomerRequest;
import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.dto.CustomerWithProductsResponse;
import com.diplomatura.customer.dto.UpdateIndividualCustomerRequest;
import com.diplomatura.customer.dto.UpdateLegalEntityCustomerRequest;
import com.diplomatura.customer.enums.CustomerType;
import com.diplomatura.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<CustomerResponse> findAll(@RequestParam(required = false) CustomerType type) {
        return service.findAll(type);
    }

    @GetMapping("/{id}")
    public CustomerResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/products")
    public CustomerWithProductsResponse findWithProducts(@PathVariable Long id) {
        return service.findWithProducts(id);
    }

    @PostMapping("/individuals")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse createIndividual(@Valid @RequestBody CreateIndividualCustomerRequest request) {
        return service.createIndividual(request);
    }

    @PostMapping("/legal-entities")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse createLegalEntity(@Valid @RequestBody CreateLegalEntityCustomerRequest request) {
        return service.createLegalEntity(request);
    }

    @PutMapping("/individuals/{id}")
    public CustomerResponse updateIndividual(@PathVariable Long id,
                                             @Valid @RequestBody UpdateIndividualCustomerRequest request) {
        return service.updateIndividual(id, request);
    }

    @PutMapping("/legal-entities/{id}")
    public CustomerResponse updateLegalEntity(@PathVariable Long id,
                                              @Valid @RequestBody UpdateLegalEntityCustomerRequest request) {
        return service.updateLegalEntity(id, request);
    }
}
