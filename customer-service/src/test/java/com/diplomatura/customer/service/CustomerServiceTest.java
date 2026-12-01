package com.diplomatura.customer.service;

import com.diplomatura.customer.client.ProductClient;
import com.diplomatura.customer.dto.CreateIndividualCustomerRequest;
import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.dto.ProductResponse;
import com.diplomatura.customer.dto.UpdateIndividualCustomerRequest;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.enums.CustomerType;
import com.diplomatura.customer.exception.CustomerNotFoundException;
import com.diplomatura.customer.mapper.CustomerMapper;
import com.diplomatura.customer.mapper.IndividualCustomerMapper;
import com.diplomatura.customer.mapper.LegalEntityCustomerMapper;
import com.diplomatura.customer.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {
    @Mock CustomerRepository repository;
    @Mock ProductClient productClient;
    private CustomerService service;

    @BeforeEach
    void setUp() {
        IndividualCustomerMapper individualMapper = new IndividualCustomerMapper();
        LegalEntityCustomerMapper legalEntityMapper = new LegalEntityCustomerMapper();
        CustomerMapper mapper = new CustomerMapper(List.of(
                individualMapper,
                legalEntityMapper));
        service = new CustomerService(repository, mapper, individualMapper, legalEntityMapper, productClient);
    }

    @Test
    void createsIndividualCustomer() {
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        CustomerResponse response = service.createIndividual(
                new CreateIndividualCustomerRequest("Ana", "Pérez", "ana@mail.com", "30111222"));
        assertEquals(CustomerType.INDIVIDUAL, response.type());
        assertEquals("Ana", response.name());
    }

    @Test
    void findsCustomerById() {
        when(repository.findById(1L)).thenReturn(Optional.of(customer()));
        assertEquals("ana@mail.com", service.findById(1L).email());
    }

    @Test
    void throwsWhenCustomerDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(CustomerNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void filtersCustomersByType() {
        when(repository.findAll()).thenReturn(List.of(customer()));
        assertEquals(1, service.findAll(CustomerType.INDIVIDUAL).size());
    }

    @Test
    void updatesIndividualCustomer() {
        when(repository.findById(1L)).thenReturn(Optional.of(customer()));
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        CustomerResponse response = service.updateIndividual(1L,
                new UpdateIndividualCustomerRequest("Ana María", "Pérez", "nueva@mail.com", "30111222"));
        assertEquals("Ana María", response.name());
        assertEquals("nueva@mail.com", response.email());
    }

    @Test
    void combinesCustomerWithProducts() {
        when(repository.findById(1L)).thenReturn(Optional.of(customer()));
        when(productClient.findByCustomerId(1L)).thenReturn(List.of(
                new ProductResponse(10L, "ACCOUNT", 1L, "ACTIVE", "123", "alias", null)));
        assertEquals(1, service.findWithProducts(1L).products().size());
    }

    private IndividualCustomer customer() {
        return new IndividualCustomer("Ana", "Pérez", "ana@mail.com", "30111222");
    }
}
