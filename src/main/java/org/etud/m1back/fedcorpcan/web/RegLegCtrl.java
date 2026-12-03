package org.etud.m1back.fedcorpcan.web;

import java.util.List;
import java.util.stream.Collectors;

import org.etud.m1back.fedcorpcan.api.RegLeg;
import org.etud.m1back.fedcorpcan.service.RegLegServ;
import org.etud.m1back.fedcorpcan.util.ApiConvert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

/**
 * Services web des regimes legislatifs
 */
@RestController
@RequestMapping("/regimes-leg")
@Transactional
@CrossOrigin(origins = {"http://localhost:8084"})
public class RegLegCtrl {

	@Autowired RegLegServ service;
	
	@GetMapping
	public ResponseEntity<List<RegLeg>> rechercherTout() {
		
		return new ResponseEntity<List<RegLeg>>(
				service.rechercherTout().stream().map(ApiConvert.regLegDEConverter).collect(Collectors.toList()), 
				HttpStatus.OK);
	}
	
	@GetMapping("/{uuid}")
	public ResponseEntity<RegLeg> rechercherParId(@NotBlank @PathVariable String uuid) {
		
		return new ResponseEntity<RegLeg>(
				service.rechercherParId(uuid).map(ApiConvert.regLegDEConverter).orElse(null),
						HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<RegLeg> creer(@Valid @RequestBody RegLeg p) {
		
		return new ResponseEntity<RegLeg>(			
				ApiConvert.regLegDEConverter.apply(service.creer(ApiConvert.regLegConverter.apply(p))), 
				HttpStatus.CREATED);
	}
	
	@PutMapping("/{uuid}")
	public ResponseEntity<RegLeg> modifier(@NotBlank @PathVariable String uuid, @Valid @RequestBody RegLeg p) {
		
		return new ResponseEntity<RegLeg> (
				ApiConvert.regLegDEConverter.apply(service.modifier(uuid, ApiConvert.regLegConverter.apply(p))),				
				HttpStatus.OK);
	}

	@DeleteMapping("/{uuid}")
	public ResponseEntity<RegLeg> supprimer(@NotBlank @PathVariable String uuid) {
			
			return new ResponseEntity<RegLeg> (
					ApiConvert.regLegDEConverter.apply(service.supprimer(uuid)),				
					HttpStatus.OK);
		}
}
