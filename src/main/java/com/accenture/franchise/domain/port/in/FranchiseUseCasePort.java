package com.accenture.franchise.domain.port.in;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de entrada que define los casos de uso para la gestión de Franquicias.
 */
public interface FranchiseUseCasePort {
    
    // Operaciones de Franquicia
    Mono<Franchise> createFranchise(String name);
    Mono<Franchise> getFranchiseById(String id);
    Flux<Franchise> getAllFranchises();
    Mono<Franchise> updateFranchiseName(String franchiseId, String newName);
    
    // Operaciones de Sucursal
    Mono<Franchise> addBranchToFranchise(String franchiseId, String branchName);
    Mono<Franchise> updateBranchName(String franchiseId, String branchId, String newName);
    
    // Operaciones de Producto
    Mono<Franchise> addProductToBranch(String franchiseId, String branchId, String productName, Integer stock);
    Mono<Franchise> removeProductFromBranch(String franchiseId, String branchId, String productId);
    Mono<Franchise> updateProductStock(String franchiseId, String branchId, String productId, Integer newStock);
    Mono<Franchise> updateProductName(String franchiseId, String branchId, String productId, String newName);
    
    // Consulta especial: producto con más stock por sucursal
    Flux<BranchTopProduct> getTopStockProductsByBranch(String franchiseId);
    
    /**
     * Record para representar el producto con más stock de una sucursal.
     */
    record BranchTopProduct(String branchId, String branchName, Product topProduct) {}
}
