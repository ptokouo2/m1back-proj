package org.etud.m1back.fedcorpcan.entities;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

/**
 * Entite regime legislatif
 */
@Entity
@Table(name = "tbl_reg_leg")
public class EntRegLeg {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "reg_leg", nullable = false, unique = true, length = 150)
	private String regimeLegislatif;

	public EntRegLeg() { }
	
	public EntRegLeg(String regimeLegislatif) {
		this.regimeLegislatif = regimeLegislatif;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getRegimeLegislatif() {
		return regimeLegislatif;
	}

	public void setRegimeLegislatif(String regimeLegislatif) {
		this.regimeLegislatif = regimeLegislatif;
	}

	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}

	@Override
	public int hashCode() {
		return Objects.hash(regimeLegislatif);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EntRegLeg other = (EntRegLeg) obj;
		return Objects.equals(regimeLegislatif, other.regimeLegislatif);
	}
	
	
}
