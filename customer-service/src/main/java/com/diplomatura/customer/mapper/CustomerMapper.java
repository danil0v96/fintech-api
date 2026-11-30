package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.entity.Customer;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerMapper {
    private final List<CustomerSubtypeMapper<?>> subtypeMappers;

    public CustomerMapper(List<CustomerSubtypeMapper<?>> subtypeMappers) {
        this.subtypeMappers = subtypeMappers;
    }

    public CustomerResponse toResponse(Customer customer) {
        return subtypeMappers.stream()
                .filter(mapper -> mapper.supports(customer))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No mapper registered for customer type: " + customer.getClass().getName()))
                .map(customer);
    }
}
