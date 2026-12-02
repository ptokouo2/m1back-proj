package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class SearchParamNumero {
	
	@Size(max = 20, message = "numero societe max: 20")
	@JsonProperty("num_societe")
	private String numSociete;

	@Size(max = 20, message = "numero entreprise max: 20")
	@JsonProperty("num_entreprise")
	private String numEntreprise;
}
