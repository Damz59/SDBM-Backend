package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import lombok.Getter;
import lombok.Setter;

/**
 * Clé primaire composite de la table "vendre".
 * <p>
 * Attendu : (ANNEE, NUMERO_TICKET, ID_ARTICLE)
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Embeddable
public class VendreId implements Serializable {
	private static final long serialVersionUID = -8463979180492644971L;

	/**
	 * Année du ticket (ANNEE).
	 */
	@Column(name = "ANNEE", nullable = false)
	private Integer annee;

	/**
	 * Numéro du ticket (NUMERO_TICKET).
	 */
	@Column(name = "NUMERO_TICKET", nullable = false)
	private Integer numeroTicket;

	/**
	 * Identifiant de l'article vendu (ID_ARTICLE).
	 */
	@Column(name = "ID_ARTICLE", nullable = false)
	private Integer idArticle;

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		VendreId vendreId = (VendreId) o;
		return Objects.equals(annee, vendreId.annee)
				&& Objects.equals(numeroTicket, vendreId.numeroTicket)
				&& Objects.equals(idArticle, vendreId.idArticle);
	}

	@Override
	public int hashCode() {
		return Objects.hash(annee, numeroTicket, idArticle);
	}
}