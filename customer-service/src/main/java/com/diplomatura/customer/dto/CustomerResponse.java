package com.diplomatura.customer.dto;

import com.diplomatura.customer.enums.CustomerType;

public record CustomerResponse(
        Long id,
        CustomerType type,
        String email,
        String name,
        String lastName,
        String document,
        String businessName,
        String cuit) {
}
