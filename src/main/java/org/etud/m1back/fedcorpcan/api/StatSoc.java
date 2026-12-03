package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Api de creation et de modification d'un statut de societe
 */
public class StatSoc {

	@Size(max = 36, message = "_key max: 36")
	@JsonProperty("_key")
	private String uuid;

	@Size(max = 20, message = "statut max: 20")
	@NotBlank(message = "chanp requis: statut")
	@JsonProperty("statut")
	private String statut;

	@Size(max = 50, message  = "details max: 50")
	@JsonProperty("details")
	private String details;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}
}
