package com.diplomatura.product.mapper;

import com.diplomatura.product.dto.CreateAccountRequest;
import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.entity.Account;
import com.diplomatura.product.entity.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductMapperTest {
    private ProductMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new ProductMapper(List.of(new AccountMapper()));
    }

    @Test
    void mapsAccountWithItsStrategy() {
        ProductResponse response = mapper.toResponse(
                new Account("1234567890123456789012", "ana.cuenta", 1L));

        assertEquals("ACCOUNT", response.type());
        assertEquals("ana.cuenta", response.alias());
    }

    @Test
    void mapsAccountRequestToEntity() {
        AccountMapper accountMapper = new AccountMapper();

        Account account = accountMapper.toEntity(
                new CreateAccountRequest("1234567890123456789012", "ana.cuenta", 1L));

        assertEquals("1234567890123456789012", account.getCbu());
        assertEquals("ana.cuenta", account.getAlias());
        assertEquals(1L, account.getCustomerId());
    }

    @Test
    void rejectsProductWithoutRegisteredStrategy() {
        Product unsupportedProduct = new UnsupportedProduct(1L);

        assertThrows(IllegalArgumentException.class, () -> mapper.toResponse(unsupportedProduct));
    }

    private static class UnsupportedProduct extends Product {
        private UnsupportedProduct(Long customerId) {
            super(customerId);
        }
    }
}
