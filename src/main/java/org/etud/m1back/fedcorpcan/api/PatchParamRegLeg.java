package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatchParamRegLeg {
	
	@Size(max = 150, message = "regime max: 150")
	@NotBlank(message = "champ requis: regime")
	@JsonProperty("regime_legislatif")
	private String regime;
	
	public String getRegime() {
		return regime;
	}
}
