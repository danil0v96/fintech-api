package com.diplomatura.product.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("No existe un producto con el id: " + id);
    }
}
