package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Classe de linkage des regimes legislatifs avec leur table
 */
public interface RegLegRepo extends JpaRepository<EntRegLeg, String>{

	public List<EntRegLeg> findAll();
	public Optional<EntRegLeg> findById(String id);
	public List<EntRegLeg> findByRegimeLegislatif(String regimeLegislatif);
}
