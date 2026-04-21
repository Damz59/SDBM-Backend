package com.dv.biere.repository;

import com.dv.biere.entity.Fabricant;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Fabricant.
 * <p>
 * Fournit les opérations CRUD (findAll, findById, save, delete...) sans écrire de SQL.
 * Aucune méthode personnalisée n’est nécessaire pour le moment.
 */
public interface FabricantRepository extends JpaRepository<Fabricant, Integer> {
	// Pas de méthodes personnalisées pour l’instant.
}