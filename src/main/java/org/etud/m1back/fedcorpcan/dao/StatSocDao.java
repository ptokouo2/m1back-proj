package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * DAO de manipulation des statuts
 */
@Repository
public class StatSocDao {

	@Autowired StatSocRepo repo;
	
	public Optional<EntStatSoc> rechercherParId(String id) {
		return  repo.findById(id);
	}
	
	public List<EntStatSoc> rechercherTout() {
		return repo.findAll();
	}
	
	public EntStatSoc sauvegarder(EntStatSoc ent) {		
		return repo.saveAndFlush(ent);
	}

	public Optional<EntStatSoc> rechercherParStatutEtDetails(String statut, String details) {
		List<EntStatSoc> results = repo.findByStatutAndDetails(statut, details);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}

	public EntStatSoc supprimer(EntStatSoc ent) {
		repo.delete(ent);
		return ent;
	}

	public List<EntStatSoc> enregistrerTout(Set<EntStatSoc> liste) {
		return repo.saveAll(liste);
	}	
	
	public void supprimerTout() {
		repo.deleteAll();
	}

}
