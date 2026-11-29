package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntVille;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class VilleDao {

	@Autowired VilleRepo repo;
	
	public Optional<EntVille> rechercherParId(String id) {
		return  repo.findById(id);
	}
	
	public List<EntVille> rechercherTout() {
		return repo.findAll();
	}
	
	public EntVille sauvegarder(EntVille ent) {		
		return repo.saveAndFlush(ent);
	}

	public List<EntVille> rechercherParVilleEtPays(String ville, String pays) {
		return repo.findByVilleAndPays(ville, pays);
	}
	
	public List<EntVille> rechercherParProvince(String province) {
		return repo.findByProvince(province);
	}

	public List<EntVille> rechercherParPays(String pays) {
		return repo.findByPays(pays);
	}

	public EntVille supprimer(EntVille ent) {
		repo.delete(ent);
		return ent;
	}
}
