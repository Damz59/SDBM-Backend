package com.dv.biere.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour exposer un type de bière via l'API.
 * <p>
 * Référentiel : structure volontairement simple (id + nom).
 */
@Getter
@Setter
public class TypeBiereDto {
	/** Identifiant du type de bière. */
	private Integer id;

	/** Libellé du type (ex : "IPA", "Trappiste"). */
	private String nomType;

	/** Constructeur pratique pour les mappers. */
	public TypeBiereDto(Integer id, String nomType) {
		this.id = id;
		this.nomType = nomType;
	}

	/** Constructeur vide (utile pour sérialisation/désérialisation). */
	public TypeBiereDto() {
		// Lombok gère les getters/setters.
	}
}