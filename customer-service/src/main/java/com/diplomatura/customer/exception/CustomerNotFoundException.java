package com.diplomatura.customer.exception;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(Long id) {
        super("No existe un cliente con el id: " + id);
    }
}
