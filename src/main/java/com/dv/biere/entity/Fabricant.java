package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Entité JPA correspondant à la table "fabricant".
 * <p>
 * Référentiel des fabricants (brasseries).
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Entity
@Table(name = "fabricant")
public class Fabricant {

	/**
	 * Clé primaire (ID_FABRICANT).
	 */
	@Id
	@Column(name = "ID_FABRICANT", nullable = false)
	private Integer id;

	/**
	 * Nom du fabricant (NOM_FABRICANT).
	 */
	@Column(name = "NOM_FABRICANT", nullable = false, length = 40)
	private String nomFabricant;

	/**
	 * Alias : certains morceaux de code peuvent appeler getNom() au lieu de getNomFabricant().
	 */
	public String getNom() {
		return nomFabricant;
	}
}