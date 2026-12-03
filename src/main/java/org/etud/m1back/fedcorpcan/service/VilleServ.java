package org.etud.m1back.fedcorpcan.service;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.dao.VilleDao;
import org.etud.m1back.fedcorpcan.entities.EntVille;
import org.etud.m1back.fedcorpcan.util.Consts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Services des villes
 */
@Service
public class VilleServ {

	@Autowired VilleDao dao;
	
	public List<EntVille> rechercherTout() {
		return dao.rechercherTout();
	}
	
	public List<EntVille> rechercherParProvincePays(String province, String pays) {
		return dao.rechercherParProvincePays(province, pays);
	}
	
	public List<EntVille> rechercherParPays(String pays) {
		return dao.rechercherParPays(pays);
	}

	public Optional<EntVille> rechercherParId(String id) {
		return dao.rechercherParId(id);
	}
	
	public EntVille creer(EntVille ent) {
		
		if(dao.rechercherParVillePays(ent.getVille(), ent.getPays()).isPresent()) {
			throw new RuntimeException(Consts.ENTITE_EXISTS);
		}
		
		return dao.sauvegarder(ent);
	}
	
	public EntVille modifier(String id, EntVille ent) {
		
		Optional<EntVille> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}	
		
		Optional<EntVille> resultat = dao.rechercherParVillePays(ent.getVille(), ent.getPays());		
		
		if(resultat.isPresent() && !resultat.get().getId().equals(id)) {
			throw new RuntimeException(Consts.ENTITE_EXISTS);
		}

		EntVille entSauv = entOpt.get();
		
		entSauv.setVille(ent.getVille());
		entSauv.setProvince(ent.getProvince());
		entSauv.setPays(ent.getPays());
		
		return dao.sauvegarder(entSauv);
	}
	
	public EntVille supprimer(String id) {
		
		Optional<EntVille> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}
		
		return dao.supprimer(entOpt.get());
	}
}
