package org.etud.m1back.fedcorpcan.api;

import java.time.LocalDate;

import org.etud.m1back.fedcorpcan.util.ValidatorDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class Soc {
	
	@Size(max = 36, message = "_key max: 36")
	@JsonProperty("_key")
	private String uuid;

	@Size(max = 20, message = "numero societe max: 20")
	@NotBlank(message = "champ requis: numero societe")
	@JsonProperty("num_societe")
	private String numSociete;

	@Size(max = 20, message = "numero entreprise max: 20")
	@NotBlank(message = "champ requis: numero entreprise")
	@JsonProperty("num_entreprise")
	private String numEntreprise;

	@Size(max = 255, message = "denomination max: 255")
	@NotBlank(message = "champ requis: denomination")
	@JsonProperty("denomination")
	private String denomination;
	
	@ValidatorDate(format = "yyyy-MM-dd", beforeToday = true, message = "date anniversaire non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_anniversaire")
	private LocalDate dateAnniversaire;
	
	@NotNull(message = "champ requis: annee dernier depot annuel")
	@Size(min = 4, max = 4, message = "annee dernier depot entre [1000-9999]")
	@Positive(message = "annee dernier depot entre [1000-9999]")
	@JsonProperty("annee_dernier_depot")
	private Integer anneeDernierDepot;
	
	@ValidatorDate(format = "yyyy-MM-dd", beforeToday = true, message = "date derniere assemblee non valid: doit etre aaaa-mm-jj")
	@JsonProperty("date_dernier_assemblee")
	private LocalDate dateDerniereAssemblee;

	@Size(max = 255, message = "rue max: 255")
	@JsonProperty("rue")
	private String rue;
	
	@Size(max = 255, message = "complement rue max: 255")
	@JsonProperty("complement_rue")
	private String complementRue;
	
	@Size(max = 20, message = "code postal max: 20")
	@JsonProperty("code_postal")
	private String codePostal;
	
	@JsonProperty("statut_societe")
	private @Valid StatSoc statusSociete;
	
	@JsonProperty("regime_legislatif")
	private @Valid RegLeg registreLegislatif;
	
	@JsonProperty("ville")
	private @Valid Ville ville;
}
