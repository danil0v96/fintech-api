package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.entity.Customer;

public interface CustomerSubtypeMapper<T extends Customer> {
    Class<T> supportedType();

    CustomerResponse toResponse(T customer);

    default boolean supports(Customer customer) {
        return supportedType().isInstance(customer);
    }

    default CustomerResponse map(Customer customer) {
        return toResponse(supportedType().cast(customer));
    }
}
