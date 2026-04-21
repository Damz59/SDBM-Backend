package com.dv.biere.repository;

import com.dv.biere.entity.Vendre;
import com.dv.biere.entity.VendreId;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Vendre.
 * <p>
 * Particularité : la clé primaire est composite (VendreId).
 * Les opérations CRUD héritées de JpaRepository suffisent en général.
 */
public interface VendreRepository extends JpaRepository<Vendre, VendreId> {
	// Pas de méthodes personnalisées pour l’instant.
}