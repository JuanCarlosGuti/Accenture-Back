package com.accenture.franchise.application.usecase;

import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.FranchiseNotFoundException;
import com.accenture.franchise.domain.exception.ProductNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.port.in.FranchiseUseCasePort;
import com.accenture.franchise.domain.port.out.FranchiseRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para FranchiseUseCase.
 */
@ExtendWith(MockitoExtension.class)
class FranchiseUseCaseTest {
    
    @Mock
    private FranchiseRepositoryPort franchiseRepository;
    
    @InjectMocks
    private FranchiseUseCase franchiseUseCase;
    
    private Franchise testFranchise;
    private Branch testBranch;
    private Product testProduct;
    
    @BeforeEach
    void setUp() {
        testProduct = Product.builder()
                .id("product-1")
                .name("Producto Test")
                .stock(100)
                .build();
        
        testBranch = Branch.builder()
                .id("branch-1")
                .name("Sucursal Test")
                .products(new ArrayList<>(List.of(testProduct)))
                .build();
        
        testFranchise = Franchise.builder()
                .id("franchise-1")
                .name("Franquicia Test")
                .branches(new ArrayList<>(List.of(testBranch)))
                .build();
    }
    
    @Nested
    @DisplayName("Tests de Operaciones de Franquicia")
    class FranchiseOperationsTest {
        
