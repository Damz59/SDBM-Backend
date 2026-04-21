package com.dv.biere.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour exposer un continent via l'API.
 * <p>
 * Structure volontairement simple : id + nom.
 */
@Setter
@Getter
public class ContinentDto {
	/** Identifiant du continent. */
	private Integer id;

	/** Nom du continent (ex : "Europe"). */
	private String nomContinent;
}