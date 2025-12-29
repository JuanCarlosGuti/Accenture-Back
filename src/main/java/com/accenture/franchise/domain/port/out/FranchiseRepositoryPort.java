package com.accenture.franchise.domain.port.out;

import com.accenture.franchise.domain.model.Franchise;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida para la persistencia de Franquicias.
 * Define el contrato que debe implementar cualquier adaptador de persistencia.
 */
public interface FranchiseRepositoryPort {
    
    Mono<Franchise> save(Franchise franchise);
    
    Mono<Franchise> findById(String id);
    
    Flux<Franchise> findAll();
    
    Mono<Void> deleteById(String id);
    
    Mono<Boolean> existsById(String id);
}
