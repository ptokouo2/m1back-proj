package org.etud.m1back.fedcorpcan.entities;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity
@Table(name = "tbl_soc")
public class EntSoc {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "num_soc", nullable = false, updatable = false, unique = true, length = 20)
	private String numSociete;

	@Column(name = "num_ent", nullable = false, updatable = false, unique = true, length = 20)
	private String numEntreprise;

	@Column(name = "denom", nullable = false, length = 255)
	private String denomination;
	
	@Column(name = "dat_anniv", columnDefinition = "DATE")
	private LocalDate dateAnniversaire;
	
	@Column(name = "ann_der_dep", columnDefinition = "SMALLINT")
	private Integer anneeDernierDepot;
	
	@Column(name = "dat_der_ass_ann", columnDefinition = "DATE")
	private LocalDate dateDerniereAssemblee;
	
	@Column(name = "addr_rue", length = 255)
	private String rue;
	
	@Column(name = "addr_rue2", length = 255)
	private String complementRue;
	
	@Column(name = "addr_cod_post", length = 20)
	private String codePostal;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_stat_soc", nullable = false)
	private EntStatSoc statutSociete;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_reg_leg", nullable = false)
	private EntRegLeg regimeLegislatif;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_addr_ville")
	private EntVille ville;
	
	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}
}
