package com.accenture.franchise.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Entidad de dominio que representa una Sucursal.
 * Una sucursal está compuesta por un nombre y un listado de productos ofertados.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Branch {
    
    private String id;
    private String name;
    
    @Builder.Default
    private List<Product> products = new ArrayList<>();
    
    public void addProduct(Product product) {
        if (this.products == null) {
            this.products = new ArrayList<>();
        }
        this.products.add(product);
    }
    
    public boolean removeProduct(String productId) {
        if (this.products == null) {
            return false;
        }
        return this.products.removeIf(p -> p.getId().equals(productId));
    }
    
    public Optional<Product> findProductById(String productId) {
        if (this.products == null) {
            return Optional.empty();
        }
        return this.products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst();
    }
    
    public Optional<Product> getProductWithMaxStock() {
        if (this.products == null || this.products.isEmpty()) {
            return Optional.empty();
        }
        return this.products.stream()
                .max((p1, p2) -> Integer.compare(p1.getStock(), p2.getStock()));
    }
    
    public void updateName(String newName) {
        this.name = newName;
    }
}
