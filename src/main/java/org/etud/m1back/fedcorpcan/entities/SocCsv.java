package org.etud.m1back.fedcorpcan.entities;

import com.opencsv.bean.CsvBindByName;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class SocCsv {
	
	@CsvBindByName(column = "numero_societe")
	private String numSociete;

	@CsvBindByName(column = "numero_entreprise")
	private String numEntreprise;

	@CsvBindByName(column = "denomination")
	private String denomination;
	
	@CsvBindByName(column = "regime_legislatif")
	private String regimeLegislatif;

	@CsvBindByName(column = "statut")
	private String statut;

	@CsvBindByName(column = "details_status")
	private String detailsStatut;

	@CsvBindByName(column = "date_anniversaire")
	private String dateAnniversaire;
	
	@CsvBindByName(column = "annee_dernier_depot_annuel")
	private String anneeDernierDepot;
	
	@CsvBindByName(column = "date_derniere_assemblee_annuelle")
	private String dateDerniereAssemblee;
	
	@CsvBindByName(column = "rue")
	private String rue;
	
	@CsvBindByName(column = "rue2")
	private String complementRue;
	
	@CsvBindByName(column = "ville")
	private String ville;

	@CsvBindByName(column = "province")
	private String province;

	@CsvBindByName(column = "pays")
	private String pays;

	@Column(name = "code_postal", length = 20)
	private String codePostal;
}
