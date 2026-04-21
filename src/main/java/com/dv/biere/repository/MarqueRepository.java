package com.dv.biere.repository;

import com.dv.biere.entity.Marque;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Marque.
 * <p>
 * Fournit les opérations CRUD (findAll, findById, save, delete...) sans écrire de SQL.
 * Tu ajouteras des méthodes personnalisées si tu as besoin de recherches spécifiques
 * (ex : findByNomMarqueContainingIgnoreCase, tri, filtres, etc.).
 */
public interface MarqueRepository extends JpaRepository<Marque, Integer> {
	// Pas de méthodes personnalisées pour l’instant.
}