package com.dv.biere.dto;

import java.math.BigDecimal;

/**
 * DTO (Data Transfer Object) pour exposer une ligne de vente via l'API.
 * <p>
 * Représente la vente d'un article : quantité + prix de vente éventuel.
 */
public class VendreDto {
	/** Année du ticket / vente (selon ton modèle actuel). */
	private Integer annee;

	/** Identifiant de l'article vendu. */
	private Integer idArticle;

	/** Quantité vendue. */
	private Integer quantite;

	/** Prix de vente (montant) : BigDecimal recommandé. */
	private BigDecimal prixVente;

	/** Constructeur vide (utile pour frameworks / désérialisation). */
	public VendreDto() {
	}

	/** Constructeur complet pratique pour construire le DTO dans un mapper/service. */
	public VendreDto(Integer annee, Integer idArticle, Integer quantite, BigDecimal prixVente) {
		this.annee = annee;
		this.idArticle = idArticle;
		this.quantite = quantite;
		this.prixVente = prixVente;
	}

	public Integer getAnnee() {
		return annee;
	}

	public void setAnnee(Integer annee) {
		this.annee = annee;
	}

	public Integer getIdArticle() {
		return idArticle;
	}

	public void setIdArticle(Integer idArticle) {
		this.idArticle = idArticle;
	}

	public Integer getQuantite() {
		return quantite;
	}

	public void setQuantite(Integer quantite) {
		this.quantite = quantite;
	}

	public BigDecimal getPrixVente() {
		return prixVente;
	}

	public void setPrixVente(BigDecimal prixVente) {
		this.prixVente = prixVente;
	}
}