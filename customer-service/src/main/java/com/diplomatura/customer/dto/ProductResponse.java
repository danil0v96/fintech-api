package com.diplomatura.customer.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String type,
        Long customerId,
        String status,
        String cbu,
        String alias,
        BigDecimal balance) {
}
