package org.etud.m1back.fedcorpcan.api;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Resultats et statistiques de la recherche des societes
 */
@JsonPropertyOrder({ "statistiques", "resultats"})
public class ResultatSociete {

	@JsonProperty("resultats")
	private List<Soc> resultats = new ArrayList<>();

	@JsonProperty("statistiques")
	private List<ResultatsStat> stats = new ArrayList<>();
	
	public ResultatSociete(List<Soc> resultats, List<ResultatsStat> stats) {
		this.resultats = resultats;
		this.stats = stats;
	}

	public List<Soc> getResultats() {
		return resultats;
	}

	public void setResultats(List<Soc> resultats) {
		this.resultats = resultats;
	}

	public List<ResultatsStat> getStats() {
		return stats;
	}

	public void setStats(List<ResultatsStat> stats) {
		this.stats = stats;
	}
}
