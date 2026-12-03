package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * DAO de manipulation des regimes legislatifs
 */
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

	public Optional<EntRegLeg> rechercherParRegimeLegislatif(String regimeLegislatif) {
		List<EntRegLeg> results = repo.findByRegimeLegislatif(regimeLegislatif);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}

	public EntRegLeg supprimer(EntRegLeg ent) {
		repo.delete(ent);
		return ent;
	}

	public List<EntRegLeg> enregistrerTout(Set<EntRegLeg> liste) {
		return repo.saveAll(liste);
	}

	public void supprimerTout() {
		repo.deleteAll();
	}
}
