package com.dv.biere.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter
@Setter
@Entity
@Table(name = "pays")
public class Pays {

	@Id
	@Column(name = "ID_PAYS", nullable = false)
	private Integer id;

	@Column(name = "NOM_PAYS", nullable = false, length = 40)
	private String nomPays;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_CONTINENT", nullable = false) // FK dans PAYS
	private Continent idContinent;
}