        @Test
        @DisplayName("Debe crear una franquicia exitosamente")
        void shouldCreateFranchiseSuccessfully() {
            // Given
            String franchiseName = "Nueva Franquicia";
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenReturn(Mono.just(testFranchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.createFranchise(franchiseName))
                    .assertNext(franchise -> {
                        assertThat(franchise).isNotNull();
                        assertThat(franchise.getId()).isEqualTo("franchise-1");
                    })
                    .verifyComplete();
            
            verify(franchiseRepository, times(1)).save(any(Franchise.class));
        }
        
        @Test
        @DisplayName("Debe obtener una franquicia por ID")
        void shouldGetFranchiseById() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.getFranchiseById("franchise-1"))
                    .assertNext(franchise -> {
                        assertThat(franchise.getId()).isEqualTo("franchise-1");
                        assertThat(franchise.getName()).isEqualTo("Franquicia Test");
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe lanzar excepción cuando la franquicia no existe")
        void shouldThrowExceptionWhenFranchiseNotFound() {
            // Given
            when(franchiseRepository.findById("non-existent"))
                    .thenReturn(Mono.empty());
            
            // When & Then
            StepVerifier.create(franchiseUseCase.getFranchiseById("non-existent"))
                    .expectError(FranchiseNotFoundException.class)
                    .verify();
        }
        
        @Test
        @DisplayName("Debe obtener todas las franquicias")
        void shouldGetAllFranchises() {
            // Given
            when(franchiseRepository.findAll())
                    .thenReturn(Flux.just(testFranchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.getAllFranchises())
                    .assertNext(franchise -> assertThat(franchise.getName()).isEqualTo("Franquicia Test"))
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe actualizar el nombre de una franquicia")
        void shouldUpdateFranchiseName() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.updateFranchiseName("franchise-1", "Nuevo Nombre"))
                    .assertNext(franchise -> assertThat(franchise.getName()).isEqualTo("Nuevo Nombre"))
                    .verifyComplete();
        }
    }
    
    @Nested
    @DisplayName("Tests de Operaciones de Sucursal")
    class BranchOperationsTest {
        
        @Test
        @DisplayName("Debe agregar una sucursal a una franquicia")
        void shouldAddBranchToFranchise() {
            // Given
            Franchise franchiseWithoutBranches = Franchise.builder()
                    .id("franchise-1")
                    .name("Franquicia Test")
                    .branches(new ArrayList<>())
                    .build();
            
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(franchiseWithoutBranches));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.addBranchToFranchise("franchise-1", "Nueva Sucursal"))
                    .assertNext(franchise -> {
                        assertThat(franchise.getBranches()).hasSize(1);
                        assertThat(franchise.getBranches().get(0).getName()).isEqualTo("Nueva Sucursal");
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe actualizar el nombre de una sucursal")
        void shouldUpdateBranchName() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.updateBranchName("franchise-1", "branch-1", "Nuevo Nombre Sucursal"))
                    .assertNext(franchise -> {
                        Branch branch = franchise.findBranchById("branch-1").orElseThrow();
                        assertThat(branch.getName()).isEqualTo("Nuevo Nombre Sucursal");
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe lanzar excepción cuando la sucursal no existe")
        void shouldThrowExceptionWhenBranchNotFound() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.updateBranchName("franchise-1", "non-existent", "Nuevo Nombre"))
                    .expectError(BranchNotFoundException.class)
                    .verify();
        }
    }
    
    @Nested
    @DisplayName("Tests de Operaciones de Producto")
    class ProductOperationsTest {
        
        @Test
        @DisplayName("Debe agregar un producto a una sucursal")
        void shouldAddProductToBranch() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.addProductToBranch("franchise-1", "branch-1", "Nuevo Producto", 50))
                    .assertNext(franchise -> {
                        Branch branch = franchise.findBranchById("branch-1").orElseThrow();
                        assertThat(branch.getProducts()).hasSize(2);
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe eliminar un producto de una sucursal")
        void shouldRemoveProductFromBranch() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.removeProductFromBranch("franchise-1", "branch-1", "product-1"))
                    .assertNext(franchise -> {
                        Branch branch = franchise.findBranchById("branch-1").orElseThrow();
                        assertThat(branch.getProducts()).isEmpty();
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe lanzar excepción al eliminar producto inexistente")
        void shouldThrowExceptionWhenProductNotFoundOnDelete() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.removeProductFromBranch("franchise-1", "branch-1", "non-existent"))
                    .expectError(ProductNotFoundException.class)
                    .verify();
        }
        
        @Test
        @DisplayName("Debe actualizar el stock de un producto")
        void shouldUpdateProductStock() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.updateProductStock("franchise-1", "branch-1", "product-1", 200))
                    .assertNext(franchise -> {
                        Branch branch = franchise.findBranchById("branch-1").orElseThrow();
                        Product product = branch.findProductById("product-1").orElseThrow();
                        assertThat(product.getStock()).isEqualTo(200);
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe actualizar el nombre de un producto")
        void shouldUpdateProductName() {
            // Given
            when(franchiseRepository.findById("franchise-1"))
                    .thenReturn(Mono.just(testFranchise));
            when(franchiseRepository.save(any(Franchise.class)))
                    .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.updateProductName("franchise-1", "branch-1", "product-1", "Nuevo Nombre Producto"))
                    .assertNext(franchise -> {
                        Branch branch = franchise.findBranchById("branch-1").orElseThrow();
                        Product product = branch.findProductById("product-1").orElseThrow();
                        assertThat(product.getName()).isEqualTo("Nuevo Nombre Producto");
                    })
                    .verifyComplete();
        }
    }
    
    @Nested
    @DisplayName("Tests de Consulta de Top Stock")
    class TopStockQueryTest {
        
        @Test
        @DisplayName("Debe obtener el producto con más stock por sucursal")
        void shouldGetTopStockProductsByBranch() {
            // Given
            Product product1 = Product.builder().id("p1").name("Producto 1").stock(100).build();
            Product product2 = Product.builder().id("p2").name("Producto 2").stock(200).build();
            Product product3 = Product.builder().id("p3").name("Producto 3").stock(50).build();
            
            Branch branch1 = Branch.builder()
                    .id("b1").name("Sucursal 1")
                    .products(new ArrayList<>(Arrays.asList(product1, product2)))
                    .build();
            Branch branch2 = Branch.builder()
                    .id("b2").name("Sucursal 2")
                    .products(new ArrayList<>(List.of(product3)))
                    .build();
            
            Franchise franchise = Franchise.builder()
                    .id("f1").name("Franquicia")
                    .branches(new ArrayList<>(Arrays.asList(branch1, branch2)))
                    .build();
            
            when(franchiseRepository.findById("f1"))
                    .thenReturn(Mono.just(franchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.getTopStockProductsByBranch("f1"))
                    .assertNext(btp -> {
                        assertThat(btp.branchName()).isEqualTo("Sucursal 1");
                        assertThat(btp.topProduct().getName()).isEqualTo("Producto 2");
                        assertThat(btp.topProduct().getStock()).isEqualTo(200);
                    })
                    .assertNext(btp -> {
                        assertThat(btp.branchName()).isEqualTo("Sucursal 2");
                        assertThat(btp.topProduct().getName()).isEqualTo("Producto 3");
                        assertThat(btp.topProduct().getStock()).isEqualTo(50);
                    })
                    .verifyComplete();
        }
        
        @Test
        @DisplayName("Debe retornar vacío cuando no hay productos")
        void shouldReturnEmptyWhenNoProducts() {
            // Given
            Branch branchWithoutProducts = Branch.builder()
                    .id("b1").name("Sucursal Vacía")
                    .products(new ArrayList<>())
                    .build();
            
            Franchise franchise = Franchise.builder()
                    .id("f1").name("Franquicia")
                    .branches(new ArrayList<>(List.of(branchWithoutProducts)))
                    .build();
            
            when(franchiseRepository.findById("f1"))
                    .thenReturn(Mono.just(franchise));
            
            // When & Then
            StepVerifier.create(franchiseUseCase.getTopStockProductsByBranch("f1"))
                    .verifyComplete();
        }
    }
}
