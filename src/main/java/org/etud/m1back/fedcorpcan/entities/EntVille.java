package org.etud.m1back.fedcorpcan.entities;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

/**
 * Entite ville
 */
@Entity
@Table(name = "tbl_addr_ville")
public class EntVille {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "addr_ville", nullable = false, length = 150)
	private String ville;

	@Column(name = "addr_prov", length = 50)
	private String province;

	@Column(name = "addr_pays", nullable = false, length = 50)
	private String pays;
	
	public EntVille() {}
	
	
	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getVille() {
		return ville;
	}


	public void setVille(String ville) {
		this.ville = ville;
	}


	public String getProvince() {
		return province;
	}


	public void setProvince(String province) {
		this.province = province;
	}


	public String getPays() {
		return pays;
	}


	public void setPays(String pays) {
		this.pays = pays;
	}


	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}

	public EntVille(String ville, String province, String pays) {
		this.ville = ville;
		this.province = province;
		this.pays = pays;
	}

	@Override
	public int hashCode() {
		return Objects.hash(pays, ville);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EntVille other = (EntVille) obj;
		return Objects.equals(pays, other.pays) && Objects.equals(ville, other.ville);
	}
}
