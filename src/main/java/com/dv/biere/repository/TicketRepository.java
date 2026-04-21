package com.dv.biere.repository;

import com.dv.biere.entity.Ticket;
import com.dv.biere.entity.TicketId;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour l'entité Ticket.
 * <p>
 * Particularité : l'identifiant est une clé composite (TicketId),
 * généralement composée de champs comme (annee, numeroTicket).
 */
public interface TicketRepository extends JpaRepository<Ticket, TicketId> {
	// Pas de méthodes personnalisées pour l’instant.
}