package com.dv.biere.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entité JPA correspondant à la table "ticket".
 * <p>
 * Identifiée par une clé composite portée par {@link TicketId}.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "ticket")
public class Ticket {

	/**
	 * Clé primaire composite (ex : ANNEE + NUMERO_TICKET).
	 */
	@EmbeddedId
	private TicketId id;

	/**
	 * Date de vente (DATE_VENTE).
	 */
	@Column(name = "DATE_VENTE", nullable = false)
	private LocalDate dateVente;

	/**
	 * Heure de vente (HEURE_VENTE).
	 */
	@Column(name = "HEURE_VENTE", nullable = false)
	private LocalTime heureVente;

	/**
	 * Constructeur pratique (en plus du constructeur no-args requis par JPA).
	 */
	public Ticket(TicketId id, LocalDate dateVente, LocalTime heureVente) {
		this.id = id;
		this.dateVente = dateVente;
		this.heureVente = heureVente;
	}

	@Override
	public String toString() {
		return "Ticket{" +
				"id=" + id +
				", dateVente=" + dateVente +
				", heureVente=" + heureVente +
				'}';
	}
}