package com.dv.biere.mapper;

import com.dv.biere.dto.ArticleDto;
import com.dv.biere.dto.CouleurDto;
import com.dv.biere.dto.TypeBiereDto;
import com.dv.biere.entity.Article;
import com.dv.biere.entity.Couleur;
import com.dv.biere.entity.Typebiere;

/**
 * Mapper "manuel" Article ↔ ArticleDto.
 * <p>
 * Objectif : éviter d'exposer directement les entités JPA (lazy loading, proxys Hibernate)
 * et fournir au front une structure simple (DTO).
 */
public class ArticleMapper {

	/**
	 * Convertit une entité Article en DTO ArticleDto.
	 */
	public static ArticleDto toDto(Article article) {
		// Champs simples
		ArticleDto dto = new ArticleDto(
				article.getId(),
				article.getNomArticle(),
				article.getPrixAchat(),
				article.getVolume(),
				article.getTitrage()
		);

		// Mapper Couleur
		// ⚠️ Ici, couleur peut être null si ID_COULEUR est null en base.
		Couleur couleur = article.getIdCouleur();
		dto.setCouleur(new CouleurDto(couleur.getId(), couleur.getNomCouleur()));

		// Mapper Typebiere
		// ⚠️ Ici, typebiere peut être null si ID_TYPE est null en base.
		Typebiere typebiere = article.getIdType();
		dto.setTypebiere(new TypeBiereDto(typebiere.getId(), typebiere.getNomType()));

		return dto;
	}

	/**
	 * Convertit un DTO ArticleDto en entité Article.
	 * <p>
	 * On remplit les relations via des "objets coquilles" (avec seulement l'id),
	 * ce qui est un pattern courant côté back.
	 */
	public static Article toEntity(ArticleDto articleDto) {
		Article article = new Article();
		article.setId(articleDto.getId());
		article.setNomArticle(articleDto.getNomArticle());
		article.setPrixAchat(articleDto.getPrixAchat());
		article.setVolume(articleDto.getVolume());
		article.setTitrage(articleDto.getTitrage());

		Couleur couleur = new Couleur();
		couleur.setId(articleDto.getCouleur().getId());
		article.setIdCouleur(couleur);

		Typebiere typebiere = new Typebiere();
		typebiere.setId(articleDto.getTypebiere().getId());
		article.setIdType(typebiere);

		return article;
	}
}