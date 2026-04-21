package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

/**
 * Entité JPA correspondant à la table "vendre".
 * <p>
 * Une ligne = une vente d'un article dans un ticket (quantité + prix éventuel).
 */
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Getter
@Setter
@Entity
@Table(name = "vendre")
public class Vendre {

	/**
	 * Clé primaire composite de la ligne de vente.
	 * <p>
	 * Attendu : (ANNEE, NUMERO_TICKET, ID_ARTICLE)
	 */
	@EmbeddedId
	private VendreId id;

	/**
	 * Mapping actuel (hérité de ton script/DB) :
	 * - la colonne ANNEE est joinée vers l'entité Article (ce qui est inhabituel).
	 * - @MapsId("annee") indique que la valeur de la colonne ANNEE est aussi stockée dans la clé composite.
	 *
	 * ⚠️ À corriger plus tard : quand la FK SQL sera corrigée, ce champ devrait plutôt être un lien
	 * vers Ticket (FK composite ANNEE + NUMERO_TICKET), pas vers Article.
	 */
	@MapsId("annee")
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JoinColumn(name = "ANNEE", nullable = false)
	private Article annee;

	/**
	 * Quantité vendue.
	 */
	@Column(name = "QUANTITE")
	private Integer quantite;

	/**
	 * Prix de vente stocké (optionnel).
	 * <p>
	 * Si tu préfères, tu peux ne pas le stocker et le calculer à la volée côté service/SQL.
	 */
	@Column(name = "prix_vente", precision = 19, scale = 4)
	private BigDecimal prixVente;
}