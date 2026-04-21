package com.dv.biere.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * DTO (Data Transfer Object) pour exposer un Article via l'API.
 * <p>
 * Objectif : envoyer au front une structure "propre" (sans entité JPA / lazy loading)
 * et adaptée à l'affichage.
 */
@Getter
@Setter
public class ArticleDto {
	/** Identifiant de l'article. */
	private Integer id;

	/** Nom de l'article (bière). */
	private String nomArticle;

	/** Degré d'alcool (peut être null selon la base). */
	private Float titrage;

	/** Volume (ex : 33 cl), peut être null. */
	private Integer volume;

	/** Prix d'achat : BigDecimal recommandé pour les montants. */
	private BigDecimal prixAchat;

	/** Sous-DTO pour la couleur (optionnel). */
	private CouleurDto couleur;

	/** Sous-DTO pour le type de bière (optionnel). */
	private TypeBiereDto typebiere;

	/**
	 * Constructeur complet.
	 */
	public ArticleDto(Integer id, String nomArticle, BigDecimal prixAchat, Integer volume, Float titrage) {
		this.id = id;
		this.nomArticle = nomArticle;
		this.prixAchat = prixAchat;
		this.volume = volume;
		this.titrage = titrage;
	}

	/**
	 * Constructeur sans prix d'achat (si non nécessaire sur certains endpoints).
	 */
	public ArticleDto(Integer id, String nomArticle, Integer volume, Float titrage) {
		this.id = id;
		this.nomArticle = nomArticle;
		this.volume = volume;
		this.titrage = titrage;
	}
}