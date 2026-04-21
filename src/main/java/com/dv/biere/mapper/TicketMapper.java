package com.dv.biere.mapper;

import com.dv.biere.dto.TicketDto;
import com.dv.biere.entity.Ticket;
import com.dv.biere.entity.TicketId;
import org.springframework.stereotype.Component;

/**
 * Mapper Ticket ↔ TicketDto.
 * <p>
 * Particularité : Ticket utilise une clé composite (TicketId).
 * On "aplatit" cette clé dans le DTO (annee + numeroTicket) pour simplifier le front.
 */
@Component
public class TicketMapper {

	/**
	 * Convertit une entité Ticket en DTO TicketDto.
	 */
	public TicketDto toDto(Ticket ticket) {
		return new TicketDto(
				// Champs de la PK composite
				ticket.getId().getAnnee(),
				ticket.getId().getNumeroTicket(),

				// Champs métier
				ticket.getDateVente(),
				ticket.getHeureVente()
		);
	}

	/**
	 * Convertit un DTO TicketDto en entité Ticket.
	 * <p>
	 * On recrée la clé composite TicketId à partir des champs du DTO.
	 */
	public Ticket toEntity(TicketDto ticketDto) {
		Ticket ticket = new Ticket();

		// Reconstruction de la PK composite
		ticket.setId(new TicketId(ticketDto.getAnnee(), ticketDto.getNumeroTicket()));

		// Copie des champs métier
		ticket.setDateVente(ticketDto.getDateVente());
		ticket.setHeureVente(ticketDto.getHeureVente());

		return ticket;
	}
}