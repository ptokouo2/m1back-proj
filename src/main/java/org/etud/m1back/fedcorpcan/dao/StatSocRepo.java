package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Classe de linkage des statuts avec leur table
 */
public interface StatSocRepo extends JpaRepository<EntStatSoc, String>{

	public List<EntStatSoc> findAll();
	public Optional<EntStatSoc> findById(String id);
	public List<EntStatSoc> findByStatutAndDetails(String statut, String details);
}
