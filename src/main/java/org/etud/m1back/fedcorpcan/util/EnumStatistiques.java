package org.etud.m1back.fedcorpcan.util;

import lombok.Getter;

public enum EnumStatistiques { 
	
	REGIME_LEG("Statistiques par Regime legislatif"), 
	STAT("Statistiques par Statut"),
	VILLE("Statistiques par Ville"),
	PROVINCE("Statistiques par Province"),
	PAYS("Statistiques par Pays");
	
	@Getter
	private String titre;
	
	private EnumStatistiques(String titre) {
		this.titre = titre;
	}
}