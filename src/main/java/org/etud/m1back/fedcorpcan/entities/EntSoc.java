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

/**
 * Entite societe
 */
@Entity
@Table(name = "tbl_soc")
public class EntSoc {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "num_soc", nullable = false, updatable = false, unique = true, length = 20)
	private String numSociete;

	@Column(name = "num_ent", length = 20)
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
	
	public EntSoc () {}
	
	
	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getNumSociete() {
		return numSociete;
	}


	public void setNumSociete(String numSociete) {
		this.numSociete = numSociete;
	}


	public String getNumEntreprise() {
		return numEntreprise;
	}


	public void setNumEntreprise(String numEntreprise) {
		this.numEntreprise = numEntreprise;
	}


	public String getDenomination() {
		return denomination;
	}


	public void setDenomination(String denomination) {
		this.denomination = denomination;
	}


	public LocalDate getDateAnniversaire() {
		return dateAnniversaire;
	}


	public void setDateAnniversaire(LocalDate dateAnniversaire) {
		this.dateAnniversaire = dateAnniversaire;
	}


	public Integer getAnneeDernierDepot() {
		return anneeDernierDepot;
	}


	public void setAnneeDernierDepot(Integer anneeDernierDepot) {
		this.anneeDernierDepot = anneeDernierDepot;
	}


	public LocalDate getDateDerniereAssemblee() {
		return dateDerniereAssemblee;
	}


	public void setDateDerniereAssemblee(LocalDate dateDerniereAssemblee) {
		this.dateDerniereAssemblee = dateDerniereAssemblee;
	}


	public String getRue() {
		return rue;
	}


	public void setRue(String rue) {
		this.rue = rue;
	}


	public String getComplementRue() {
		return complementRue;
	}


	public void setComplementRue(String complementRue) {
		this.complementRue = complementRue;
	}


	public String getCodePostal() {
		return codePostal;
	}


	public void setCodePostal(String codePostal) {
		this.codePostal = codePostal;
	}


	public EntStatSoc getStatutSociete() {
		return statutSociete;
	}


	public void setStatutSociete(EntStatSoc statutSociete) {
		this.statutSociete = statutSociete;
	}


	public EntRegLeg getRegimeLegislatif() {
		return regimeLegislatif;
	}


	public void setRegimeLegislatif(EntRegLeg regimeLegislatif) {
		this.regimeLegislatif = regimeLegislatif;
	}


	public EntVille getVille() {
		return ville;
	}


	public void setVille(EntVille ville) {
		this.ville = ville;
	}


	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}
}
