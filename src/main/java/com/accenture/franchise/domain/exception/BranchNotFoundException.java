package com.accenture.franchise.domain.exception;

/**
 * Excepción lanzada cuando no se encuentra una sucursal.
 */
public class BranchNotFoundException extends RuntimeException {
    
    public BranchNotFoundException(String id) {
        super("Sucursal no encontrada con id: " + id);
    }
}
