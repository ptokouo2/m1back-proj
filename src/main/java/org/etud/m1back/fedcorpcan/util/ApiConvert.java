package org.etud.m1back.fedcorpcan.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;

import org.apache.commons.lang3.StringUtils;
import org.etud.m1back.fedcorpcan.api.PatchParamAdresse;
import org.etud.m1back.fedcorpcan.api.PatchParamDescription;
import org.etud.m1back.fedcorpcan.api.PatchParamRegLeg;
import org.etud.m1back.fedcorpcan.api.PatchParamStatSoc;
import org.etud.m1back.fedcorpcan.api.RegLeg;
import org.etud.m1back.fedcorpcan.api.SearchParamSociete;
import org.etud.m1back.fedcorpcan.api.Soc;
import org.etud.m1back.fedcorpcan.api.StatSoc;
import org.etud.m1back.fedcorpcan.api.Ville;
import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.etud.m1back.fedcorpcan.entities.EntVille;

/**
 * Classe utilitaire des converstions APIs <-> Entites
 */
public class ApiConvert {

	/**
	 * Convertisseur {@link RegLeg} vers {@link EntRegLeg}
	 */
	public static final Function<RegLeg, EntRegLeg> regLegConverter;
	/**
	 * Convertisseur {@link EntRegLeg} vers {@link RegLeg}
	 */
	public static final Function<EntRegLeg, RegLeg> regLegDEConverter;
	/**
	 * Convertisseur {@link StatSoc} vers {@link EntStatSoc}
	 */
	public static final Function<StatSoc, EntStatSoc> statSocConverter;
	/**
	 * Convertisseur {@link EntStatSoc} vers {@link StatSoc}
	 */
	public static final Function<EntStatSoc, StatSoc> statSocDEConverter;
	/**
	 * Convertisseur {@link Ville} vers {@link EntVille}
	 */
	public static final Function<Ville, EntVille> villeConverter;
	/**
	 * Convertisseur {@link EntVille} vers {@link Ville}
	 */
	public static final Function<EntVille, Ville> villeDEConverter;
	/**
	 * Convertisseur {@link Soc} vers {@link EntSoc}
	 */
	public static final Function<Soc, EntSoc> societeConverter;
	/**
	 * Convertisseur {@link EntSoc} vers {@link Soc}
	 */
	public static final Function<EntSoc, Soc> societeDEConverter;
	/**
	 * Convertisseur {@link SearchParamSociete} vers {@link EntSoc}
	 */
	public static final Function<SearchParamSociete, EntSoc> searchParamSocieteConverter;
	/**
	 * Convertisseur {@link SocCsv} vers {@link EntSoc}
	 */
	public static final Function<SocCsv, EntSoc> csvConverter;
	/**
	 * Convertisseur {@link t22617432} vers {@link EntSoc}
	 */
	public static final Function<PatchParamStatSoc, EntSoc> patchParamStatSocConverter;
	/**
	 * Convertisseur {@link PatchParamAdresse} vers {@link EntSoc}
	 */
	public static final Function<PatchParamAdresse, EntSoc> patchParamAdresseConverter;
	/**
	 * Convertisseur {@link PatchParamRegLeg} vers {@link EntSoc}
	 */
	public static final Function<PatchParamRegLeg, EntSoc> patchParamRegLegConverter;
	/**
	 * Convertisseur {@link PatchParamDescription} vers {@link EntSoc}
	 */
	public static final Function<PatchParamDescription, EntSoc> patchParamDescriptionConverter;

