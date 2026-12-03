package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.etud.m1back.fedcorpcan.entities.EntVille;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * DAO de manipulation des villes
 */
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

	public Optional<EntVille> rechercherParVilleProvincePays(String ville, String province, String pays) {
		List<EntVille> results = repo.findByVilleAndProvinceAndPays(ville, province, pays);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}
	
	public Optional<EntVille> rechercherParVillePays(String ville, String pays) {
		List<EntVille> results = repo.findByVilleAndPays(ville, pays);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}

	public List<EntVille> rechercherParProvincePays(String province, String pays) {
		return repo.findByProvinceAndPays(province, pays);
	}

	public List<EntVille> rechercherParPays(String pays) {
		return repo.findByPays(pays);
	}

	public EntVille supprimer(EntVille ent) {
		repo.delete(ent);
		return ent;
	}

	public List<EntVille> enregistrerTout(Set<EntVille> liste) {
		return repo.saveAll(liste);
	}
	
	public void supprimerTout() {
		repo.deleteAll();
	}
}
