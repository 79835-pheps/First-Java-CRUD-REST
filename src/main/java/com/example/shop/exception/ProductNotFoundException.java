package com.example.shop.exception;

/** Thrown when no product has the requested ID. Handled as 404 Not Found. */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product " + id + " does not exist");
    }
}
