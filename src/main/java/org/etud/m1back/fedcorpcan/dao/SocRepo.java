package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocRepo extends JpaRepository<EntSoc, String>{

	public Optional<EntSoc> findById(String id);	
	public List<EntSoc> findByDenomination(String denomination);
	public List<EntSoc> findByNumSocieteOrNumEntreprise(String numSociete, String numEmtreprise);
	public List<EntSoc> findByDenominationOrNumSocieteOrNumEntreprise(String denomination, String numSociete, String numEntreprise);
	
	public List<EntSoc> findByRegimeLegislatifRegimeLegislatif(String regimeLegistalif);
	public List<EntSoc> findByStatutSocieteStatut(String statut);
	public List<EntSoc> findByStatutSocieteStatutAndStatutSocieteDetails(String statut, String details);
	public List<EntSoc> findByVilleVilleOrVilleProvinceOrVillePays(String ville, String province, String pays);
}
