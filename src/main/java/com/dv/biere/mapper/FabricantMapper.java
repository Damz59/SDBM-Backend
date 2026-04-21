package com.dv.biere.mapper;

import com.dv.biere.dto.FabricantDto;
import com.dv.biere.entity.Fabricant;

/**
 * Mapper Fabricant ↔ FabricantDto.
 * <p>
 * Particularité : conversion de type d'identifiant (Long ↔ Integer).
 */
public class FabricantMapper {

	/**
	 * Convertit une entité Fabricant en DTO FabricantDto.
	 */
	public static FabricantDto toDto(Fabricant fabricant) {
		if (fabricant == null) {
			return null;
		}

		FabricantDto dto = new FabricantDto();

		// Conversion Long -> Integer (si l'id dépasse Integer.MAX_VALUE, toIntExact(...) lève une exception)
		dto.setId(fabricant.getId() != null ? Math.toIntExact(fabricant.getId()) : null);
		dto.setNomFabricant(fabricant.getNomFabricant());
		return dto;
	}

	/**
	 * Convertit un DTO FabricantDto en entité Fabricant.
	 */
	public static Fabricant toEntity(FabricantDto fabricantDto) {
		if (fabricantDto == null) {
			return null;
		}

		Fabricant fabricant = new Fabricant();

		// Conversion Integer -> Long (ici ton entité semble stocker l'id sur un type différent)
		fabricant.setId(fabricantDto.getId() != null ? (Integer) fabricantDto.getId() : null);
		fabricant.setNomFabricant(fabricantDto.getNomFabricant());
		return fabricant;
	}
}