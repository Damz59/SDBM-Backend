package com.dv.biere.service;

import com.dv.biere.dto.ContinentDto;
import com.dv.biere.entity.Continent;
import com.dv.biere.mapper.ContinentMapper;
import com.dv.biere.repository.ContinentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des continents (référentiel).
 */
@Service
public class ContinentService {
	private final ContinentRepository continentRepository;

	public ContinentService(ContinentRepository continentRepository) {
		this.continentRepository = continentRepository;
	}

	/**
	 * Renvoie tous les continents au format DTO.
	 */
	public List<ContinentDto> getAllContinents() {
		// 1) Récupération des entités depuis la base
		List<Continent> continents = continentRepository.findAll();

		// 2) Conversion Entité -> DTO (contrat renvoyé au front)
		return continents.stream()
				.map(ContinentMapper::map)
				.collect(Collectors.toList());
	}
}