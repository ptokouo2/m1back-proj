package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Classe de linkage des societes avec leur table
 */
public interface SocRepo extends JpaRepository<EntSoc, String>{

	public Optional<EntSoc> findById(String id);	
	public List<EntSoc> findByDenomination(String denomination);
	public List<EntSoc> findByNumSocieteOrNumEntreprise(String numSociete, String numEmtreprise);
	public List<EntSoc> findByDenominationOrNumSociete(String denomination, String numSociete);
	
	public List<EntSoc> findByRegimeLegislatifRegimeLegislatif(String regimeLegistalif);
	public List<EntSoc> findByStatutSocieteStatut(String statut);
	public List<EntSoc> findByStatutSocieteStatutAndStatutSocieteDetails(String statut, String details);
	public List<EntSoc> findByVillePays(String pays);
	public List<EntSoc> findByVilleVilleAndVillePays(String ville, String pays);
	public List<EntSoc> findByVilleProvinceAndVillePays(String province, String pays);
	public List<EntSoc> findByVilleVilleAndVilleProvinceAndVillePays(String ville, String province, String pays);
}
