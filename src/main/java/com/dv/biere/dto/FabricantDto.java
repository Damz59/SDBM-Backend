package com.dv.biere.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour exposer un fabricant via l'API.
 * <p>
 * Utilisé pour renvoyer au front une structure simple (id + nom),
 * sans exposer l'entité JPA directement.
 */
@Setter
@Getter
public class FabricantDto {
	/** Identifiant du fabricant. */
	private Integer id;

	/** Nom du fabricant (ex : "Brasserie X"). */
	private String nomFabricant;
}