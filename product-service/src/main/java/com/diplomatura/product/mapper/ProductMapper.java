package com.diplomatura.product.mapper;

import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.entity.Product;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductMapper {
    private final List<ProductSubtypeMapper<?>> subtypeMappers;

    public ProductMapper(List<ProductSubtypeMapper<?>> subtypeMappers) {
        this.subtypeMappers = subtypeMappers;
    }

    public ProductResponse toResponse(Product product) {
        return subtypeMappers.stream()
                .filter(mapper -> mapper.supports(product))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No mapper registered for product type: " + product.getClass().getName()))
                .map(product);
    }
}
