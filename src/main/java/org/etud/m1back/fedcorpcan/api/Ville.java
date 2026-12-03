package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Api de creation et de modification d'une ville
 */
public class Ville {
	
	@Size(max = 36, message = "_key max: 36")
	@JsonProperty("_key")
	private String uuid;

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

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getVille() {
		return ville;
	}

	public void setVille(String ville) {
		this.ville = ville;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public String getPays() {
		return pays;
	}

	public void setPays(String pays) {
		this.pays = pays;
	}
}
