package com.accenture.franchise.infrastructure.persistence.repository;

import com.accenture.franchise.infrastructure.persistence.entity.FranchiseEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio reactivo de MongoDB para Franquicias.
 */
@Repository
public interface MongoFranchiseRepository extends ReactiveMongoRepository<FranchiseEntity, String> {
}
