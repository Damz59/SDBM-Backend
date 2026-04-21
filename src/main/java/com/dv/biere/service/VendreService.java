package com.dv.biere.service;

import com.dv.biere.dto.VendreDto;
import com.dv.biere.entity.Vendre;
import com.dv.biere.mapper.VendreMapper;
import com.dv.biere.repository.VendreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des ventes (lignes de ticket).
 * <p>
 * Rôle : récupérer les lignes de vente en base et les convertir en DTO
 * pour les renvoyer au controller / front.
 */
@Service
public class VendreService {

	/** Repository Spring Data JPA : accès aux entités Vendre en base. */
	private final VendreRepository vendreRepository;

	/**
	 * Injection par constructeur (recommandé).
	 * @param vendreRepository repository utilisé pour lire la table "vendre"
	 */
	public VendreService(VendreRepository vendreRepository) {
		this.vendreRepository = vendreRepository;
	}

	/**
	 * Renvoie toutes les ventes au format DTO.
	 * @return liste des ventes converties en VendreDto
	 */
	public List<VendreDto> getAllVentes() {
		// 1) Récupère toutes les entités "Vendre" depuis la base
		List<Vendre> ventes = vendreRepository.findAll();

		// 2) Mappe chaque entité "Vendre" vers un DTO "VendreDto" via le mapper
		return ventes.stream()
				.map(VendreMapper::toDto)
				.collect(Collectors.toList());
	}
}