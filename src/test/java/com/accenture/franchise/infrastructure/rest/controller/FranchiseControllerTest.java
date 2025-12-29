package com.accenture.franchise.infrastructure.rest.controller;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.port.in.FranchiseUseCasePort;
import com.accenture.franchise.infrastructure.rest.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para FranchiseController.
 */
@WebFluxTest(FranchiseController.class)
class FranchiseControllerTest {
    
    @Autowired
    private WebTestClient webTestClient;
    
    @MockBean
    private FranchiseUseCasePort franchiseUseCase;
    
    private Franchise testFranchise;
    
    @BeforeEach
    void setUp() {
        Product product = Product.builder()
                .id("product-1")
                .name("Producto Test")
                .stock(100)
                .build();
        
        Branch branch = Branch.builder()
                .id("branch-1")
                .name("Sucursal Test")
                .products(new ArrayList<>(List.of(product)))
                .build();
        
        testFranchise = Franchise.builder()
                .id("franchise-1")
                .name("Franquicia Test")
                .branches(new ArrayList<>(List.of(branch)))
                .build();
    }
    
    @Test
    @DisplayName("POST /api/franchises - Debe crear una franquicia")
    void shouldCreateFranchise() {
        // Given
        when(franchiseUseCase.createFranchise(anyString()))
                .thenReturn(Mono.just(testFranchise));
        
        CreateFranchiseRequest request = new CreateFranchiseRequest("Nueva Franquicia");
        
        // When & Then
        webTestClient.post()
                .uri("/api/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo("franchise-1")
                .jsonPath("$.name").isEqualTo("Franquicia Test");
    }
    
    @Test
    @DisplayName("POST /api/franchises - Debe fallar con nombre vacío")
    void shouldFailWithEmptyName() {
        // Given
        CreateFranchiseRequest request = new CreateFranchiseRequest("");
        
        // When & Then
        webTestClient.post()
                .uri("/api/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isBadRequest();
    }
    
    @Test
    @DisplayName("GET /api/franchises - Debe obtener todas las franquicias")
    void shouldGetAllFranchises() {
        // Given
        when(franchiseUseCase.getAllFranchises())
                .thenReturn(Flux.just(testFranchise));
        
        // When & Then
        webTestClient.get()
                .uri("/api/franchises")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Franchise.class)
                .hasSize(1);
    }
    
    @Test
    @DisplayName("GET /api/franchises/{id} - Debe obtener una franquicia por ID")
    void shouldGetFranchiseById() {
        // Given
        when(franchiseUseCase.getFranchiseById("franchise-1"))
                .thenReturn(Mono.just(testFranchise));
        
        // When & Then
        webTestClient.get()
                .uri("/api/franchises/franchise-1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo("franchise-1")
                .jsonPath("$.name").isEqualTo("Franquicia Test");
    }
    
    @Test
    @DisplayName("PATCH /api/franchises/{id}/name - Debe actualizar nombre de franquicia")
    void shouldUpdateFranchiseName() {
        // Given
        Franchise updatedFranchise = Franchise.builder()
                .id("franchise-1")
                .name("Nuevo Nombre")
                .branches(new ArrayList<>())
                .build();
        
        when(franchiseUseCase.updateFranchiseName(eq("franchise-1"), anyString()))
                .thenReturn(Mono.just(updatedFranchise));
        
        UpdateNameRequest request = new UpdateNameRequest("Nuevo Nombre");
        
        // When & Then
        webTestClient.patch()
                .uri("/api/franchises/franchise-1/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Nuevo Nombre");
    }
    
    @Test
    @DisplayName("POST /api/franchises/{id}/branches - Debe agregar sucursal")
    void shouldAddBranch() {
        // Given
        when(franchiseUseCase.addBranchToFranchise(eq("franchise-1"), anyString()))
                .thenReturn(Mono.just(testFranchise));
        
        CreateBranchRequest request = new CreateBranchRequest("Nueva Sucursal");
        
        // When & Then
        webTestClient.post()
                .uri("/api/franchises/franchise-1/branches")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.branches").isArray();
    }
    
    @Test
    @DisplayName("POST /api/franchises/{fid}/branches/{bid}/products - Debe agregar producto")
    void shouldAddProduct() {
        // Given
        when(franchiseUseCase.addProductToBranch(eq("franchise-1"), eq("branch-1"), anyString(), anyInt()))
                .thenReturn(Mono.just(testFranchise));
        
        CreateProductRequest request = new CreateProductRequest("Nuevo Producto", 50);
        
        // When & Then
        webTestClient.post()
                .uri("/api/franchises/franchise-1/branches/branch-1/products")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated();
    }
    
    @Test
    @DisplayName("DELETE /api/franchises/{fid}/branches/{bid}/products/{pid} - Debe eliminar producto")
    void shouldRemoveProduct() {
        // Given
        when(franchiseUseCase.removeProductFromBranch("franchise-1", "branch-1", "product-1"))
                .thenReturn(Mono.just(testFranchise));
        
        // When & Then
        webTestClient.delete()
                .uri("/api/franchises/franchise-1/branches/branch-1/products/product-1")
                .exchange()
                .expectStatus().isOk();
    }
    
    @Test
    @DisplayName("PATCH /api/franchises/{fid}/branches/{bid}/products/{pid}/stock - Debe actualizar stock")
    void shouldUpdateProductStock() {
        // Given
        when(franchiseUseCase.updateProductStock(eq("franchise-1"), eq("branch-1"), eq("product-1"), anyInt()))
                .thenReturn(Mono.just(testFranchise));
        
        UpdateStockRequest request = new UpdateStockRequest(200);
        
        // When & Then
        webTestClient.patch()
                .uri("/api/franchises/franchise-1/branches/branch-1/products/product-1/stock")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk();
    }
    
    @Test
    @DisplayName("GET /api/franchises/{id}/top-stock-products - Debe obtener top stock por sucursal")
    void shouldGetTopStockProducts() {
        // Given
        Product topProduct = Product.builder()
                .id("p1")
                .name("Top Product")
                .stock(500)
                .build();
        
        FranchiseUseCasePort.BranchTopProduct btp = 
                new FranchiseUseCasePort.BranchTopProduct("branch-1", "Sucursal 1", topProduct);
        
        when(franchiseUseCase.getTopStockProductsByBranch("franchise-1"))
                .thenReturn(Flux.just(btp));
        
        // When & Then
        webTestClient.get()
                .uri("/api/franchises/franchise-1/top-stock-products")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BranchTopProductResponse.class)
                .hasSize(1);
    }
}
