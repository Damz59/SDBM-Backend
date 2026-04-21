package com.dv.biere.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour exposer une couleur via l'API.
 * <p>
 * Typiquement utilisé pour alimenter les filtres / listes déroulantes côté front.
 */
@Setter
@Getter
public class CouleurDto {
	/** Identifiant de la couleur. */
	private Integer id;

	/** Libellé de la couleur (ex : "Blonde", "Brune"). */
	private String nomCouleur;

	/** Constructeur pratique pour créer un DTO en une ligne (ex : dans un mapper). */
	public CouleurDto(Integer id, String nomCouleur) {
		this.id = id;
		this.nomCouleur = nomCouleur;
	}

	/** Constructeur vide (pratique pour la sérialisation/désérialisation). */
	public CouleurDto() {
		// Lombok gère les getters/setters.
	}
}