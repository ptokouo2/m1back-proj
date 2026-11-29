package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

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

	public List<EntStatSoc> rechercherParStatutEtDetails(String statut, String details) {
		return repo.findByStatutAndDetails(statut, details);
	}

	public EntStatSoc supprimer(EntStatSoc ent) {
		repo.delete(ent);
		return ent;
	}
}
