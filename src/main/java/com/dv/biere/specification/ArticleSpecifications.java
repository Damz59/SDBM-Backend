package com.dv.biere.specification;

import com.dv.biere.entity.Article;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

/**
 * Regroupe les Specifications JPA pour construire une recherche dynamique sur Article.
 *
 * Principe :
 * - Chaque méthode retourne une Specification<Article> indépendante.
 * - Si le paramètre du filtre est null => on retourne cb.conjunction()
 *   (équivalent à "TRUE") pour ne pas impacter la requête finale.
 * - Les filtres relationnels (fabricant/pays/continent) utilisent LEFT JOIN
 *   pour permettre de conserver les articles même si la relation est null,
 *   tant que le filtre correspondant n'est pas demandé.
 */
public class ArticleSpecifications {

	/**
	 * Filtre sur la couleur (relation Article -> Couleur).
	 *
	 * - Si couleurId == null : aucun filtre, on laisse passer tous les articles.
	 * - Sinon : on ne garde que les articles dont idCouleur.id == couleurId.
	 *
	 * Attention :
	 * - Si un article a idCouleur = null et qu'on filtre sur une couleur,
	 *   il sera exclu (normal : il ne peut pas matcher une couleur précise).
	 */
	public static Specification<Article> hasCouleurId(Integer couleurId) {
		return (root, query, cb) -> {
			if (couleurId == null) return cb.conjunction();
			// Article.idCouleur.id
			return cb.equal(root.get("idCouleur").get("id"), couleurId);
		};
	}

	/**
	 * Filtre sur le type (relation Article -> Typebiere).
	 *
	 * - Si typeId == null : aucun filtre.
	 * - Sinon : on ne garde que les articles dont idType.id == typeId.
	 *
	 * Comme pour la couleur :
	 * - Si idType est null et qu'on filtre, l'article est exclu (normal).
	 */
	public static Specification<Article> hasTypeId(Integer typeId) {
		return (root, query, cb) -> {
			if (typeId == null) return cb.conjunction();
			// Article.idType.id
			return cb.equal(root.get("idType").get("id"), typeId);
		};
	}

	/**
	 * Filtre sur la marque (relation Article -> Marque).
	 *
	 * - Si marqueId == null : aucun filtre.
	 * - Sinon : on ne garde que les articles dont idMarque.id == marqueId.
	 */
	public static Specification<Article> hasMarqueId(Integer marqueId) {
		return (root, query, cb) -> {
			if (marqueId == null) return cb.conjunction();
			// Article.idMarque.id
			return cb.equal(root.get("idMarque").get("id"), marqueId);
		};
	}

	/**
	 * Filtre sur le volume (champ simple Article.volume).
	 *
	 * - Si volume == null : aucun filtre.
	 * - Sinon : on ne garde que les articles dont volume == valeur demandée (ex: 33, 75).
	 *
	 * Remarque :
	 * - Si volume en base est null (article sans volume) et qu'on filtre,
	 *   l'article est exclu (normal).
	 */
	public static Specification<Article> hasVolume(Integer volume) {
		return (root, query, cb) -> {
			if (volume == null) return cb.conjunction();
			return cb.equal(root.get("volume"), volume);
		};
	}

	/**
	 * Filtre sur le titrage (champ simple Article.titrage) avec bornes min/max optionnelles.
	 *
	 * Comportement :
	 * - Si titrageMin == null ET titrageMax == null : aucun filtre.
	 * - Si min et max sont fournis : BETWEEN(min, max).
	 * - Si seulement min : titrage >= min.
	 * - Si seulement max : titrage <= max.
	 *
	 * Sécurité :
	 * - Si min > max, on inverse les 2 valeurs pour éviter une requête incohérente.
	 */
	public static Specification<Article> titrageBetween(Float titrageMin, Float titrageMax) {

		// 1) Normalisation en dehors de la lambda (IMPORTANT : variables finales)
		Float min = titrageMin;
		Float max = titrageMax;

		// Si on a les 2 valeurs et qu'elles sont inversées, on swap
		if (min != null && max != null && min > max) {
			Float tmp = min;
			min = max;
			max = tmp;
		}

		// Copies finales utilisables dans la lambda
		final Float finalMin = min;
		final Float finalMax = max;

		// 2) Lambda JPA Specification
		return (root, query, cb) -> {
			// aucun filtre
			if (finalMin == null && finalMax == null) {
				return cb.conjunction();
			}

			// intervalle complet
			if (finalMin != null && finalMax != null) {
				return cb.between(root.get("titrage"), finalMin, finalMax);
			}

			// min seul
			if (finalMin != null) {
				return cb.greaterThanOrEqualTo(root.get("titrage"), finalMin);
			}

			// max seul
			return cb.lessThanOrEqualTo(root.get("titrage"), finalMax);
		};
	}

