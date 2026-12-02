package org.etud.m1back.fedcorpcan.util;

import java.util.Map;

public class ResultatsStat {

	private String statistique;
	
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
