package org.etud.m1back.fedcorpcan.entities;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity
@Table(name = "tbl_reg_leg")
public class EntRegLeg {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "reg_leg", nullable = false, unique = true, length = 150)
	private String regimeLegislatif;

	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}

	public EntRegLeg(String regimeLegislatif) {
		this.regimeLegislatif = regimeLegislatif;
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
