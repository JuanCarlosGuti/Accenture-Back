package com.accenture.franchise.infrastructure.rest.controller;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.port.in.FranchiseUseCasePort;
import com.accenture.franchise.infrastructure.rest.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para la gestión de Franquicias.
 * Expone todos los endpoints requeridos de forma reactiva.
 */
@Slf4j
@RestController
@RequestMapping("/api/franchises")
@RequiredArgsConstructor
@Tag(name = "Franquicias", description = "API para gestión de franquicias, sucursales y productos")
public class FranchiseController {
    
    private final FranchiseUseCasePort franchiseUseCase;
    
    // ==================== ENDPOINTS DE FRANQUICIA ====================
    
    @PostMapping
    @Operation(summary = "Crear una nueva franquicia")
    public Mono<ResponseEntity<Franchise>> createFranchise(
            @Valid @RequestBody CreateFranchiseRequest request) {
        log.info("POST /api/franchises - Crear franquicia: {}", request.getName());
        
        return franchiseUseCase.createFranchise(request.getName())
                .map(franchise -> ResponseEntity.status(HttpStatus.CREATED).body(franchise));
    }
    
    @GetMapping
    @Operation(summary = "Obtener todas las franquicias")
    public Flux<Franchise> getAllFranchises() {
        log.info("GET /api/franchises - Obtener todas las franquicias");
        return franchiseUseCase.getAllFranchises();
    }
    
    @GetMapping("/{franchiseId}")
    @Operation(summary = "Obtener una franquicia por ID")
    public Mono<ResponseEntity<Franchise>> getFranchiseById(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId) {
        log.info("GET /api/franchises/{} - Obtener franquicia", franchiseId);
        
        return franchiseUseCase.getFranchiseById(franchiseId)
                .map(ResponseEntity::ok);
    }
    
    @PatchMapping("/{franchiseId}/name")
    @Operation(summary = "Actualizar el nombre de una franquicia")
    public Mono<ResponseEntity<Franchise>> updateFranchiseName(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Valid @RequestBody UpdateNameRequest request) {
        log.info("PATCH /api/franchises/{}/name - Actualizar nombre a: {}", franchiseId, request.getName());
        
        return franchiseUseCase.updateFranchiseName(franchiseId, request.getName())
                .map(ResponseEntity::ok);
    }
    
    // ==================== ENDPOINTS DE SUCURSAL ====================
    
    @PostMapping("/{franchiseId}/branches")
    @Operation(summary = "Agregar una nueva sucursal a una franquicia")
    public Mono<ResponseEntity<Franchise>> addBranch(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Valid @RequestBody CreateBranchRequest request) {
        log.info("POST /api/franchises/{}/branches - Agregar sucursal: {}", franchiseId, request.getName());
        
        return franchiseUseCase.addBranchToFranchise(franchiseId, request.getName())
                .map(franchise -> ResponseEntity.status(HttpStatus.CREATED).body(franchise));
    }
    
    @PatchMapping("/{franchiseId}/branches/{branchId}/name")
    @Operation(summary = "Actualizar el nombre de una sucursal")
    public Mono<ResponseEntity<Franchise>> updateBranchName(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Parameter(description = "ID de la sucursal") @PathVariable String branchId,
            @Valid @RequestBody UpdateNameRequest request) {
        log.info("PATCH /api/franchises/{}/branches/{}/name - Actualizar nombre a: {}", 
                franchiseId, branchId, request.getName());
        
        return franchiseUseCase.updateBranchName(franchiseId, branchId, request.getName())
                .map(ResponseEntity::ok);
    }
    
    // ==================== ENDPOINTS DE PRODUCTO ====================
    
    @PostMapping("/{franchiseId}/branches/{branchId}/products")
    @Operation(summary = "Agregar un nuevo producto a una sucursal")
    public Mono<ResponseEntity<Franchise>> addProduct(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Parameter(description = "ID de la sucursal") @PathVariable String branchId,
            @Valid @RequestBody CreateProductRequest request) {
        log.info("POST /api/franchises/{}/branches/{}/products - Agregar producto: {} con stock: {}", 
                franchiseId, branchId, request.getName(), request.getStock());
        
        return franchiseUseCase.addProductToBranch(franchiseId, branchId, request.getName(), request.getStock())
                .map(franchise -> ResponseEntity.status(HttpStatus.CREATED).body(franchise));
    }
    
    @DeleteMapping("/{franchiseId}/branches/{branchId}/products/{productId}")
    @Operation(summary = "Eliminar un producto de una sucursal")
    public Mono<ResponseEntity<Franchise>> removeProduct(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Parameter(description = "ID de la sucursal") @PathVariable String branchId,
            @Parameter(description = "ID del producto") @PathVariable String productId) {
        log.info("DELETE /api/franchises/{}/branches/{}/products/{} - Eliminar producto", 
                franchiseId, branchId, productId);
        
        return franchiseUseCase.removeProductFromBranch(franchiseId, branchId, productId)
                .map(ResponseEntity::ok);
    }
    
    @PatchMapping("/{franchiseId}/branches/{branchId}/products/{productId}/stock")
    @Operation(summary = "Modificar el stock de un producto")
    public Mono<ResponseEntity<Franchise>> updateProductStock(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Parameter(description = "ID de la sucursal") @PathVariable String branchId,
            @Parameter(description = "ID del producto") @PathVariable String productId,
            @Valid @RequestBody UpdateStockRequest request) {
        log.info("PATCH /api/franchises/{}/branches/{}/products/{}/stock - Actualizar stock a: {}", 
                franchiseId, branchId, productId, request.getStock());
        
        return franchiseUseCase.updateProductStock(franchiseId, branchId, productId, request.getStock())
                .map(ResponseEntity::ok);
    }
    
    @PatchMapping("/{franchiseId}/branches/{branchId}/products/{productId}/name")
    @Operation(summary = "Actualizar el nombre de un producto")
    public Mono<ResponseEntity<Franchise>> updateProductName(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId,
            @Parameter(description = "ID de la sucursal") @PathVariable String branchId,
            @Parameter(description = "ID del producto") @PathVariable String productId,
            @Valid @RequestBody UpdateNameRequest request) {
        log.info("PATCH /api/franchises/{}/branches/{}/products/{}/name - Actualizar nombre a: {}", 
                franchiseId, branchId, productId, request.getName());
        
        return franchiseUseCase.updateProductName(franchiseId, branchId, productId, request.getName())
                .map(ResponseEntity::ok);
    }
    
    // ==================== ENDPOINTS DE CONSULTA ESPECIAL ====================
    
    @GetMapping("/{franchiseId}/top-stock-products")
    @Operation(summary = "Obtener el producto con más stock por cada sucursal de una franquicia")
    public Flux<BranchTopProductResponse> getTopStockProductsByBranch(
            @Parameter(description = "ID de la franquicia") @PathVariable String franchiseId) {
        log.info("GET /api/franchises/{}/top-stock-products - Obtener productos con mayor stock por sucursal", 
                franchiseId);
        
        return franchiseUseCase.getTopStockProductsByBranch(franchiseId)
                .map(btp -> BranchTopProductResponse.from(
                        btp.branchId(), 
                        btp.branchName(), 
                        btp.topProduct()));
    }
}
