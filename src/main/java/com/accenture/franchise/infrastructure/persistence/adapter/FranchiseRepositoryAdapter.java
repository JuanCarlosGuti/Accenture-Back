package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.port.out.FranchiseRepositoryPort;
import com.accenture.franchise.infrastructure.persistence.mapper.FranchiseEntityMapper;
import com.accenture.franchise.infrastructure.persistence.repository.MongoFranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa el puerto de repositorio usando MongoDB reactivo.
 */
@Component
@RequiredArgsConstructor
public class FranchiseRepositoryAdapter implements FranchiseRepositoryPort {
    
    private final MongoFranchiseRepository mongoRepository;
    private final FranchiseEntityMapper mapper;
    
    @Override
    public Mono<Franchise> save(Franchise franchise) {
        return Mono.just(franchise)
                .map(mapper::toEntity)
                .flatMap(mongoRepository::save)
                .map(mapper::toDomain);
    }
    
    @Override
    public Mono<Franchise> findById(String id) {
        return mongoRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public Flux<Franchise> findAll() {
        return mongoRepository.findAll()
                .map(mapper::toDomain);
    }
    
    @Override
    public Mono<Void> deleteById(String id) {
        return mongoRepository.deleteById(id);
    }
    
    @Override
    public Mono<Boolean> existsById(String id) {
        return mongoRepository.existsById(id);
    }
}
