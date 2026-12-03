package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Parametres d'appel du web service de modification du statut d'une societe
 */
public class PatchParamStatSoc {

	@Size(max = 20, message = "statut max: 20")
	@NotBlank(message = "chanp requis: statut")
	@JsonProperty("statut")
	private String statut;

	@Size(max = 50, message  = "details max: 50")
	@JsonProperty("details")
	private String details;

	public String getStatut() {
		return statut;
	}

	public String getDetails() {
		return details;
	}
}
