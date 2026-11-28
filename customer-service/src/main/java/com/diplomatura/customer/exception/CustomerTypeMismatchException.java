package com.diplomatura.customer.exception;

public class CustomerTypeMismatchException extends RuntimeException {
    public CustomerTypeMismatchException(Long id, String expectedType) {
        super("El cliente " + id + " no es de tipo " + expectedType);
    }
}
