package com.diplomatura.product.mapper;

import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.entity.Account;
import com.diplomatura.product.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductResponse toResponse(Product product) {
        Account account = (Account) product;
        return new ProductResponse(account.getId(), "ACCOUNT", account.getCustomerId(), account.getStatus(),
                account.getCbu(), account.getAlias(), account.getBalance());
    }
}
