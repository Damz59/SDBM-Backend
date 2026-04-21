package com.dv.biere.service;

import com.dv.biere.dto.PaysDto;
import com.dv.biere.mapper.PaysMapper;
import com.dv.biere.repository.PaysRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des pays (référentiel).
 */
@Service
public class PaysService {
	private final PaysRepository paysRepository;

	public PaysService(PaysRepository paysRepository) {
		this.paysRepository = paysRepository;
	}

	/**
	 * Renvoie tous les pays au format DTO.
	 */
	public List<PaysDto> getAllPays() {
		// 1) Récupération des entités depuis la base
		return paysRepository.findAll()
				.stream()
				// 2) Conversion Entité -> DTO (contrat renvoyé au front)
				.map(PaysMapper::toDto)
				.collect(Collectors.toList());
	}
}