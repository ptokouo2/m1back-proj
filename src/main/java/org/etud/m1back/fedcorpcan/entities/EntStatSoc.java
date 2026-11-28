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
@Table(name = "tbl_stat_soc")
public class EntStatSoc {
	
	@Id
	@Column(name = "uuid", nullable = false, updatable = false, unique = true, length = 36)
	private String id;

	@Column(name = "stat", nullable = false, length = 20)
	private String statutSociete;

	@Column(name = "stat_dtl", length = 50)
	private String detailsStatut;
	
	@PrePersist
	public void prePersist() {
		
		this.id = UUID.randomUUID().toString();
	}
}
