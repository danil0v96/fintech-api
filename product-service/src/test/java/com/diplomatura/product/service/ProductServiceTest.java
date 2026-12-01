package com.diplomatura.product.service;

import com.diplomatura.product.dto.CreateAccountRequest;
import com.diplomatura.product.entity.Account;
import com.diplomatura.product.enums.ProductStatus;
import com.diplomatura.product.exception.CbuAlreadyExistsException;
import com.diplomatura.product.exception.ProductNotFoundException;
import com.diplomatura.product.mapper.AccountMapper;
import com.diplomatura.product.mapper.ProductMapper;
import com.diplomatura.product.repository.AccountRepository;
import com.diplomatura.product.repository.ProductRepository;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository productRepository;
    @Mock AccountRepository accountRepository;
    private ProductService service;

    @BeforeEach
    void setUp() {
        AccountMapper accountMapper = new AccountMapper();
        service = new ProductService(productRepository, accountRepository,
                new ProductMapper(List.of(accountMapper)), accountMapper);
    }

    @Test
    void createsAccount() {
        when(accountRepository.existsByCbu("1234567890123456789012")).thenReturn(false);
        when(accountRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        assertEquals(ProductStatus.ACTIVE, service.createAccount(request()).status());
    }

    @Test
    void rejectsDuplicatedCbu() {
        when(accountRepository.existsByCbu("1234567890123456789012")).thenReturn(true);
        assertThrows(CbuAlreadyExistsException.class, () -> service.createAccount(request()));
    }

    @Test
    void findsProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(account()));
        assertEquals("ACCOUNT", service.findById(1L).type());
    }

    @Test
    void throwsWhenProductDoesNotExist() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void returnsEmptyListForCustomerWithoutProducts() {
        when(productRepository.findByCustomerId(22L)).thenReturn(List.of());
        assertEquals(0, service.findByCustomerId(22L).size());
    }

    @Test
    void performsSoftDelete() {
        Account account = account();
        when(productRepository.findById(1L)).thenReturn(Optional.of(account));
        service.softDeleteById(1L);
        assertEquals(ProductStatus.INACTIVE, account.getStatus());
        verify(productRepository).save(account);
    }

    @Test
    void performsPhysicalDelete() {
        Account account = account();
        when(productRepository.findById(1L)).thenReturn(Optional.of(account));
        service.deleteById(1L);
        verify(productRepository).delete(account);
    }

    private CreateAccountRequest request() {
        return new CreateAccountRequest("1234567890123456789012", "ana.cuenta", 1L);
    }

    private Account account() {
        return new Account("1234567890123456789012", "ana.cuenta", 1L);
    }
}
