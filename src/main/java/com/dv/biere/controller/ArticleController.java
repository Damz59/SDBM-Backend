package com.dv.biere.controller;

import com.dv.biere.entity.Article;
import com.dv.biere.service.ArticleService;
import com.dv.biere.dto.CreateArticleRequest;
import com.dv.biere.dto.UpdateArticleRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST pour tout ce qui concerne les Articles (bières).
 *
 * Base URL : /api/article
 */
@CrossOrigin(origins = "http://localhost:59933")
@RestController
@RequestMapping("/api/article")
public class ArticleController {

	// Service métier (contient la logique et appelle le repository)
	private final ArticleService articleService;

	// Injection du service via le constructeur (bonne pratique)
	public ArticleController(ArticleService articleService) {
		this.articleService = articleService;
	}
	@PostMapping("/create")
	public ResponseEntity<Article> createArticle(@RequestBody CreateArticleRequest req) {
		Article saved = articleService.createArticle(req);
		return ResponseEntity.ok(saved);
	}

	/**
	 * Récupère tous les articles.
	 * URL : GET /api/article/all
	 */
	@GetMapping("/all")
	public ResponseEntity<List<Article>> obtenirTousLesArticles() {
		return ResponseEntity.ok(articleService.getAllArticles());
	}

	/**
	 * DELETE : suppression d’un Article (bière).
	 *
	 * Base URL : /api/article
	 * Endpoint : DELETE /delete/{id}
	 *
	 * Retour : 204 No Content si la suppression est OK.
	 */
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
		articleService.deleteArticle(id);
		return ResponseEntity.noContent().build(); // 204
	}

	/**
	 * UPDATE : modification d’un Article (bière).
	 *
	 * Base URL : /api/article
	 * Endpoint : PUT /update/{id}
	 *
	 * Fonctionnement :
	 * - l’ID vient de l’URL,
	 * - les champs modifiables viennent du body.
	 *
	 * Retour : l’Article mis à jour.
	 */
	@PutMapping("/update/{id}")
	public ResponseEntity<Article> updateArticle(
			@PathVariable Long id,
			@RequestBody UpdateArticleRequest request
	) {
		Article updated = articleService.updateArticle(id, request);
		return ResponseEntity.ok(updated);
	}

	/**
	 * Récupère un article par son ID.
	 *
	 * IMPORTANT :
	 * On utilise /id/{id} (au lieu de /{id}) pour éviter les collisions d’URL
	 * avec des routes texte comme /volumes, /search, etc.
	 *
	 * URL : GET /api/article/id/{id}
	 */

	@GetMapping("/id/{id}")
	public ResponseEntity<Article> getArticleById(@PathVariable Long id) {
		return ResponseEntity.ok(articleService.getArticleParId(id));
	}

	/**
	 * Récupère la liste des volumes DISTINCTS présents en base.
	 * Utile pour alimenter la liste déroulante Volume côté Angular (volumes dynamiques).
	 *
	 * URL : GET /api/article/volumes
	 * Retour : ex [33, 75]
	 */
	@GetMapping("/volumes")
	public ResponseEntity<List<Integer>> getVolumes() {
		return ResponseEntity.ok(articleService.getDistinctVolumes());
	}

	/**
	 * Recherche multi-filtres.
	 * Chaque paramètre est optionnel :
	 * - si un paramètre est null => il n'est pas pris en compte
	 * - si tous les paramètres sont null => renvoie tout
	 *
	 * URL : GET /api/article/search?couleurId=...&typeId=...&volume=...&titrageMin=...&titrageMax=...&fabricantId=...&paysId=...&continentId=...
	 */
	@GetMapping("/search")
	public ResponseEntity<List<Article>> search(
			@RequestParam(required = false) Integer couleurId,
			@RequestParam(required = false) Integer typeId,
			@RequestParam(required = false) Integer marqueId,
			@RequestParam(required = false) Integer volume,
			@RequestParam(required = false) Float titrageMin,
			@RequestParam(required = false) Float titrageMax,
			@RequestParam(required = false) Integer fabricantId,
			@RequestParam(required = false) Integer paysId,
			@RequestParam(required = false) Integer continentId
	) {
		List<Article> articles = articleService.search(
				couleurId,
				typeId,
				marqueId,
				volume,
				titrageMin,
				titrageMax,
				fabricantId,
				paysId,
				continentId
		);
		return ResponseEntity.ok(articles);
	}
}