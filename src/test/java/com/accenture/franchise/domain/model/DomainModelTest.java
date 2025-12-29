package com.accenture.franchise.domain.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Pruebas unitarias para las entidades del dominio.
 */
class DomainModelTest {
    
    private Product product1;
    private Product product2;
    private Branch branch;
    private Franchise franchise;
    
    @BeforeEach
    void setUp() {
        product1 = Product.builder()
                .id("p1")
                .name("Producto 1")
                .stock(100)
                .build();
        
        product2 = Product.builder()
                .id("p2")
                .name("Producto 2")
                .stock(200)
                .build();
        
        branch = Branch.builder()
                .id("b1")
                .name("Sucursal 1")
                .products(new ArrayList<>(List.of(product1, product2)))
                .build();
        
        franchise = Franchise.builder()
                .id("f1")
                .name("Franquicia 1")
                .branches(new ArrayList<>(List.of(branch)))
                .build();
    }
    
    // ==================== Tests de Product ====================
    
    @Test
    @DisplayName("Product - Debe actualizar el stock")
    void productShouldUpdateStock() {
        product1.updateStock(150);
        assertThat(product1.getStock()).isEqualTo(150);
    }
    
    @Test
    @DisplayName("Product - Debe actualizar el nombre")
    void productShouldUpdateName() {
        product1.updateName("Nuevo Nombre");
        assertThat(product1.getName()).isEqualTo("Nuevo Nombre");
    }
    
    // ==================== Tests de Branch ====================
    
    @Test
    @DisplayName("Branch - Debe agregar un producto")
    void branchShouldAddProduct() {
        Product newProduct = Product.builder()
                .id("p3")
                .name("Producto 3")
                .stock(50)
                .build();
        
        branch.addProduct(newProduct);
        
        assertThat(branch.getProducts()).hasSize(3);
        assertThat(branch.getProducts()).contains(newProduct);
    }
    
    @Test
    @DisplayName("Branch - Debe eliminar un producto")
    void branchShouldRemoveProduct() {
        boolean removed = branch.removeProduct("p1");
        
        assertThat(removed).isTrue();
        assertThat(branch.getProducts()).hasSize(1);
        assertThat(branch.findProductById("p1")).isEmpty();
    }
    
    @Test
    @DisplayName("Branch - Debe retornar false al eliminar producto inexistente")
    void branchShouldReturnFalseWhenRemovingNonExistentProduct() {
        boolean removed = branch.removeProduct("non-existent");
        assertThat(removed).isFalse();
    }
    
    @Test
    @DisplayName("Branch - Debe encontrar producto por ID")
    void branchShouldFindProductById() {
        Optional<Product> found = branch.findProductById("p1");
        
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Producto 1");
    }
    
    @Test
    @DisplayName("Branch - Debe retornar empty cuando producto no existe")
    void branchShouldReturnEmptyWhenProductNotFound() {
        Optional<Product> found = branch.findProductById("non-existent");
        assertThat(found).isEmpty();
    }
    
    @Test
    @DisplayName("Branch - Debe obtener el producto con mayor stock")
    void branchShouldGetProductWithMaxStock() {
        Optional<Product> topProduct = branch.getProductWithMaxStock();
        
        assertThat(topProduct).isPresent();
        assertThat(topProduct.get().getId()).isEqualTo("p2");
        assertThat(topProduct.get().getStock()).isEqualTo(200);
    }
    
    @Test
    @DisplayName("Branch - Debe retornar empty cuando no hay productos")
    void branchShouldReturnEmptyWhenNoProducts() {
        Branch emptyBranch = Branch.builder()
                .id("empty")
                .name("Empty Branch")
                .products(new ArrayList<>())
                .build();
        
        Optional<Product> topProduct = emptyBranch.getProductWithMaxStock();
        assertThat(topProduct).isEmpty();
    }
    
    @Test
    @DisplayName("Branch - Debe actualizar el nombre")
    void branchShouldUpdateName() {
        branch.updateName("Nuevo Nombre Sucursal");
        assertThat(branch.getName()).isEqualTo("Nuevo Nombre Sucursal");
    }
    
    // ==================== Tests de Franchise ====================
    
    @Test
    @DisplayName("Franchise - Debe agregar una sucursal")
    void franchiseShouldAddBranch() {
        Branch newBranch = Branch.builder()
                .id("b2")
                .name("Sucursal 2")
                .products(new ArrayList<>())
                .build();
        
        franchise.addBranch(newBranch);
        
        assertThat(franchise.getBranches()).hasSize(2);
        assertThat(franchise.getBranches()).contains(newBranch);
    }
    
    @Test
    @DisplayName("Franchise - Debe encontrar sucursal por ID")
    void franchiseShouldFindBranchById() {
        Optional<Branch> found = franchise.findBranchById("b1");
        
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Sucursal 1");
    }
    
    @Test
    @DisplayName("Franchise - Debe retornar empty cuando sucursal no existe")
    void franchiseShouldReturnEmptyWhenBranchNotFound() {
        Optional<Branch> found = franchise.findBranchById("non-existent");
        assertThat(found).isEmpty();
    }
    
    @Test
    @DisplayName("Franchise - Debe actualizar el nombre")
    void franchiseShouldUpdateName() {
        franchise.updateName("Nuevo Nombre Franquicia");
        assertThat(franchise.getName()).isEqualTo("Nuevo Nombre Franquicia");
    }
}
