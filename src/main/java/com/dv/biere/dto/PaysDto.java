package com.dv.biere.dto;

import com.dv.biere.entity.Continent;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour exposer un pays via l'API.
 * <p>
 * Contient les champs simples (id, nom) et le continent associé.
 * Remarque : le continent est ici l'entité JPA Continent (pas un DTO),
 * ce qui peut être simplifié/DTO-isé plus tard si besoin.
 */
@Getter
@Setter
public class PaysDto {
	/** Identifiant du pays. */
	private Integer id;

	/** Nom du pays. */
	private String nom;

	/** Continent associé (entité JPA). */
	private Continent continent;
}