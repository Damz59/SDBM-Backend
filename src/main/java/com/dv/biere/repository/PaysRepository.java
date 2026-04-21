package com.dv.biere.repository;

import com.dv.biere.entity.Pays;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Pays.
 * <p>
 * Fournit les opérations CRUD (findAll, findById, save, delete...) sans écrire de SQL.
 * Tu ajoutes des méthodes personnalisées seulement si tu as besoin d’une recherche spécifique
 * (ex : par nom, par continent, tri particulier, etc.).
 */
public interface PaysRepository extends JpaRepository<Pays, Integer> {
	// Pas de méthodes personnalisées pour l’instant.
}