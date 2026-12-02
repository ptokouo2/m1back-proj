package org.etud.m1back.fedcorpcan.api;

import org.etud.m1back.fedcorpcan.util.Consts;
import org.etud.m1back.fedcorpcan.util.ValidatorDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class PatchParamDescription {

	@Size(max = 20, message = "numero entreprise max: 20")
	@JsonProperty("num_entreprise")
	private String numEntreprise;

	@Size(max = 255, message = "denomination max: 255")
	@NotBlank(message = "champ requis: denomination")
	@JsonProperty("denomination")
	private String denomination;
	
	@ValidatorDate(format = Consts.DATE_FORMAT, beforeToday = true, canBeNull = true, message = "date anniversaire non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_anniversaire")
	private String dateAnniversaire;
	
	@Digits(integer = 4, fraction = 0)
	@Positive(message = "annee dernier depot entre [1000-9999]")
	@JsonProperty("annee_dernier_depot")
	private Integer anneeDernierDepot;
	
	@ValidatorDate(format = Consts.DATE_FORMAT, beforeToday = true, canBeNull = true, message = "date derniere assemblee non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_dernier_assemblee")
	private String dateDerniereAssemblee;

	public String getNumEntreprise() {
		return numEntreprise;
	}

	public String getDenomination() {
		return denomination;
	}

	public String getDateAnniversaire() {
		return dateAnniversaire;
	}

	public Integer getAnneeDernierDepot() {
		return anneeDernierDepot;
	}

	public String getDateDerniereAssemblee() {
		return dateDerniereAssemblee;
	}
}
