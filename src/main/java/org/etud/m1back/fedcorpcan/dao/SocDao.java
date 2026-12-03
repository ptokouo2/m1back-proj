package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Repository;

/**
 * DAO de manipulation des societes
 */
@Repository
public class SocDao {

	@Autowired SocRepo repo;
	
	public Optional<EntSoc> rechercherParId(String id) {
		return  repo.findById(id);
	}
	
	public Optional<EntSoc> rechercherParNom(String nom) {
		List<EntSoc> results = repo.findByDenomination(nom);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}
	
	public Optional<EntSoc> rechercherParNumeros(String numSociete, String numEntreprise) {
		List<EntSoc> results = repo.findByNumSocieteOrNumEntreprise(numSociete, numEntreprise);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}
	
	public Optional<EntSoc> rechercherParNomOUNumSociete(String nom, String numSociete) {
		List<EntSoc> results = repo.findByDenominationOrNumSociete(nom, numSociete);
		return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
	}
	
	public List<EntSoc> recherherParRegimeLegislatif(String regime) {
		return repo.findByRegimeLegislatifRegimeLegislatif(regime);
	}
	
	public List<EntSoc> rechercherParStatut(String statut, String details) {
		return details == null 
				? repo.findByStatutSocieteStatut(statut)
				: repo.findByStatutSocieteStatutAndStatutSocieteDetails(statut, details);
	}
	
	public List<EntSoc> rechercherParLocalisation(String ville, String province, String pays) {
		if(StringUtils.isAllBlank(ville) && StringUtils.isAllBlank(province)) {
			return repo.findByVillePays(pays);
		}
		else if (!StringUtils.isAllBlank(ville) && StringUtils.isAllBlank(province)) {
			return repo.findByVilleVilleAndVillePays(ville, pays);
		}
		else if (StringUtils.isAllBlank(ville) && !StringUtils.isAllBlank(province)) {
			return repo.findByVilleProvinceAndVillePays(province, pays);
		}
		return repo.findByVilleVilleAndVilleProvinceAndVillePays(ville, province, pays);
	}
	
	public List<EntSoc> rechercherParCriteres(EntSoc criteres) {
		return repo.findAll(Example.of(criteres));
	}
	
	public EntSoc sauvegarder(EntSoc ent) {		
		return repo.saveAndFlush(ent);
	}

	public EntSoc supprimer(EntSoc ent) {
		repo.delete(ent);
		return ent;
	}
	
	public void supprimerTout() {
		repo.deleteAll();
	}

	public List<EntSoc> enregistrerTout(Set<EntSoc> liste) {
		return repo.saveAll(liste);
	}
}