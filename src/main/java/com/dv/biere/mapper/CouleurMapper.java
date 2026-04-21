package com.dv.biere.mapper;

import com.dv.biere.dto.CouleurDto;
import com.dv.biere.entity.Couleur;

/**
 * Mapper Couleur ↔ CouleurDto.
 * <p>
 * Conversion directe car l'entité Couleur est un référentiel simple.
 */
public class CouleurMapper {

	/**
	 * Convertit une entité Couleur en DTO CouleurDto.
	 */
	public static CouleurDto toDto(Couleur couleur) {
		CouleurDto dto = new CouleurDto();
		dto.setId(couleur.getId());
		dto.setNomCouleur(couleur.getNomCouleur());
		return dto;
	}

	/**
	 * Convertit un DTO CouleurDto en entité Couleur.
	 * <p>
	 * Utile si tu exposes plus tard des endpoints d'écriture.
	 */
	public static Couleur toEntity(CouleurDto couleurDto) {
		Couleur couleur = new Couleur();
		couleur.setId(couleurDto.getId());
		couleur.setNomCouleur(couleurDto.getNomCouleur());
		return couleur;
	}
}