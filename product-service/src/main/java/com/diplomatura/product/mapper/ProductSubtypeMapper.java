package com.diplomatura.product.mapper;

import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.entity.Product;

public interface ProductSubtypeMapper<T extends Product> {
    Class<T> supportedType();

    ProductResponse toResponse(T product);

    default boolean supports(Product product) {
        return supportedType().isInstance(product);
    }

    default ProductResponse map(Product product) {
        return toResponse(supportedType().cast(product));
    }
}
