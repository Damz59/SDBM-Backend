package com.dv.biere.service;

import com.dv.biere.dto.TypeBiereDto;
import com.dv.biere.mapper.TypeBiereMapper;
import com.dv.biere.repository.TypeBiereRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des types de bières (référentiel).
 * <p>
 * Rôle :
 * - interroger le repository (accès DB)
 * - convertir les entités Typebiere en DTO TypeBiereDto avant de renvoyer au contrôleur / front
 */
@Service
public class TypeBiereService {

	/**
	 * Repository Spring Data JPA utilisé pour accéder à la table typebiere.
	 * Injecté par constructeur (bonne pratique : dépendances immuables).
	 */
	private final TypeBiereRepository typeBiereRepository;

	/**
	 * Injection par constructeur (recommandé).
	 *
	 * @param typeBiereRepository repository d'accès aux types de bières
	 */
	public TypeBiereService(TypeBiereRepository typeBiereRepository) {
		this.typeBiereRepository = typeBiereRepository;
	}

	/**
	 * Renvoie tous les types de bières au format DTO.
	 *
	 * @return liste des TypeBiereDto
	 */
	public List<TypeBiereDto> getAllTypebieres() {
		// 1) Récupération de toutes les entités depuis la base
		return typeBiereRepository.findAll()
				// 2) Transformation de la liste en stream pour pouvoir mapper
				.stream()
				// 3) Conversion Entité -> DTO via le mapper
				.map(TypeBiereMapper::toDto)
				// 4) Reconstruction de la liste de DTO à partir du stream
				.collect(Collectors.toList());
	}
}