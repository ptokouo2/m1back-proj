package org.etud.m1back.fedcorpcan.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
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
}
