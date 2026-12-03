package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Parametres d'appel du web service de modification de l'adresse d'une societe
 */
public class PatchParamAdresse {

	@Size(max = 255, message = "rue max: 255")
	@JsonProperty("rue")
	private String rue;
	
	@Size(max = 255, message = "complement rue max: 255")
	@JsonProperty("complement_rue")
	private String complementRue;
	
	@Size(max = 20, message = "code postal max: 20")
	@JsonProperty("code_postal")
	private String codePostal;

	@Size(max = 150, message = "ville max: 150")
	@NotBlank(message = "champs requis: ville")
	@JsonProperty("ville")
	private String ville;

	@Size(max = 50, message = "province max: 50")
	@JsonProperty("province")
	private String province;

	@Size(max = 50, message = "pays max: 50")
	@NotBlank(message = "champs requis: pays")
	@JsonProperty("pays")
	private String pays;

	public String getRue() {
		return rue;
	}

	public String getComplementRue() {
		return complementRue;
	}

	public String getCodePostal() {
		return codePostal;
	}

	public String getVille() {
		return ville;
	}

	public String getProvince() {
		return province;
	}

	public String getPays() {
		return pays;
	}
}
