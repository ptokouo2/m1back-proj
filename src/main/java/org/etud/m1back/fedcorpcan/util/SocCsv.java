package org.etud.m1back.fedcorpcan.util;

import com.opencsv.bean.CsvBindByName;

import jakarta.persistence.Column;

/**
 * Une ligne du fichier CSV des societes
 */
public class SocCsv {
	
	@CsvBindByName(column = "numero_societe")
	private String numSociete;

	@CsvBindByName(column = "numero_entreprise")
	private String numEntreprise;

	@CsvBindByName(column = "denomination")
	private String denomination;
	
	@CsvBindByName(column = "regime_legislatif")
	private String regimeLegislatif;

	@CsvBindByName(column = "statut")
	private String statut;

	@CsvBindByName(column = "details_status")
	private String detailsStatut;

	@CsvBindByName(column = "date_anniversaire")
	private String dateAnniversaire;
	
	@CsvBindByName(column = "annee_dernier_depot_annuel")
	private String anneeDernierDepot;
	
	@CsvBindByName(column = "date_derniere_assemblee_annuelle")
	private String dateDerniereAssemblee;
	
	@CsvBindByName(column = "rue")
	private String rue;
	
	@CsvBindByName(column = "rue2")
	private String complementRue;
	
	@CsvBindByName(column = "ville")
	private String ville;

	@CsvBindByName(column = "province")
	private String province;

	@CsvBindByName(column = "pays")
	private String pays;

	@Column(name = "code_postal", length = 20)
	private String codePostal;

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

	public String getRegimeLegislatif() {
		return regimeLegislatif;
	}

	public void setRegimeLegislatif(String regimeLegislatif) {
		this.regimeLegislatif = regimeLegislatif;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public String getDetailsStatut() {
		return detailsStatut;
	}

	public void setDetailsStatut(String detailsStatut) {
		this.detailsStatut = detailsStatut;
	}

	public String getDateAnniversaire() {
		return dateAnniversaire;
	}

	public void setDateAnniversaire(String dateAnniversaire) {
		this.dateAnniversaire = dateAnniversaire;
	}

	public String getAnneeDernierDepot() {
		return anneeDernierDepot;
	}

	public void setAnneeDernierDepot(String anneeDernierDepot) {
		this.anneeDernierDepot = anneeDernierDepot;
	}

	public String getDateDerniereAssemblee() {
		return dateDerniereAssemblee;
	}

	public void setDateDerniereAssemblee(String dateDerniereAssemblee) {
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

	public String getVille() {
		return ville;
	}

	public void setVille(String ville) {
		this.ville = ville;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public String getPays() {
		return pays;
	}

	public void setPays(String pays) {
		this.pays = pays;
	}

	public String getCodePostal() {
		return codePostal;
	}

	public void setCodePostal(String codePostal) {
		this.codePostal = codePostal;
	}
	
}
