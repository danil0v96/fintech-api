package com.diplomatura.customer.repository;

import com.diplomatura.customer.entity.IndividualCustomer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class CustomerRepositoryTest {
    @Autowired CustomerRepository repository;

    @Test
    void findsCustomersByDiscriminatorType() {
        repository.save(new IndividualCustomer("Ana", "Pérez", "ana@mail.com", "30111222"));
        assertEquals(1, repository.findAll().size());
    }
}
