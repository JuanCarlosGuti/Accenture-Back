package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.infrastructure.persistence.entity.BranchEntity;
import com.accenture.franchise.infrastructure.persistence.entity.FranchiseEntity;
import com.accenture.franchise.infrastructure.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre entidades de dominio y entidades de persistencia.
 */
@Component
public class FranchiseEntityMapper {
    
    public FranchiseEntity toEntity(Franchise domain) {
        if (domain == null) {
            return null;
        }
        
        return FranchiseEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .branches(toBranchEntityList(domain.getBranches()))
                .build();
    }
    
    public Franchise toDomain(FranchiseEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Franchise.builder()
                .id(entity.getId())
                .name(entity.getName())
                .branches(toBranchDomainList(entity.getBranches()))
                .build();
    }
    
    private List<BranchEntity> toBranchEntityList(List<Branch> branches) {
        if (branches == null) {
            return new ArrayList<>();
        }
        return branches.stream()
                .map(this::toBranchEntity)
                .collect(Collectors.toList());
    }
    
    private BranchEntity toBranchEntity(Branch domain) {
        return BranchEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .products(toProductEntityList(domain.getProducts()))
                .build();
    }
    
    private List<Branch> toBranchDomainList(List<BranchEntity> entities) {
        if (entities == null) {
            return new ArrayList<>();
        }
        return entities.stream()
                .map(this::toBranchDomain)
                .collect(Collectors.toList());
    }
    
    private Branch toBranchDomain(BranchEntity entity) {
        return Branch.builder()
                .id(entity.getId())
                .name(entity.getName())
                .products(toProductDomainList(entity.getProducts()))
                .build();
    }
    
    private List<ProductEntity> toProductEntityList(List<Product> products) {
        if (products == null) {
            return new ArrayList<>();
        }
        return products.stream()
                .map(this::toProductEntity)
                .collect(Collectors.toList());
    }
    
    private ProductEntity toProductEntity(Product domain) {
        return ProductEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .stock(domain.getStock())
                .build();
    }
    
    private List<Product> toProductDomainList(List<ProductEntity> entities) {
        if (entities == null) {
            return new ArrayList<>();
        }
        return entities.stream()
                .map(this::toProductDomain)
                .collect(Collectors.toList());
    }
    
    private Product toProductDomain(ProductEntity entity) {
        return Product.builder()
                .id(entity.getId())
                .name(entity.getName())
                .stock(entity.getStock())
                .build();
    }
}
