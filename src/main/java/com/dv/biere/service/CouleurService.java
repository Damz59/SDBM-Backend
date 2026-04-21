package com.dv.biere.service;

import com.dv.biere.dto.CouleurDto;
import com.dv.biere.mapper.CouleurMapper;
import com.dv.biere.repository.CouleurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des couleurs (référentiel).
 */
@Service
public class CouleurService {
	private final CouleurRepository couleurRepository;

	public CouleurService(CouleurRepository couleurRepository) {
		this.couleurRepository = couleurRepository;
	}

	/**
	 * Renvoie toutes les couleurs au format DTO.
	 */
	public List<CouleurDto> getAllCouleurs() {
		// 1) Récupération des entités depuis la base
		return couleurRepository.findAll()
				.stream()
				// 2) Conversion Entité -> DTO (contrat renvoyé au front)
				.map(CouleurMapper::toDto)
				.collect(Collectors.toList());
	}
}