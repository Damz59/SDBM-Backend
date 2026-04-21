package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Entité JPA correspondant à la table "couleur".
 * <p>
 * Référentiel des couleurs de bières (ex : Blonde, Brune, ...).
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Entity
@Table(name = "couleur")
public class Couleur {

	/**
	 * Clé primaire (ID_COULEUR).
	 * <p>
	 * Pas d'auto-incrément ici : la valeur est fournie par la base.
	 */
	@Id
	@Column(name = "ID_COULEUR", nullable = false)
	private Integer id;

	/**
	 * Nom / libellé de la couleur (NOM_COULEUR).
	 * Exemple : "Blonde".
	 */
	@Column(name = "NOM_COULEUR", nullable = false, length = 25)
	private String nomCouleur;
}