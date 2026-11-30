package com.diplomatura.customer.dto;

import java.util.List;

public record CustomerWithProductsResponse(
        CustomerResponse customer,
        List<ProductResponse> products) {
}
