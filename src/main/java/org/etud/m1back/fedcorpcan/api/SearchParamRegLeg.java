package org.etud.m1back.fedcorpcan.api;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Parametres d'appel du web service de recherche des societes par leur regime legislatif
 */
public class SearchParamRegLeg {
	
	@Size(max = 150, message = "regime max: 150")
	@NotBlank(message = "champ requis: regime legislatif")
	@JsonProperty("regime_legislatif")
	private String regimeLegislatif;
	
	@JsonProperty("statistiques")
	private List<String> statistiques = new ArrayList<String>();

	public String getRegimeLegislatif() {
		return regimeLegislatif;
	}

	public List<String> getStatistiques() {
		return statistiques;
	}
}
