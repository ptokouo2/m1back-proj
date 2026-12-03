package org.etud.m1back.fedcorpcan.util;

/**
 * Types de modification des societes
 */
public enum EnmTypePatchSociete { 
	/**
	 * Tous les champs
	 */
	FULL,
	/**
	 * Le regime legislatif
	 */
	REGIME_LEG,
	/**
	 * le statut
	 */
	STAT,
	/**
	 * La description
	 */
	DESCRIPTION,
	/**
	 * L'adresse
	 */
	ADRESSE
}
