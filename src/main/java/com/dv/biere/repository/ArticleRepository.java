package com.dv.biere.repository;

import com.dv.biere.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long>, JpaSpecificationExecutor<Article> {

	/**
	 * Renvoie la liste des volumes distincts présents en base (sans les NULL),
	 * triés par ordre croissant.
	 * <p>
	 * Exemple d'usage : remplir la liste déroulante "Volume" côté front.
	 */
	@Query("select distinct a.volume from Article a where a.volume is not null order by a.volume")
	List<Integer> findDistinctVolumes();
}