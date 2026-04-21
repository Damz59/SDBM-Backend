package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Entité JPA correspondant à la table "typebiere".
 * <p>
 * Référentiel des types de bières (Trappiste, Ale, Stout...).
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Entity
@Table(name = "typebiere")
public class Typebiere {

	/**
	 * Clé primaire (ID_TYPE).
	 * <p>
	 * Pas d'auto-incrément ici : la valeur vient généralement des données importées.
	 */
	@Id
	@Column(name = "ID_TYPE", nullable = false)
	private Integer id;

	/**
	 * Libellé du type (NOM_TYPE).
	 */
	@Column(name = "NOM_TYPE", nullable = false, length = 25)
	private String nomType;
}