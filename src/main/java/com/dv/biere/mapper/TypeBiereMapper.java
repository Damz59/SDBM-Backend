package com.dv.biere.mapper;

import com.dv.biere.dto.TypeBiereDto;
import com.dv.biere.entity.Typebiere;

/**
 * Mapper Typebiere ↔ TypeBiereDto.
 * <p>
 * Conversion directe car l'entité Typebiere est un référentiel simple (id + nomType).
 */
public class TypeBiereMapper {

	/**
	 * Convertit une entité Typebiere en DTO TypeBiereDto.
	 */
	public static TypeBiereDto toDto(Typebiere typeBiere) {
		TypeBiereDto dto = new TypeBiereDto();
		dto.setId(typeBiere.getId());
		dto.setNomType(typeBiere.getNomType());
		return dto;
	}

	/**
	 * Convertit un DTO TypeBiereDto en entité Typebiere.
	 * <p>
	 * Utile si tu exposes plus tard des endpoints d'écriture.
	 */
	public static Typebiere toEntity(TypeBiereDto typeBiereDto) {
		Typebiere typeBiere = new Typebiere();
		typeBiere.setId(typeBiereDto.getId());
		typeBiere.setNomType(typeBiereDto.getNomType());
		return typeBiere;
	}
}