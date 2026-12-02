package org.etud.m1back.fedcorpcan.util;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ResultatsStat {

	private String statistique;
	private Map<String, Long> donnees;
}
