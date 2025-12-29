package com.accenture.franchise.domain.exception;

/**
 * Excepción lanzada cuando no se encuentra una franquicia.
 */
public class FranchiseNotFoundException extends RuntimeException {
    
    public FranchiseNotFoundException(String id) {
        super("Franquicia no encontrada con id: " + id);
    }
}
