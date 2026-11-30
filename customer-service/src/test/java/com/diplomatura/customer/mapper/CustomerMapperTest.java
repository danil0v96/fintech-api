package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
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
