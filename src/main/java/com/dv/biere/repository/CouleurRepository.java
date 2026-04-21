package com.dv.biere.repository;

import com.dv.biere.entity.Couleur;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Couleur.
 * <p>
 * Fournit les opérations CRUD (findAll, findById, save, delete...) sans écrire de SQL.
 * Ici, aucune méthode personnalisée n’est nécessaire pour le moment.
 */
public interface CouleurRepository extends JpaRepository<Couleur, Integer> {
	// Pas de méthodes personnalisées pour l’instant.
}