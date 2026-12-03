package org.etud.m1back.fedcorpcan.service;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.dao.RegLegDao;
import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.etud.m1back.fedcorpcan.util.Consts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Services des regimes legislatifs
 */
@Service
public class RegLegServ {

	@Autowired RegLegDao dao;
	
	public List<EntRegLeg> rechercherTout() {
		return dao.rechercherTout();
	}
	
	public Optional<EntRegLeg> rechercherParId(String id) {
		return dao.rechercherParId(id);
	}
	
	public EntRegLeg creer(EntRegLeg ent) {
		
		if(dao.rechercherParRegimeLegislatif(ent.getRegimeLegislatif()).isPresent()) {
			throw new RuntimeException(Consts.ENTITE_EXISTS);
		}
		
		return dao.sauvegarder(ent);
	}
	
	public EntRegLeg modifier(String id, EntRegLeg ent) {
		
		Optional<EntRegLeg> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}
		
		Optional<EntRegLeg> resultat = dao.rechercherParRegimeLegislatif(ent.getRegimeLegislatif());
		
		if(resultat.isPresent() && !resultat.get().getId().equals(id)) {
			throw new RuntimeException(Consts.ENTITE_EXISTS);
		}
		
		EntRegLeg entSauv = entOpt.get();
		
		entSauv.setRegimeLegislatif(ent.getRegimeLegislatif());
		
		return dao.sauvegarder(entSauv);
	}
	
	public EntRegLeg supprimer(String id) {
		
		Optional<EntRegLeg> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}
		
		return dao.supprimer(entOpt.get());
	}
}
