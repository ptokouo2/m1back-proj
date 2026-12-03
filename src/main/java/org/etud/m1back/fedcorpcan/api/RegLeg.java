package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Api de creation et de modification d'un regime legislatif
 */
public class RegLeg {
	
	@Size(max = 36, message = "_key max: 36")
	@JsonProperty("_key")
	private String uuid;
	
	@Size(max = 150, message = "regime max: 150")
	@NotBlank(message = "champ requis: regime")
	@JsonProperty("regime")
	private String regime;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getRegime() {
		return regime;
	}

	public void setRegime(String regime) {
		this.regime = regime;
	}
}
