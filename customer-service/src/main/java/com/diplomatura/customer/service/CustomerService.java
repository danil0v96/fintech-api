package com.diplomatura.customer.service;

import com.diplomatura.customer.dto.CreateIndividualCustomerRequest;
import com.diplomatura.customer.dto.CreateLegalEntityCustomerRequest;
import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.entity.Customer;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.entity.LegalEntityCustomer;
import com.diplomatura.customer.enums.CustomerType;
import com.diplomatura.customer.exception.CustomerNotFoundException;
import com.diplomatura.customer.mapper.CustomerMapper;
import com.diplomatura.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<CustomerResponse> findAll(CustomerType type) {
        List<Customer> customers = type == null ? repository.findAll() : repository.findByCustomerType(type);
        return customers.stream().map(mapper::toResponse).toList();
    }

    public CustomerResponse findById(Long id) {
        return mapper.toResponse(findEntityById(id));
    }

    public Customer findEntityById(Long id) {
        return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public CustomerResponse createIndividual(CreateIndividualCustomerRequest request) {
        IndividualCustomer customer = new IndividualCustomer(request.name(), request.lastName(), request.email(), request.document());
        return mapper.toResponse(repository.save(customer));
    }

    public CustomerResponse createLegalEntity(CreateLegalEntityCustomerRequest request) {
        LegalEntityCustomer customer = new LegalEntityCustomer(request.businessName(), request.email(), request.cuit());
        return mapper.toResponse(repository.save(customer));
    }
}
