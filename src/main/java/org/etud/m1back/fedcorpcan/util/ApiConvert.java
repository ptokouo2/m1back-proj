package org.etud.m1back.fedcorpcan.util;

import java.util.function.Function;

import org.etud.m1back.fedcorpcan.api.RegLeg;
import org.etud.m1back.fedcorpcan.api.StatSoc;
import org.etud.m1back.fedcorpcan.api.Ville;
import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.etud.m1back.fedcorpcan.entities.EntVille;

public class ApiConvert {

	public static final Function<RegLeg, EntRegLeg> regLegConverter;
	public static final Function<EntRegLeg, RegLeg> regLegDEConverter;
	public static final Function<StatSoc, EntStatSoc> statSocConverter;
	public static final Function<EntStatSoc, StatSoc> statSocDEConverter;
	public static final Function<Ville, EntVille> villeConverter;
	public static final Function<EntVille, Ville> villeDEConverter;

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
	}
}
