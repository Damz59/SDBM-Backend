package com.dv.biere.repository;

import com.dv.biere.entity.Continent;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Continent.
 * <p>
 * Comme il s'agit d'un référentiel, les méthodes CRUD héritées de JpaRepository
 * sont généralement suffisantes (findAll, findById, save, delete...).
 */
public interface ContinentRepository extends JpaRepository<Continent, Long> {
	// Pas de méthodes personnalisées pour l’instant.
}