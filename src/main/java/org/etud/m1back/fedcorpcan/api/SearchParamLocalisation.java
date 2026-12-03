package org.etud.m1back.fedcorpcan.api;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Parametres d'appel du web service de recherche des societes par leur localisation
 */
public class SearchParamLocalisation {
	
	@Size(max = 150, message = "ville max: 150")
	@JsonProperty("ville")
	private String ville;

	@Size(max = 50, message = "province max: 50")
	@JsonProperty("province")
	private String province;

	@Size(max = 50, message = "pays max: 50")
	@NotBlank(message = "champs requis: pays")
	@JsonProperty("pays")
	private String pays;
	
	@JsonProperty("statistiques")
	private List<String> statistiques = new ArrayList<String>();

	public String getVille() {
		return ville;
	}

	public String getProvince() {
		return province;
	}

	public String getPays() {
		return pays;
	}

	public List<String> getStatistiques() {
		return statistiques;
	}
}
