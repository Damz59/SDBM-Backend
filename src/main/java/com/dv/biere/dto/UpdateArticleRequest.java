package com.dv.biere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de mise à jour d’un Article (bière).
 *
 * Utilisé par l’endpoint :
 * PUT /api/article/update/{id}
 *
 * Remarques :
 * - Les champs sont optionnels (null = "pas de modification") si tu fais une logique de patch côté service.
 * - Lombok génère getters/setters/constructeurs et évite les warnings IDE "unused field".
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateArticleRequest {

	// Champs Article
	private String nomArticle;
	private Double prixAchat;
	private Integer volume;
	private Double titrage;

	// Références (Option A : IDs)
	private Integer marqueId;
	private Integer couleurId;

	// Si tu ne gères pas le type en update, supprime ce champ.
	// Sinon, garde-le et mets à jour la relation côté service.
	private Integer typeId;
}