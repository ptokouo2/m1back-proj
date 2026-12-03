package org.etud.m1back.fedcorpcan.util;

/**
 * Classe des valeurs constantes
 */
public class Consts {
	
	/**
	 * Format des dates
	 */
	public static final String DATE_FORMAT = "yyyy-MM-dd";
	/**
	 * Separateur d'erreurs
	 */
	public static final String ERR_SEP = ";";
	/**
	 * Messages
	 */
	public static String ENTITE_EXISTS = "L'entite existe.",
			ENTITE_NOT_EXISTS = "L'entite n'existe pas.";
	
	/**
	 * Constantes pour la securite
	 */
	public static final class SEC {

		public static final String ROLE_PAR_DEFAUT_API = "ROLE_ACCESS_API",
				TOKEN_PROP = "${api.auth.token}",
				SECURITE_API_EXCLUS_PROP = "${securite.api.urls-exclus}",
				AUTH = "Authorization",
				TOKEN_PREFIX = "Bearer";
				
	}
	
	static { }
}