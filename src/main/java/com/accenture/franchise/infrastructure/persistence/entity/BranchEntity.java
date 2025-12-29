package com.accenture.franchise.infrastructure.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad de persistencia para Sucursal.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchEntity {
    
    private String id;
    private String name;
    
    @Builder.Default
    private List<ProductEntity> products = new ArrayList<>();
}
