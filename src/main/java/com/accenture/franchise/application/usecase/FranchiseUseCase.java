package com.accenture.franchise.application.usecase;

import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.FranchiseNotFoundException;
import com.accenture.franchise.domain.exception.ProductNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.port.in.FranchiseUseCasePort;
import com.accenture.franchise.domain.port.out.FranchiseRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Implementación de los casos de uso de Franquicia.
 * Contiene toda la lógica de negocio de la aplicación.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FranchiseUseCase implements FranchiseUseCasePort {
    
    private final FranchiseRepositoryPort franchiseRepository;
    
    // ==================== OPERACIONES DE FRANQUICIA ====================
    
    @Override
    public Mono<Franchise> createFranchise(String name) {
        log.info("Creando nueva franquicia con nombre: {}", name);
        
        Franchise franchise = Franchise.builder()
                .name(name)
                .build();
        
        return franchiseRepository.save(franchise)
                .doOnSuccess(f -> log.info("Franquicia creada exitosamente con id: {}", f.getId()));
    }
    
    @Override
    public Mono<Franchise> getFranchiseById(String id) {
        log.info("Buscando franquicia con id: {}", id);
        
        return franchiseRepository.findById(id)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(id)));
    }
    
    @Override
    public Flux<Franchise> getAllFranchises() {
        log.info("Obteniendo todas las franquicias");
        return franchiseRepository.findAll();
    }
    
    @Override
    public Mono<Franchise> updateFranchiseName(String franchiseId, String newName) {
        log.info("Actualizando nombre de franquicia {} a: {}", franchiseId, newName);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    franchise.updateName(newName);
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Nombre de franquicia actualizado exitosamente"));
    }
    
    // ==================== OPERACIONES DE SUCURSAL ====================
    
    @Override
    public Mono<Franchise> addBranchToFranchise(String franchiseId, String branchName) {
        log.info("Agregando sucursal '{}' a franquicia {}", branchName, franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    Branch newBranch = Branch.builder()
                            .id(UUID.randomUUID().toString())
                            .name(branchName)
                            .build();
                    franchise.addBranch(newBranch);
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Sucursal agregada exitosamente"));
    }
    
    @Override
    public Mono<Franchise> updateBranchName(String franchiseId, String branchId, String newName) {
        log.info("Actualizando nombre de sucursal {} en franquicia {} a: {}", branchId, franchiseId, newName);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = franchise.findBranchById(branchId)
                            .orElseThrow(() -> new BranchNotFoundException(branchId));
                    branch.updateName(newName);
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Nombre de sucursal actualizado exitosamente"));
    }
    
    // ==================== OPERACIONES DE PRODUCTO ====================
    
    @Override
    public Mono<Franchise> addProductToBranch(String franchiseId, String branchId, String productName, Integer stock) {
        log.info("Agregando producto '{}' con stock {} a sucursal {} de franquicia {}", 
                productName, stock, branchId, franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = franchise.findBranchById(branchId)
                            .orElseThrow(() -> new BranchNotFoundException(branchId));
                    
                    Product newProduct = Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name(productName)
                            .stock(stock)
                            .build();
                    branch.addProduct(newProduct);
                    
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Producto agregado exitosamente"));
    }
    
    @Override
    public Mono<Franchise> removeProductFromBranch(String franchiseId, String branchId, String productId) {
        log.info("Eliminando producto {} de sucursal {} en franquicia {}", productId, branchId, franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = franchise.findBranchById(branchId)
                            .orElseThrow(() -> new BranchNotFoundException(branchId));
                    
                    boolean removed = branch.removeProduct(productId);
                    if (!removed) {
                        return Mono.error(new ProductNotFoundException(productId));
                    }
                    
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Producto eliminado exitosamente"));
    }
    
    @Override
    public Mono<Franchise> updateProductStock(String franchiseId, String branchId, String productId, Integer newStock) {
        log.info("Actualizando stock de producto {} a {} en sucursal {} de franquicia {}", 
                productId, newStock, branchId, franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = franchise.findBranchById(branchId)
                            .orElseThrow(() -> new BranchNotFoundException(branchId));
                    
                    Product product = branch.findProductById(productId)
                            .orElseThrow(() -> new ProductNotFoundException(productId));
                    product.updateStock(newStock);
                    
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Stock de producto actualizado exitosamente"));
    }
    
    @Override
    public Mono<Franchise> updateProductName(String franchiseId, String branchId, String productId, String newName) {
        log.info("Actualizando nombre de producto {} a '{}' en sucursal {} de franquicia {}", 
                productId, newName, branchId, franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = franchise.findBranchById(branchId)
                            .orElseThrow(() -> new BranchNotFoundException(branchId));
                    
                    Product product = branch.findProductById(productId)
                            .orElseThrow(() -> new ProductNotFoundException(productId));
                    product.updateName(newName);
                    
                    return franchiseRepository.save(franchise);
                })
                .doOnSuccess(f -> log.info("Nombre de producto actualizado exitosamente"));
    }
    
    // ==================== CONSULTAS ESPECIALES ====================
    
    @Override
    public Flux<BranchTopProduct> getTopStockProductsByBranch(String franchiseId) {
        log.info("Obteniendo productos con mayor stock por sucursal para franquicia {}", franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMapMany(franchise -> Flux.fromIterable(franchise.getBranches()))
                .filter(branch -> branch.getProducts() != null && !branch.getProducts().isEmpty())
                .map(branch -> {
                    Product topProduct = branch.getProductWithMaxStock()
                            .orElse(null);
                    return new BranchTopProduct(branch.getId(), branch.getName(), topProduct);
                })
                .filter(btp -> btp.topProduct() != null);
    }
}
