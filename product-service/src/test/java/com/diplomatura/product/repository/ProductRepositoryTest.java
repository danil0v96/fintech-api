package com.diplomatura.product.repository;

import com.diplomatura.product.entity.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class ProductRepositoryTest {
    @Autowired ProductRepository productRepository;
    @Autowired AccountRepository accountRepository;

    @Test
    void findsProductsByCustomerId() {
        accountRepository.save(new Account("1234567890123456789012", "ana.cuenta", 7L));
        assertEquals(1, productRepository.findByCustomerId(7L).size());
    }
}
