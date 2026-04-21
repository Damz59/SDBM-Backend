package com.dv.biere.dto
;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO (Data Transfer Object) pour exposer un ticket via l'API.
 * <p>
 * La clé primaire composite (TicketId) est "aplatit" en champs simples :
 * annee + numeroTicket, ce qui simplifie le traitement côté front.
 */
@Getter
@Setter
public class TicketDto {
	/** Année du ticket (1er champ de la PK composite). */
	private final Integer annee;

	/** Numéro du ticket (2e champ de la PK composite). */
	private final Integer numeroTicket;

	/** Date de vente. */
	private final LocalDate dateVente;

	/** Heure de vente. */
	private final LocalTime heureVente;

	/**
	 * Constructeur complet.
	 */
	public TicketDto(Integer annee, Integer numeroTicket, LocalDate dateVente, LocalTime heureVente) {
		this.annee = annee;
		this.numeroTicket = numeroTicket;
		this.dateVente = dateVente;
		this.heureVente = heureVente;
	}

	@Override
	public String toString() {
		return "TicketDto{" +
				"annee=" + annee +
				", numeroTicket=" + numeroTicket +
				", dateVente=" + dateVente +
				", heureVente=" + heureVente +
				'}';
	}
}