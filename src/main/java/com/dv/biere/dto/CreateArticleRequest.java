package com.dv.biere.dto;

import java.math.BigDecimal;

/**
 * DTO d'entrée pour créer un Article via l'API.
 * On envoie des IDs pour les relations (marque/couleur/type).
 */
public class CreateArticleRequest {
	private String nomArticle;
	private BigDecimal prixAchat;
	private Integer volume;
	private Float titrage;

	// relations (IDs)
	private Integer marqueId;   // obligatoire
	private Integer couleurId;  // optionnel
	private Integer typeId;     // optionnel

	public String getNomArticle() { return nomArticle; }
	public void setNomArticle(String nomArticle) { this.nomArticle = nomArticle; }

	public BigDecimal getPrixAchat() { return prixAchat; }
	public void setPrixAchat(BigDecimal prixAchat) { this.prixAchat = prixAchat; }

	public Integer getVolume() { return volume; }
	public void setVolume(Integer volume) { this.volume = volume; }

	public Float getTitrage() { return titrage; }
	public void setTitrage(Float titrage) { this.titrage = titrage; }

	public Integer getMarqueId() { return marqueId; }
	public void setMarqueId(Integer marqueId) { this.marqueId = marqueId; }

	public Integer getCouleurId() { return couleurId; }
	public void setCouleurId(Integer couleurId) { this.couleurId = couleurId; }

	public Integer getTypeId() { return typeId; }
	public void setTypeId(Integer typeId) { this.typeId = typeId; }
}