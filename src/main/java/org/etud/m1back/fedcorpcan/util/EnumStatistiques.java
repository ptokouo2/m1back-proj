package org.etud.m1back.fedcorpcan.util;

/**
 * Types de statistiques des societes
 */
public enum EnumStatistiques { 
	
	REGIME_LEG("Statistiques par Regime legislatif"), 
	STAT("Statistiques par Statut"),
	VILLE("Statistiques par Ville"),
	PROVINCE("Statistiques par Province"),
	PAYS("Statistiques par Pays");
	
	private String titre;
	
	public String getTitre() {
		return titre;
	}
	
	private EnumStatistiques(String titre) {
		this.titre = titre;
	}
}