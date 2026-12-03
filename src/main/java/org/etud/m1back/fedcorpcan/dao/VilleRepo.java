package org.etud.m1back.fedcorpcan.dao;

import java.util.List;
import java.util.Optional;

import org.etud.m1back.fedcorpcan.entities.EntVille;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Classe de linkage des villes avec leur table
 */
public interface VilleRepo extends JpaRepository<EntVille, String>{

	public List<EntVille> findAll();
	public Optional<EntVille> findById(String id);
	public List<EntVille> findByProvinceAndPays(String province, String pays);
	public List<EntVille> findByPays(String pays);
	public List<EntVille> findByVilleAndPays(String ville, String pays);
	public List<EntVille> findByVilleAndProvinceAndPays(String ville, String province, String pays);
}
