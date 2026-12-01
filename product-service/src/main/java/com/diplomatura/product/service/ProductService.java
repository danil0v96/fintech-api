package com.diplomatura.product.service;

import com.diplomatura.product.dto.CreateAccountRequest;
import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.entity.Account;
import com.diplomatura.product.entity.Product;
import com.diplomatura.product.enums.ProductStatus;
import com.diplomatura.product.exception.CbuAlreadyExistsException;
import com.diplomatura.product.exception.ProductNotFoundException;
import com.diplomatura.product.mapper.AccountMapper;
import com.diplomatura.product.mapper.ProductMapper;
import com.diplomatura.product.repository.AccountRepository;
import com.diplomatura.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final AccountRepository accountRepository;
    private final ProductMapper mapper;
    private final AccountMapper accountMapper;

    public ProductService(ProductRepository productRepository, AccountRepository accountRepository,
                          ProductMapper mapper, AccountMapper accountMapper) {
        this.productRepository = productRepository;
        this.accountRepository = accountRepository;
        this.mapper = mapper;
        this.accountMapper = accountMapper;
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public ProductResponse findById(Long id) {
        return mapper.toResponse(findEntityById(id));
    }

    public List<ProductResponse> findByCustomerId(Long customerId) {
        return productRepository.findByCustomerId(customerId).stream().map(mapper::toResponse).toList();
    }

    public ProductResponse createAccount(CreateAccountRequest request) {
        if (accountRepository.existsByCbu(request.cbu())) {
            throw new CbuAlreadyExistsException(request.cbu());
        }
        Account account = accountMapper.toEntity(request);
        return mapper.toResponse(accountRepository.save(account));
    }

    public void softDeleteById(Long id) {
        Product product = findEntityById(id);
        product.setStatus(ProductStatus.INACTIVE);
        productRepository.save(product);
    }

    public void deleteById(Long id) {
        Product product = findEntityById(id);
        productRepository.delete(product);
    }

    Product findEntityById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
}
