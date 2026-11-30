package com.diplomatura.customer.service;

import com.diplomatura.customer.client.ProductClient;
import com.diplomatura.customer.dto.CreateIndividualCustomerRequest;
import com.diplomatura.customer.dto.CreateLegalEntityCustomerRequest;
import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.dto.CustomerWithProductsResponse;
import com.diplomatura.customer.dto.UpdateIndividualCustomerRequest;
import com.diplomatura.customer.dto.UpdateLegalEntityCustomerRequest;
import com.diplomatura.customer.entity.Customer;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.entity.LegalEntityCustomer;
import com.diplomatura.customer.enums.CustomerType;
import com.diplomatura.customer.exception.CustomerNotFoundException;
import com.diplomatura.customer.exception.CustomerTypeMismatchException;
import com.diplomatura.customer.mapper.CustomerMapper;
import com.diplomatura.customer.mapper.IndividualCustomerMapper;
import com.diplomatura.customer.mapper.LegalEntityCustomerMapper;
import com.diplomatura.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;
    private final IndividualCustomerMapper individualMapper;
    private final LegalEntityCustomerMapper legalEntityMapper;
    private final ProductClient productClient;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper,
                           IndividualCustomerMapper individualMapper,
                           LegalEntityCustomerMapper legalEntityMapper,
                           ProductClient productClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.individualMapper = individualMapper;
        this.legalEntityMapper = legalEntityMapper;
        this.productClient = productClient;
    }

    public List<CustomerResponse> findAll(CustomerType type) {
        return repository.findAll().stream()
                .filter(customer -> type == null || customer.getCustomerType() == type)
                .map(mapper::toResponse)
                .toList();
    }

    public CustomerResponse findById(Long id) {
        return mapper.toResponse(findEntityById(id));
    }

    public CustomerWithProductsResponse findWithProducts(Long id) {
        CustomerResponse customer = findById(id);
        return new CustomerWithProductsResponse(customer, productClient.findByCustomerId(id));
    }

    public Customer findEntityById(Long id) {
        return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public CustomerResponse createIndividual(CreateIndividualCustomerRequest request) {
        IndividualCustomer customer = individualMapper.toEntity(request);
        return mapper.toResponse(repository.save(customer));
    }

    public CustomerResponse createLegalEntity(CreateLegalEntityCustomerRequest request) {
        LegalEntityCustomer customer = legalEntityMapper.toEntity(request);
        return mapper.toResponse(repository.save(customer));
    }

    public CustomerResponse updateIndividual(Long id, UpdateIndividualCustomerRequest request) {
        Customer customer = findEntityById(id);
        if (!(customer instanceof IndividualCustomer individual)) {
            throw new CustomerTypeMismatchException(id, CustomerType.INDIVIDUAL.name());
        }
        individualMapper.updateEntity(individual, request);
        return mapper.toResponse(repository.save(individual));
    }

    public CustomerResponse updateLegalEntity(Long id, UpdateLegalEntityCustomerRequest request) {
        Customer customer = findEntityById(id);
        if (!(customer instanceof LegalEntityCustomer legal)) {
            throw new CustomerTypeMismatchException(id, CustomerType.LEGAL_ENTITY.name());
        }
        legalEntityMapper.updateEntity(legal, request);
        return mapper.toResponse(repository.save(legal));
    }
}
