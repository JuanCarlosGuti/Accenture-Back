package com.accenture.franchise.infrastructure.rest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para crear una nueva franquicia.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateFranchiseRequest {
    
    @NotBlank(message = "El nombre de la franquicia es requerido")
    private String name;
}
