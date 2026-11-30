package com.diplomatura.product.dto;

import com.diplomatura.product.enums.ProductStatus;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String type,
        Long customerId,
        ProductStatus status,
        String cbu,
        String alias,
        BigDecimal balance) {
}