	/**
	 * Filtre par fabricant via Article -> Marque -> Fabricant.
	 *
	 * Objectif "garder les articles même si fabricant null" :
	 * - Tant que fabricantId == null : aucun filtre, donc on garde tout (y compris fabricant null).
	 * - Si fabricantId est fourni : on ne garde QUE les articles dont la marque a un fabricant
	 *   et dont l'id == fabricantId.
	 *
	 * LEFT JOIN :
	 * - permet de ne pas éliminer les articles lorsque le filtre n'est pas demandé.
	 * - dès qu'on applique cb.equal(..., fabricantId), les lignes où fabricant est null ne matchent pas,
	 *   donc elles sont exclues (logique quand on demande un fabricant précis).
	 */
	public static Specification<Article> hasFabricantId(Integer fabricantId) {
		return (root, query, cb) -> {
			if (fabricantId == null) return cb.conjunction();
			Join<Object, Object> marqueJoin = root.join("idMarque", JoinType.LEFT);
			Join<Object, Object> fabricantJoin = marqueJoin.join("idFabricant", JoinType.LEFT);
			return cb.equal(fabricantJoin.get("id"), fabricantId);
		};
	}

	/**
	 * Filtre par pays via Article -> Marque -> Pays.
	 *
	 * Objectif "garder les articles même si pays null" :
	 * - Tant que paysId == null : aucun filtre, donc on garde tout (y compris pays null).
	 * - Si paysId est fourni : on ne garde QUE les articles dont la marque a un pays
	 *   et dont l'id == paysId.
	 *
	 * Note : ton commentaire "INNER JOIN" était faux si tu utilises JoinType.LEFT.
	 * Ici on documente le comportement réel en LEFT JOIN.
	 */
	public static Specification<Article> hasPaysId(Integer paysId) {
		return (root, query, cb) -> {
			if (paysId == null) return cb.conjunction();
			Join<Object, Object> marqueJoin = root.join("idMarque", JoinType.LEFT);
			Join<Object, Object> paysJoin = marqueJoin.join("idPays", JoinType.LEFT);
			return cb.equal(paysJoin.get("id"), paysId);
		};
	}

	/**
	 * Filtre par continent via Article -> Marque -> Pays -> Continent.
	 *
	 * Objectif "garder les articles même si pays/continent null" :
	 * - Tant que continentId == null : aucun filtre, donc on garde tout
	 *   (même si pays ou continent sont null).
	 * - Si continentId est fourni : on ne garde QUE les articles dont
	 *   marque.pays.continent.id == continentId.
	 *
	 * LEFT JOIN :
	 * - utile pour conserver les articles quand on ne filtre pas sur ce critère.
	 * - si continentId est demandé, les articles sans pays/continent ne matchent pas (normal).
	 */
	public static Specification<Article> hasContinentId(Integer continentId) {
		return (root, query, cb) -> {
			if (continentId == null) return cb.conjunction();
			Join<Object, Object> marqueJoin = root.join("idMarque", JoinType.LEFT);
			Join<Object, Object> paysJoin = marqueJoin.join("idPays", JoinType.LEFT);
			Join<Object, Object> continentJoin = paysJoin.join("idContinent", JoinType.LEFT);
			return cb.equal(continentJoin.get("id"), continentId);
		};
	}
}