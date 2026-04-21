package com.dv.biere.service;

import com.dv.biere.dto.MarqueDto;
import com.dv.biere.entity.Fabricant;
import com.dv.biere.entity.Marque;
import com.dv.biere.entity.Pays;
import com.dv.biere.repository.FabricantRepository;
import com.dv.biere.repository.MarqueRepository;
import com.dv.biere.repository.PaysRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des marques (référentiel).
 */
@Service
public class MarqueService {
	private final MarqueRepository marqueRepository;
	private final PaysRepository paysRepository;
	private final FabricantRepository fabricantRepository;

	public MarqueService(MarqueRepository marqueRepository, PaysRepository paysRepository, FabricantRepository fabricantRepository) {
		this.marqueRepository = marqueRepository;
		this.paysRepository = paysRepository;
		this.fabricantRepository = fabricantRepository;
	}

	/**
	 * Renvoie toutes les marques au format DTO.
	 */
	public List<MarqueDto> getAllMarques() {
		// 1) Récupération des entités depuis la base
		return marqueRepository.findAll()
				.stream()
				// 2) Conversion Entité -> DTO (contrat renvoyé au front)
				.map(marque -> {
					Integer paysId = (marque.getPays() != null) ? marque.getPays().getId() : null;
					String paysNom = (marque.getPays() != null) ? marque.getPays().getNomPays() : null;
					Integer fabricantId = (marque.getFabricant() != null) ? marque.getFabricant().getId() : null;
					String fabricantNom = (marque.getFabricant() != null) ? marque.getFabricant().getNomFabricant() : null;

					return new MarqueDto(
							marque.getId(),
							marque.getNomMarque(),
							paysId,
							paysNom,
							fabricantId,
							fabricantNom
					);
				})
				.collect(Collectors.toList());
	}

	/**
	 * Crée une nouvelle marque à partir d'un DTO.
	 */
	public MarqueDto createMarque(MarqueDto marqueDto) {
		// 1) Construire l'entité Marque à persister
		Marque marque = new Marque();
		marque.setNomMarque(marqueDto.getNomMarque());

		// 2) Résoudre (si présent) le pays
		if (marqueDto.getIdPays() != null) {
			Pays pays = paysRepository.findById(marqueDto.getIdPays())
					.orElseThrow(() -> new RuntimeException("Pays non trouvé"));
			marque.setPays(pays);
		}

		// 3) Résoudre (si présent) le fabricant
		if (marqueDto.getIdFabricant() != null) {
			Fabricant fabricant = fabricantRepository.findById(marqueDto.getIdFabricant())
					.orElseThrow(() -> new RuntimeException("Fabricant non trouvé"));
			marque.setFabricant(fabricant);
		}

		// 4) Sauvegarder en base
		Marque savedMarque = marqueRepository.save(marque);

		// 5) Retourner le DTO "aplati" de la marque créée
		return new MarqueDto(
				savedMarque.getId(),
				savedMarque.getNomMarque(),
				savedMarque.getPays() != null ? savedMarque.getPays().getId() : null,
				savedMarque.getPays() != null ? savedMarque.getPays().getNomPays() : null,
				savedMarque.getFabricant() != null ? savedMarque.getFabricant().getId() : null,
				savedMarque.getFabricant() != null ? savedMarque.getFabricant().getNomFabricant() : null
		);
	}
}