	static {
		
		regLegConverter = api -> {
			
			EntRegLeg ent = new EntRegLeg();		
			
			ent.setRegimeLegislatif(api.getRegime());
			
			return ent;
		};
		
		regLegDEConverter = ent -> {
			
			RegLeg api = new RegLeg();
			
			api.setUuid(ent.getId());
			api.setRegime(ent.getRegimeLegislatif());
			
			return api;
		};
		
		statSocConverter = api -> {
			
			EntStatSoc ent = new EntStatSoc();
			
			ent.setStatut(api.getStatut());
			ent.setDetails(api.getDetails());
			
			return ent;
		};
		
		statSocDEConverter = ent -> {
			
			StatSoc api = new StatSoc();
			
			api.setUuid(ent.getId());
			api.setStatut(ent.getStatut());
			api.setDetails(ent.getDetails());
			
			return api;
		};
		
		villeConverter = api -> {
			
			EntVille ent = new EntVille();
			
			ent.setVille(api.getVille());
			ent.setProvince(api.getProvince());
			ent.setPays(api.getPays());
			
			return ent;
		};
		
		villeDEConverter = ent -> {
			
			Ville api = new Ville();
			
			api.setUuid(ent.getId());
			api.setVille(ent.getVille());
			api.setProvince(ent.getProvince());
			api.setPays(ent.getPays());
			
			return api;
		};
				
		societeConverter = api -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setNumSociete(api.getNumSociete());
			ent.setNumEntreprise(api.getNumEntreprise());
			ent.setDenomination(api.getDenomination());
			if (!StringUtils.isAllBlank(api.getDateAnniversaire())) {
				ent.setDateAnniversaire(LocalDate.parse(api.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setAnneeDernierDepot(api.getAnneeDernierDepot());
			if(!StringUtils.isAllBlank(api.getDateDerniereAssemblee())) {
				ent.setDateDerniereAssemblee(LocalDate.parse(api.getDateDerniereAssemblee(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setRue(api.getRue());
			ent.setComplementRue(api.getComplementRue());
			ent.setCodePostal(api.getCodePostal());
			if(api.getStatusSociete() != null) { ent.setStatutSociete(ApiConvert.statSocConverter.apply(api.getStatusSociete())); }
			if(api.getRegimeLegislatif() != null) { ent.setRegimeLegislatif(ApiConvert.regLegConverter.apply(api.getRegimeLegislatif())); }
			if(api.getVille() != null) { ent.setVille(ApiConvert.villeConverter.apply(api.getVille())); }
			
			return ent;
		};
		
		searchParamSocieteConverter = api -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setNumSociete(api.getNumSociete());
			ent.setNumEntreprise(api.getNumEntreprise());
			ent.setDenomination(api.getDenomination());
			if (!StringUtils.isAllBlank(api.getDateAnniversaire())) {
				ent.setDateAnniversaire(LocalDate.parse(api.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setAnneeDernierDepot(api.getAnneeDernierDepot());
			if(!StringUtils.isAllBlank(api.getDateDerniereAssemblee())) {
				ent.setDateDerniereAssemblee(LocalDate.parse(api.getDateDerniereAssemblee(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setRue(api.getRue());
			ent.setComplementRue(api.getComplementRue());
			ent.setCodePostal(api.getCodePostal());
			if(api.getStatusSociete() != null) { ent.setStatutSociete(ApiConvert.statSocConverter.apply(api.getStatusSociete())); }
			if(api.getRegimeLegislatif() != null) { ent.setRegimeLegislatif(ApiConvert.regLegConverter.apply(api.getRegimeLegislatif())); }
			if(api.getVille() != null) { ent.setVille(ApiConvert.villeConverter.apply(api.getVille())); }
			
			return ent;
		};

		societeDEConverter = ent -> {
			
			Soc api = new Soc();		
			
			api.setUuid(ent.getId());
			api.setNumSociete(ent.getNumSociete());
			api.setNumEntreprise(ent.getNumEntreprise());
			api.setDenomination(ent.getDenomination());
			api.setDateAnniversaire(ent.getDateAnniversaire() == null ? null : ent.getDateAnniversaire().toString());
			api.setAnneeDernierDepot(ent.getAnneeDernierDepot());
			api.setDateDerniereAssemblee(ent.getDateDerniereAssemblee() == null ? null : ent.getDateDerniereAssemblee().toString());
			api.setRue(ent.getRue());
			api.setComplementRue(ent.getComplementRue());
			api.setCodePostal(ent.getCodePostal());
			api.setStatusSociete(ApiConvert.statSocDEConverter.apply(ent.getStatutSociete()));
			api.setRegimeLegislatif(ApiConvert.regLegDEConverter.apply(ent.getRegimeLegislatif()));
			api.setVille(ApiConvert.villeDEConverter.apply(ent.getVille()));
			
			return api;
		};
		
		csvConverter = row -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setNumSociete(row.getNumSociete());
			ent.setNumEntreprise(row.getNumEntreprise());
			ent.setDenomination(row.getDenomination());
			ent.setDateAnniversaire(StringUtils.isAllBlank(row.getDateAnniversaire()) ? null : LocalDate.parse(row.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			ent.setAnneeDernierDepot(StringUtils.isAllBlank(row.getAnneeDernierDepot()) ? null : Integer.valueOf(row.getAnneeDernierDepot()));
			ent.setDateDerniereAssemblee(StringUtils.isAllBlank(row.getDateDerniereAssemblee()) ? null : LocalDate.parse(row.getDateDerniereAssemblee(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			ent.setRue(row.getRue());
			ent.setComplementRue(row.getComplementRue());
			ent.setCodePostal(row.getCodePostal());
			ent.setStatutSociete(new EntStatSoc(row.getStatut(), row.getDetailsStatut()));
			ent.setRegimeLegislatif(new EntRegLeg(row.getRegimeLegislatif()));
			ent.setVille(new EntVille(row.getVille(), row.getProvince(), row.getPays()));
			
			return ent;
		};
		
		patchParamAdresseConverter = api -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setRue(api.getRue());
			ent.setComplementRue(api.getComplementRue());
			ent.setVille(new EntVille(api.getVille(), api.getProvince(), api.getPays()));
			
			return ent;
		};
		
		patchParamRegLegConverter = api -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setRegimeLegislatif(new EntRegLeg(api.getRegime()));
			
			return ent;
		};

		patchParamStatSocConverter = api -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setStatutSociete(new EntStatSoc(api.getStatut(), api.getDetails()));
			
			return ent;
		};
		
		patchParamDescriptionConverter = api -> {
			
			EntSoc ent = new EntSoc();
			
			ent.setNumEntreprise(api.getNumEntreprise());
			ent.setDenomination(api.getDenomination());
			if (!StringUtils.isAllBlank(api.getDateAnniversaire())) {
				ent.setDateAnniversaire(LocalDate.parse(api.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setAnneeDernierDepot(api.getAnneeDernierDepot());
			if(!StringUtils.isAllBlank(api.getDateDerniereAssemblee())) {
				ent.setDateDerniereAssemblee(LocalDate.parse(api.getDateDerniereAssemblee(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			
			return ent;
		};
	}
}
