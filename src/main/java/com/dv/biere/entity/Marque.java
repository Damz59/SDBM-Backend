package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Entité JPA correspondant à la table "marque".
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Entity
@Table(name = "marque")
public class Marque {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_MARQUE", nullable = false)
	private Integer id;

	@Column(name = "NOM_MARQUE", nullable = false, length = 40)
	private String nomMarque;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_PAYS")
	private Pays idPays;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_FABRICANT")
	private Fabricant idFabricant;

	// Méthodes explicites (redondantes avec Lombok, mais conservées)
	public Pays getPays() {
		return idPays;
	}

	public Fabricant getFabricant() {
		return idFabricant;
	}

	public void setPays(Pays pays) {
		this.idPays = pays;
	}

	public void setFabricant(Fabricant fabricant) {
		this.idFabricant = fabricant;
	}
}