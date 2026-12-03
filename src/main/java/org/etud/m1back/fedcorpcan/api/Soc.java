package org.etud.m1back.fedcorpcan.api;

import org.etud.m1back.fedcorpcan.util.Consts;
import org.etud.m1back.fedcorpcan.util.ValidateurDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Api de creation et de modification d'une societe
 */
public class Soc {
	
	@Size(max = 36, message = "_key max: 36")
	@JsonProperty("_key")
	private String uuid;

	@Size(max = 20, message = "numero societe max: 20")
	@NotBlank(message = "champ requis: numero societe")
	@JsonProperty("num_societe")
	private String numSociete;

	@Size(max = 20, message = "numero entreprise max: 20")
	@JsonProperty("num_entreprise")
	private String numEntreprise;

	@Size(max = 255, message = "denomination max: 255")
	@NotBlank(message = "champ requis: denomination")
	@JsonProperty("denomination")
	private String denomination;
	
	@ValidateurDate(format = Consts.DATE_FORMAT, datePassee = true, peutEtreNulle = true, message = "date anniversaire non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_anniversaire")
	private String dateAnniversaire;
	
	@Digits(integer = 4, fraction = 0)
	@Positive(message = "annee dernier depot entre [1000-9999]")
	@JsonProperty("annee_dernier_depot")
	private Integer anneeDernierDepot;
	
	@ValidateurDate(format = Consts.DATE_FORMAT, datePassee = true, peutEtreNulle = true, message = "date derniere assemblee non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_dernier_assemblee")
	private String dateDerniereAssemblee;

	@Size(max = 255, message = "rue max: 255")
	@JsonProperty("rue")
	private String rue;
	
	@Size(max = 255, message = "complement rue max: 255")
	@JsonProperty("complement_rue")
	private String complementRue;
	
	@Size(max = 20, message = "code postal max: 20")
	@JsonProperty("code_postal")
	private String codePostal;
	
	@JsonProperty("statut_societe")
	private @Valid StatSoc statusSociete;
	
	@JsonProperty("regime_legislatif")
	private @Valid RegLeg regimeLegislatif;
	
	@JsonProperty("ville")
	private @Valid Ville ville;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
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

	public String getDateAnniversaire() {
		return dateAnniversaire;
	}

	public void setDateAnniversaire(String dateAnniversaire) {
		this.dateAnniversaire = dateAnniversaire;
	}

	public Integer getAnneeDernierDepot() {
		return anneeDernierDepot;
	}

	public void setAnneeDernierDepot(Integer anneeDernierDepot) {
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

	public String getCodePostal() {
		return codePostal;
	}

	public void setCodePostal(String codePostal) {
		this.codePostal = codePostal;
	}

	public StatSoc getStatusSociete() {
		return statusSociete;
	}

	public void setStatusSociete(StatSoc statusSociete) {
		this.statusSociete = statusSociete;
	}

	public RegLeg getRegimeLegislatif() {
		return regimeLegislatif;
	}

	public void setRegimeLegislatif(RegLeg regimeLegislatif) {
		this.regimeLegislatif = regimeLegislatif;
	}

	public Ville getVille() {
		return ville;
	}

	public void setVille(Ville ville) {
		this.ville = ville;
	}
}
