package org.etud.m1back.fedcorpcan.api;

import java.util.ArrayList;
import java.util.List;

import org.etud.m1back.fedcorpcan.util.ResultatsStat;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultatSociete {

	@JsonProperty("resultats")
	private List<Soc> resultats = new ArrayList<>();

	@JsonProperty("statistiques")
	private List<ResultatsStat> stats = new ArrayList<>();
	
	public ResultatSociete(List<Soc> resultats, List<ResultatsStat> stats) {
		this.resultats = resultats;
		this.stats = stats;
	}
}
