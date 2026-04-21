package com.dv.biere.mapper;

import com.dv.biere.dto.ContinentDto;
import com.dv.biere.entity.Continent;

/**
 * Mapper Continent ↔ ContinentDto.
 * <p>
 * Conversion directe car l'entité est un référentiel simple.
 */
public class ContinentMapper {

	/**
	 * Convertit une entité Continent en DTO ContinentDto.
	 */
	public static ContinentDto map(Continent continent) {
		ContinentDto dto = new ContinentDto();
		dto.setId(continent.getId());
		dto.setNomContinent(continent.getNomContinent());
		return dto;
	}

	/**
	 * Convertit un DTO ContinentDto en entité Continent.
	 * <p>
	 * Utile si tu fais un endpoint de création/mise à jour plus tard.
	 */
	public static Continent toEntity(ContinentDto continentDto) {
		Continent continent = new Continent();
		continent.setId(continentDto.getId());
		continent.setNomContinent(continentDto.getNomContinent());
		return continent;
	}
}