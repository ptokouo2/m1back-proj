package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RegLegDao {

	@Autowired RegLegRepo repo;
	
	public Optional<EntRegLeg> rechercherParId(String id) {
		return  repo.findById(id);
	}
	
	public List<EntRegLeg> rechercherTout() {
		return repo.findAll();
	}
	
	public EntRegLeg sauvegarder(EntRegLeg ent) {		
		return repo.saveAndFlush(ent);
	}

	public List<EntRegLeg> rechercherParRegimeLegislatif(String regimeLegislatif) {
		return repo.findByRegimeLegislatif(regimeLegislatif);
	}

	public EntRegLeg supprimer(EntRegLeg ent) {
		repo.delete(ent);
		return ent;
	}
}
