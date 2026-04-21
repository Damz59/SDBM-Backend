package com.dv.biere.service;

import com.dv.biere.dto.CreateArticleRequest;
import com.dv.biere.dto.UpdateArticleRequest;
import com.dv.biere.entity.Article;
import com.dv.biere.entity.Couleur;
import com.dv.biere.entity.Marque;
import com.dv.biere.entity.Typebiere;
import com.dv.biere.repository.ArticleRepository;
import com.dv.biere.repository.CouleurRepository;
import com.dv.biere.repository.MarqueRepository;
import com.dv.biere.repository.TypeBiereRepository;
import com.dv.biere.specification.ArticleSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service métier pour les Articles.
 * <p>
 * Centralise :
 * - la récupération (GET all / GET by id)
 * - la recherche multi-critères (GET /search via Specifications)
 * - la création (POST /create via DTO CreateArticleRequest)
 */
@Service
public class ArticleService {

	private final ArticleRepository articleRepository;
	private final MarqueRepository marqueRepository;
	private final CouleurRepository couleurRepository;
	private final TypeBiereRepository typeBiereRepository;

	public ArticleService(
			ArticleRepository articleRepository,
			MarqueRepository marqueRepository,
			CouleurRepository couleurRepository,
			TypeBiereRepository typeBiereRepository
	) {
		this.articleRepository = articleRepository;
		this.marqueRepository = marqueRepository;
		this.couleurRepository = couleurRepository;
		this.typeBiereRepository = typeBiereRepository;
	}

	/**
	 * Renvoie tous les articles.
	 */
	public List<Article> getAllArticles() {
		return articleRepository.findAll();
	}

	/**
	 * Renvoie un article par son id.
	 * @throws RuntimeException si l'article n'existe pas.
	 */
	public Article getArticleParId(Long id) {
		return articleRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Article avec l'ID " + id + " introuvable"));
	}

	/**
	 * Renvoie les volumes distincts présents en base (sans doublons).
	 * <p>
	 * Typiquement utilisé pour alimenter un filtre "Volume" côté front.
	 */
	public List<Integer> getDistinctVolumes() {
		return articleRepository.findDistinctVolumes();
	}

	/**
	 * CREATE (Option A) : création d'un article à partir d'un DTO (IDs des relations).
	 *
	 * Règles :
	 * - marqueId obligatoire
	 * - couleurId optionnel
	 * - typeId optionnel
	 */
	public Article createArticle(CreateArticleRequest req) {

		// ----------------------------
		// 1) Validations minimales
		// ----------------------------
		if (req == null) {
			throw new RuntimeException("Body manquant (CreateArticleRequest null)");
		}
		if (req.getNomArticle() == null || req.getNomArticle().trim().isEmpty()) {
			throw new RuntimeException("nomArticle est obligatoire");
		}
		if (req.getPrixAchat() == null) {
			throw new RuntimeException("prixAchat est obligatoire");
		}
		if (req.getMarqueId() == null) {
			throw new RuntimeException("marqueId est obligatoire");
		}

		// ----------------------------
		// 2) Charger les relations
		// ----------------------------
		Marque marque = marqueRepository.findById(req.getMarqueId())
				.orElseThrow(() -> new RuntimeException("Marque introuvable : " + req.getMarqueId()));

		Couleur couleur = null;
		if (req.getCouleurId() != null) {
			couleur = couleurRepository.findById(req.getCouleurId())
					.orElseThrow(() -> new RuntimeException("Couleur introuvable : " + req.getCouleurId()));
		}

		Typebiere type = null;
		if (req.getTypeId() != null) {
			type = typeBiereRepository.findById(req.getTypeId())
					.orElseThrow(() -> new RuntimeException("Type introuvable : " + req.getTypeId()));
		}

		// ----------------------------
		// 3) Construire l'entité Article
		// ----------------------------
		Article a = new Article();

		// ⚠️ IMPORTANT :
		// Dans ton entité Article, l'id n'est pas @GeneratedValue actuellement.
		// Donc la création ne fonctionnera QUE si la DB génère l'ID (AUTO_INCREMENT/IDENTITY)
		// ou si tu ajoutes @GeneratedValue sur Article.id.
		// => Ici on ne set pas a.setId(...).

		a.setNomArticle(req.getNomArticle().trim());
		a.setPrixAchat(req.getPrixAchat());
		a.setVolume(req.getVolume());
		a.setTitrage(req.getTitrage());

		a.setIdMarque(marque);
		a.setIdCouleur(couleur); // peut rester null
		a.setIdType(type);       // peut rester null

		// ----------------------------
		// 4) Save
		// ----------------------------
		return articleRepository.save(a);
	}

	/**
	 * Supprime un article par son identifiant.
	 *
	 * Rôle : implémenter l’opération DELETE du CRUD côté service (logique métier).
	 * Conception :
	 * - on valide l’ID en entrée,
	 * - on vérifie l’existence pour renvoyer une erreur claire,
	 * - puis on supprime en base via le repository.
	 */
	public void deleteArticle(Long id) {
		if (id == null) {
			throw new RuntimeException("id est obligatoire");
		}
		if (!articleRepository.existsById(id)) {
			throw new RuntimeException("Article introuvable : " + id);
		}
		articleRepository.deleteById(id);
	}

	/**
	 * Met à jour un article.
	 *
	 * Rôle : implémenter l’opération UPDATE du CRUD côté service.
	 * Conception :
	 * - on récupère l’Article existant (sinon erreur),
	 * - on applique les champs du DTO,
	 * - on sauvegarde.
	 */
	public Article updateArticle(Long id, UpdateArticleRequest request) {
		Article existing = articleRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Article introuvable : " + id));

		// Exemple : mettre à jour uniquement si le champ est présent (null = pas de changement)
		if (request.getNomArticle() != null) existing.setNomArticle(request.getNomArticle());
		if (request.getPrixAchat() != null) {
			existing.setPrixAchat(BigDecimal.valueOf(request.getPrixAchat()));
		}
		if (request.getVolume() != null) existing.setVolume(request.getVolume());
		if (request.getTitrage() != null) {
			existing.setTitrage(request.getTitrage().floatValue());
		}

		// TODO : récupérer Marque/Couleur/Type via repository si tu stockes des objets (ManyToOne)
		// existing.setIdMarque(...)
		// existing.setIdCouleur(...)
		// existing.setIdType(...)

		return articleRepository.save(existing);
	}

	/**
	 * Recherche multi-filtres.
	 * <p>
	 * Chaque méthode de ArticleSpecifications renvoie une Specification.
	 * Si le paramètre est null, la Specification retournée doit être "neutre"
	 * (ex : cb.conjunction()), ce qui revient à ignorer le filtre.
	 */
	public List<Article> search(
			Integer couleurId,
			Integer typeId,
			Integer marqueId,
			Integer volume,
			Float titrageMin,
			Float titrageMax,
			Integer fabricantId,
			Integer paysId,
			Integer continentId
	) {
		Specification<Article> spec = Specification
				.where(ArticleSpecifications.hasCouleurId(couleurId))
				.and(ArticleSpecifications.hasTypeId(typeId))
				.and(ArticleSpecifications.hasMarqueId(marqueId))
				.and(ArticleSpecifications.hasVolume(volume))
				.and(ArticleSpecifications.titrageBetween(titrageMin, titrageMax))
				.and(ArticleSpecifications.hasFabricantId(fabricantId))
				.and(ArticleSpecifications.hasPaysId(paysId))
				.and(ArticleSpecifications.hasContinentId(continentId));

		return articleRepository.findAll(spec);
	}
}