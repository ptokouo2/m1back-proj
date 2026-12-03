package org.etud.m1back.fedcorpcan.service;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.dao.StatSocDao;
import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.etud.m1back.fedcorpcan.util.Consts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Services des statuts
 */
@Service
public class StatSocServ {

	@Autowired StatSocDao dao;
	
	public List<EntStatSoc> rechercherTout() {
		return dao.rechercherTout();
	}
	
	public Optional<EntStatSoc> rechercherParId(String id) {
		return dao.rechercherParId(id);
	}
	
	public EntStatSoc creer(EntStatSoc ent) {
		
		if(dao.rechercherParStatutEtDetails(ent.getStatut(), ent.getDetails()).isPresent()) {
			throw new RuntimeException(Consts.ENTITE_EXISTS);
		}
		
		return dao.sauvegarder(ent);
	}
	
	public EntStatSoc modifier(String id, EntStatSoc ent) {
		
		Optional<EntStatSoc> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}
		
		Optional<EntStatSoc> resultat = dao.rechercherParStatutEtDetails(ent.getStatut(), ent.getDetails());
		
		if(resultat.isPresent() && !resultat.get().getId().equals(id)) {
			throw new RuntimeException(Consts.ENTITE_EXISTS);
		}

		EntStatSoc entSauv = entOpt.get();
		
		entSauv.setStatut(ent.getStatut());
		entSauv.setDetails(ent.getDetails());
		
		return dao.sauvegarder(entSauv);
	}
	
	public EntStatSoc supprimer(String id) {
		
		Optional<EntStatSoc> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}
		
		return dao.supprimer(entOpt.get());
	}
}
