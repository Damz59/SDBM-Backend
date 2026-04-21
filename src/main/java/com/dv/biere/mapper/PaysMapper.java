package com.dv.biere.mapper;

import com.dv.biere.dto.PaysDto;
import com.dv.biere.entity.Pays;

/**
 * Mapper Pays ↔ PaysDto.
 * <p>
 * Objectif : renvoyer au front une structure simple (DTO) et y inclure le continent
 * si le front en a besoin pour filtrer.
 */
public class PaysMapper {

	/**
	 * Convertit une entité Pays en DTO PaysDto.
	 */
	public static PaysDto toDto(Pays pays) {
		PaysDto dto = new PaysDto();
		dto.setId(pays.getId());
		dto.setNom(pays.getNomPays());

		// IMPORTANT : renvoyer le continent (sinon le front ne peut pas filtrer)
		dto.setContinent(pays.getIdContinent());

		return dto;
	}

	/**
	 * Convertit un DTO PaysDto en entité Pays.
	 */
	public static Pays toEntity(PaysDto paysDto) {
		Pays pays = new Pays();
		pays.setId(paysDto.getId());
		pays.setNomPays(paysDto.getNom());

		// (optionnel) si tu gères aussi le continent à l'écriture plus tard,
		// il faudra le setter ici également (via un ContinentRepository ou au moins un Continent avec id)

		return pays;
	}
}