package com.diplomatura.product.mapper;

import com.diplomatura.product.dto.CreateAccountRequest;
import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper implements ProductSubtypeMapper<Account> {
    public Account toEntity(CreateAccountRequest request) {
        return new Account(request.cbu(), request.alias(), request.customerId());
    }

    @Override
    public Class<Account> supportedType() {
        return Account.class;
    }

    @Override
    public ProductResponse toResponse(Account account) {
        return new ProductResponse(account.getId(), "ACCOUNT", account.getCustomerId(), account.getStatus(),
                account.getCbu(), account.getAlias(), account.getBalance());
    }
}
