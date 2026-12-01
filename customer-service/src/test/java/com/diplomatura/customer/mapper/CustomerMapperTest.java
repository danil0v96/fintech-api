package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CreateIndividualCustomerRequest;
import com.diplomatura.customer.dto.CreateLegalEntityCustomerRequest;
import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.dto.UpdateIndividualCustomerRequest;
import com.diplomatura.customer.dto.UpdateLegalEntityCustomerRequest;
import com.diplomatura.customer.entity.Customer;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.entity.LegalEntityCustomer;
import com.diplomatura.customer.enums.CustomerType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomerMapperTest {
    private CustomerMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new CustomerMapper(List.of(
                new IndividualCustomerMapper(),
                new LegalEntityCustomerMapper()));
    }

    @Test
    void mapsIndividualCustomerWithItsStrategy() {
        CustomerResponse response = mapper.toResponse(
                new IndividualCustomer("Ana", "Pérez", "ana@mail.com", "30111222"));

        assertEquals(CustomerType.INDIVIDUAL, response.type());
        assertEquals("Ana", response.name());
        assertNull(response.businessName());
    }

    @Test
    void mapsLegalEntityCustomerWithItsStrategy() {
        CustomerResponse response = mapper.toResponse(
                new LegalEntityCustomer("Fintech SA", "info@fintech.com", "30712345678"));

        assertEquals(CustomerType.LEGAL_ENTITY, response.type());
        assertEquals("Fintech SA", response.businessName());
        assertNull(response.name());
    }

    @Test
    void mapsIndividualRequestToEntity() {
        IndividualCustomerMapper individualMapper = new IndividualCustomerMapper();

        IndividualCustomer customer = individualMapper.toEntity(
                new CreateIndividualCustomerRequest("Ana", "Pérez", "ana@mail.com", "30111222"));

        assertEquals("Ana", customer.getName());
        assertEquals("Pérez", customer.getLastName());
        assertEquals("ana@mail.com", customer.getEmail());
        assertEquals("30111222", customer.getDocument());
    }

    @Test
    void updatesIndividualEntityFromRequest() {
        IndividualCustomerMapper individualMapper = new IndividualCustomerMapper();
        IndividualCustomer customer = new IndividualCustomer("Ana", "Pérez", "ana@mail.com", "30111222");

        individualMapper.updateEntity(customer,
                new UpdateIndividualCustomerRequest("Ana María", "Gómez", "nueva@mail.com", "30999888"));

        assertEquals("Ana María", customer.getName());
        assertEquals("Gómez", customer.getLastName());
        assertEquals("nueva@mail.com", customer.getEmail());
        assertEquals("30999888", customer.getDocument());
    }

    @Test
    void mapsLegalEntityRequestToEntity() {
        LegalEntityCustomerMapper legalEntityMapper = new LegalEntityCustomerMapper();

        LegalEntityCustomer customer = legalEntityMapper.toEntity(
                new CreateLegalEntityCustomerRequest("Fintech SA", "info@fintech.com", "30712345678"));

        assertEquals("Fintech SA", customer.getBusinessName());
        assertEquals("info@fintech.com", customer.getEmail());
        assertEquals("30712345678", customer.getCuit());
    }

    @Test
    void updatesLegalEntityFromRequest() {
        LegalEntityCustomerMapper legalEntityMapper = new LegalEntityCustomerMapper();
        LegalEntityCustomer customer = new LegalEntityCustomer("Fintech SA", "info@fintech.com", "30712345678");

        legalEntityMapper.updateEntity(customer,
                new UpdateLegalEntityCustomerRequest("Fintech SRL", "contacto@fintech.com", "30787654321"));

        assertEquals("Fintech SRL", customer.getBusinessName());
        assertEquals("contacto@fintech.com", customer.getEmail());
        assertEquals("30787654321", customer.getCuit());
    }

    @Test
    void rejectsCustomerWithoutRegisteredStrategy() {
        Customer unsupportedCustomer = new UnsupportedCustomer("unsupported@mail.com");

        assertThrows(IllegalArgumentException.class, () -> mapper.toResponse(unsupportedCustomer));
    }

    private static class UnsupportedCustomer extends Customer {
        private UnsupportedCustomer(String email) {
            super(email);
        }

        @Override
        public CustomerType getCustomerType() {
            return CustomerType.INDIVIDUAL;
        }
    }
}
