package com.accenture.franchise.domain.exception;

/**
 * Excepción lanzada cuando no se encuentra un producto.
 */
public class ProductNotFoundException extends RuntimeException {
    
    public ProductNotFoundException(String id) {
        super("Producto no encontrado con id: " + id);
    }
}
