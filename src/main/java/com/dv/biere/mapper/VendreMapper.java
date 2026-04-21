package com.dv.biere.mapper;

import com.dv.biere.dto.VendreDto;
import com.dv.biere.entity.Vendre;

/**
 * Mapper Vendre → VendreDto.
 * <p>
 * Ici, on ne fournit que la conversion vers DTO (pas de toEntity),
 * car l'API ne gère pas forcément l'écriture des ventes pour le moment.
 */
public class VendreMapper {

	/**
	 * Convertit une entité Vendre en DTO VendreDto.
	 */
	public static VendreDto toDto(Vendre vendre) {
		return new VendreDto(
				// Champs issus de la clé composite
				vendre.getId().getAnnee(),
				vendre.getId().getIdArticle(),

				// Champs métier
				vendre.getQuantite(),
				vendre.getPrixVente()
		);
	}
}