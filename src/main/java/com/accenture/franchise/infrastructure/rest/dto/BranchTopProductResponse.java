package com.accenture.franchise.infrastructure.rest.dto;

import com.accenture.franchise.domain.model.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para el producto con mayor stock por sucursal.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchTopProductResponse {
    
    private String branchId;
    private String branchName;
    private String productId;
    private String productName;
    private Integer productStock;
    
    public static BranchTopProductResponse from(String branchId, String branchName, Product product) {
        return BranchTopProductResponse.builder()
                .branchId(branchId)
                .branchName(branchName)
                .productId(product.getId())
                .productName(product.getName())
                .productStock(product.getStock())
                .build();
    }
}
