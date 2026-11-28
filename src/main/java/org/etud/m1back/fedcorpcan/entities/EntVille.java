package org.etud.m1back.fedcorpcan.entities;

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
	
	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}
}
