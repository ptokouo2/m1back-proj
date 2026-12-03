package org.etud.m1back.fedcorpcan.entities;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


/**
 * Entite statut de societe
 */
@Entity
@Table(name = "tbl_stat_soc")
public class EntStatSoc {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "stat", nullable = false, length = 20)
	private String statut;

	@Column(name = "stat_dtl", length = 50)
	private String details;
	
	public EntStatSoc() {}
	
	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}

	public EntStatSoc(String statut, String details) {
		this.statut = statut;
		this.details = details;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	@Override
	public int hashCode() {
		return Objects.hash(details, statut);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EntStatSoc other = (EntStatSoc) obj;
		return Objects.equals(details, other.details) && Objects.equals(statut, other.statut);
	}
}
