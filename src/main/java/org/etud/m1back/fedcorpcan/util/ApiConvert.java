package org.etud.m1back.fedcorpcan.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;

import org.etud.m1back.fedcorpcan.api.RegLeg;
import org.etud.m1back.fedcorpcan.api.SearchParamSociete;
import org.etud.m1back.fedcorpcan.api.Soc;
import org.etud.m1back.fedcorpcan.api.StatSoc;
import org.etud.m1back.fedcorpcan.api.Ville;
import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.etud.m1back.fedcorpcan.entities.EntVille;
import org.etud.m1back.fedcorpcan.entities.SocCsv;

public class ApiConvert {

	public static final Function<RegLeg, EntRegLeg> regLegConverter;
	public static final Function<EntRegLeg, RegLeg> regLegDEConverter;
	public static final Function<StatSoc, EntStatSoc> statSocConverter;
	public static final Function<EntStatSoc, StatSoc> statSocDEConverter;
	public static final Function<Ville, EntVille> villeConverter;
	public static final Function<EntVille, Ville> villeDEConverter;
	public static final Function<Soc, EntSoc> societeConverter;
	public static final Function<EntSoc, Soc> societeDEConverter;
	public static final Function<SearchParamSociete, EntSoc> searchParamSocieteConverter;
	public static final Function<SocCsv, EntSoc> csvConverter;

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
			if (api.getDateAnniversaire() != null) {
				ent.setDateAnniversaire(LocalDate.parse(api.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setAnneeDernierDepot(api.getAnneeDernierDepot());
			if(api.getDateDerniereAssemblee() != null) {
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
			if (api.getDateAnniversaire() != null) {
				ent.setDateAnniversaire(LocalDate.parse(api.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			}
			ent.setAnneeDernierDepot(api.getAnneeDernierDepot());
			if(api.getDateDerniereAssemblee() != null) {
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
			ent.setDateAnniversaire(row.getDateAnniversaire() == null ? null : LocalDate.parse(row.getDateAnniversaire(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			ent.setAnneeDernierDepot(row.getAnneeDernierDepot() == null ? null : Integer.valueOf(row.getAnneeDernierDepot()));
			ent.setDateDerniereAssemblee(row.getDateDerniereAssemblee() == null ? null : LocalDate.parse(row.getDateDerniereAssemblee(), DateTimeFormatter.ofPattern(Consts.DATE_FORMAT)));
			ent.setRue(row.getRue());
			ent.setComplementRue(row.getComplementRue());
			ent.setCodePostal(row.getCodePostal());
			ent.setStatutSociete(new EntStatSoc(row.getStatut(), row.getDetailsStatut()));
			ent.setRegimeLegislatif(new EntRegLeg(row.getRegimeLegislatif()));
			ent.setVille(new EntVille(row.getVille(), row.getProvince(), row.getPays()));
			
			return ent;
		};

	}
}
