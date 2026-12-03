package org.etud.m1back.fedcorpcan.api;

import java.util.ArrayList;
import java.util.List;

import org.etud.m1back.fedcorpcan.util.Consts;
import org.etud.m1back.fedcorpcan.util.ValidateurDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;

/**
 * Parametres d'appel du web service de recherche des societes par des criteres de societe
 */
public class SearchParamSociete {
	
	@Size(max = 20, message = "numero societe max: 20")
	@JsonProperty("num_societe")
	private String numSociete;

	@Size(max = 20, message = "numero entreprise max: 20")
	@JsonProperty("num_entreprise")
	private String numEntreprise;

	@Size(max = 255, message = "denomination max: 255")
	@JsonProperty("denomination")
	private String denomination;
	
	@ValidateurDate(format = Consts.DATE_FORMAT, datePassee = true, peutEtreNulle = true, message = "date anniversaire non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_anniversaire")
	private String dateAnniversaire;
	
	@Digits(integer = 4, fraction = 0)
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
	private StatSoc statusSociete;
	
	@JsonProperty("regime_legislatif")
	private RegLeg regimeLegislatif;
	
	@JsonProperty("ville")
	private Ville ville;
	
	@JsonProperty("statistiques")
	private List<String> statistiques = new ArrayList<String>();

	public String getNumSociete() {
		return numSociete;
	}

	public String getNumEntreprise() {
		return numEntreprise;
	}

	public String getDenomination() {
		return denomination;
	}

	public String getDateAnniversaire() {
		return dateAnniversaire;
	}

	public Integer getAnneeDernierDepot() {
		return anneeDernierDepot;
	}

	public String getDateDerniereAssemblee() {
		return dateDerniereAssemblee;
	}

	public String getRue() {
		return rue;
	}

	public String getComplementRue() {
		return complementRue;
	}

	public String getCodePostal() {
		return codePostal;
	}

	public StatSoc getStatusSociete() {
		return statusSociete;
	}

	public RegLeg getRegimeLegislatif() {
		return regimeLegislatif;
	}

	public Ville getVille() {
		return ville;
	}

	public List<String> getStatistiques() {
		return statistiques;
	}
}
