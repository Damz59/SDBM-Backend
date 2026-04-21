package com.dv.biere.dto;

/**
 * DTO (Data Transfer Object) pour exposer une Marque via l'API.
 * <p>
 * Particularité : DTO "aplati" (flattened).
 * On renvoie l'ID + le libellé du pays et du fabricant pour simplifier le front.
 */
public class MarqueDto {
	/** Identifiant de la marque. */
	private Integer id;

	/** Nom de la marque. */
	private String nomMarque;

	/** Identifiant du pays associé (peut être null). */
	private Integer idPays;

	/** Nom du pays associé (peut être null). */
	private String nomPays;

	/** Identifiant du fabricant associé (peut être null). */
	private Integer idFabricant;

	/** Nom du fabricant associé (peut être null). */
	private String nomFabricant;

	/** Constructeur vide (utile pour frameworks / sérialisation). */
	public MarqueDto() {
	}

	/** Constructeur complet pratique pour les mappers. */
	public MarqueDto(Integer id, String nomMarque, Integer idPays, String nomPays, Integer idFabricant, String nomFabricant) {
		this.id = id;
		this.nomMarque = nomMarque;
		this.idPays = idPays;
		this.nomPays = nomPays;
		this.idFabricant = idFabricant;
		this.nomFabricant = nomFabricant;
	}

	// Getters / setters
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomMarque() {
		return nomMarque;
	}

	public void setNomMarque(String nomMarque) {
		this.nomMarque = nomMarque;
	}

	public Integer getIdPays() {
		return idPays;
	}

	public void setIdPays(Integer idPays) {
		this.idPays = idPays;
	}

	public String getNomPays() {
		return nomPays;
	}

	public void setNomPays(String nomPays) {
		this.nomPays = nomPays;
	}

	public Integer getIdFabricant() {
		return idFabricant;
	}

	public void setIdFabricant(Integer idFabricant) {
		this.idFabricant = idFabricant;
	}

	public String getNomFabricant() {
		return nomFabricant;
	}

	public void setNomFabricant(String nomFabricant) {
		this.nomFabricant = nomFabricant;
	}
}