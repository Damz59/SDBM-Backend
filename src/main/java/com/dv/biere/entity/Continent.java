package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Entité JPA correspondant à la table "continent".
 * <p>
 * Utilisée comme référentiel : un continent peut contenir plusieurs pays.
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Entity
@Table(name = "continent")
public class Continent {

	/**
	 * Clé primaire (ID_CONTINENT).
	 * <p>
	 * Pas d'auto-incrément ici : la valeur est fournie par la base (import/données existantes).
	 */
	@Id
	@Column(name = "ID_CONTINENT", nullable = false)
	private Integer id;

	/**
	 * Nom du continent (NOM_CONTINENT).
	 * Exemple : "Europe".
	 */
	@Column(name = "NOM_CONTINENT", nullable = false, length = 25)
	private String nomContinent;

	// Note : Lombok @Setter génère déjà setId / setNomContinent.
	// Les setters explicites ne sont pas nécessaires, mais si tu préfères les garder ce n’est pas bloquant.
}