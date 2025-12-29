package com.accenture.franchise.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad de dominio que representa un Producto.
 * Un producto se compone de un nombre y una cantidad de Stock.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    private String id;
    private String name;
    private Integer stock;
    
    public void updateStock(Integer newStock) {
        this.stock = newStock;
    }
    
    public void updateName(String newName) {
        this.name = newName;
    }
}
