package com.example.catalog.product.exception;

public class ProductSkuConflictException extends RuntimeException {

    public ProductSkuConflictException(String sku) {
        super("Товар с артикулом " + sku + " уже существует");
    }
}
