package com.dv.biere.mapper;

import com.dv.biere.dto.MarqueDto;
import com.dv.biere.entity.Marque;
import com.dv.biere.entity.Pays;
import com.dv.biere.entity.Fabricant;

/**
 * Mapper Marque ↔ MarqueDto.
 * <p>
 * Objectif : éviter d'exposer directement l'entité JPA au front (lazy-loading, proxys Hibernate)
 * et renvoyer un DTO "aplati" qui contient directement les infos utiles.
 */
public class MarqueMapper {

	/**
	 * Convertit une entité JPA Marque en DTO MarqueDto.
	 */
	public static MarqueDto toDto(Marque marque) {
		return new MarqueDto(
				marque.getId(), // id de la marque
				marque.getNomMarque(), // nom de la marque
				marque.getPays() != null ? marque.getPays().getId() : null, // id du pays
				marque.getPays() != null ? marque.getPays().getNomPays() : null, // nom du pays
				marque.getFabricant() != null ? marque.getFabricant().getId() : null, // id du fabricant
				marque.getFabricant() != null ? marque.getFabricant().getNomFabricant() : null // nom du fabricant
		);
	}

	/**
	 * Convertit un DTO MarqueDto en entité JPA Marque.
	 * <p>
	 * Ici, on ne charge pas Pays/Fabricant depuis la base : on crée des objets avec l'ID uniquement.
	 */
	public static Marque toEntity(MarqueDto marqueDto) {
		Marque marque = new Marque();
		marque.setNomMarque(marqueDto.getNomMarque());

		if (marqueDto.getIdPays() != null) {
			Pays pays = new Pays();
			pays.setId(marqueDto.getIdPays());
			marque.setPays(pays);
		}

		if (marqueDto.getIdFabricant() != null) {
			Fabricant fabricant = new Fabricant();
			fabricant.setId(marqueDto.getIdFabricant());
			marque.setFabricant(fabricant);
		}

		return marque;
	}
}