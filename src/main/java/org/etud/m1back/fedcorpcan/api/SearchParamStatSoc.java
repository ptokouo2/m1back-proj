package org.etud.m1back.fedcorpcan.api;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Parametres d'appel du web service de recherche des societes par leur statut
 */
public class SearchParamStatSoc {

	@Size(max = 20, message = "statut max: 20")
	@NotBlank(message = "chanp requis: statut")
	@JsonProperty("statut")
	private String statut;

	@Size(max = 50, message  = "details max: 50")
	@JsonProperty("details")
	private String details;
	
	@JsonProperty("statistiques")
	private List<String> statistiques = new ArrayList<String>();

	public String getStatut() {
		return statut;
	}

	public String getDetails() {
		return details;
	}

	public List<String> getStatistiques() {
		return statistiques;
	}
}
