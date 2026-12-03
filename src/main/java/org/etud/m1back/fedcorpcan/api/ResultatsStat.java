package org.etud.m1back.fedcorpcan.api;

import java.util.Map;

/**
 * API des donnees statistiques apres la recherche des societes
 */
public class ResultatsStat {

	/**
	 * Type de statistique
	 */
	private String statistique;
	
	/**
	 * Donnees statistiques
	 */
	private Map<String, Long> donnees;

	public ResultatsStat(String statistique, Map<String, Long> donnees) {
		super();
		this.statistique = statistique;
		this.donnees = donnees;
	}

	public String getStatistique() {
		return statistique;
	}

	public void setStatistique(String statistique) {
		this.statistique = statistique;
	}

	public Map<String, Long> getDonnees() {
		return donnees;
	}

	public void setDonnees(Map<String, Long> donnees) {
		this.donnees = donnees;
	}
	
}
