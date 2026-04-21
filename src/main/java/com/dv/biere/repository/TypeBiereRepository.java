package com.dv.biere.repository;

import com.dv.biere.entity.Typebiere;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Typebiere.
 * <p>
 * Référentiel : les méthodes CRUD héritées (findAll, findById, save, delete...)
 * sont généralement suffisantes.
 */
public interface TypeBiereRepository extends JpaRepository<Typebiere, Integer> {
	// Pas de méthodes personnalisées pour l’instant.
}