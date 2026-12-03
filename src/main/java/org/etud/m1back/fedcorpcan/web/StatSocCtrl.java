package org.etud.m1back.fedcorpcan.web;

import java.util.List;
import java.util.stream.Collectors;

import org.etud.m1back.fedcorpcan.api.StatSoc;
import org.etud.m1back.fedcorpcan.service.StatSocServ;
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
 * Services web des statuts
 */
@RestController
@RequestMapping("/statuts-soc")
@Transactional
@CrossOrigin(origins = {"http://localhost:8084"})
public class StatSocCtrl {

	@Autowired StatSocServ service;
	
	@GetMapping
	public ResponseEntity<List<StatSoc>> rechercherTout() {
		
		return new ResponseEntity<List<StatSoc>>(
				service.rechercherTout().stream().map(ApiConvert.statSocDEConverter).collect(Collectors.toList()), 
				HttpStatus.OK);
	}
	
	@GetMapping("/{uuid}")
	public ResponseEntity<StatSoc> rechercherParId(@NotBlank @PathVariable String uuid) {
		
		return new ResponseEntity<StatSoc>(
				service.rechercherParId(uuid).map(ApiConvert.statSocDEConverter).orElse(null),				
						HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<StatSoc> creer(@Valid @RequestBody StatSoc p) {
		
		return new ResponseEntity<StatSoc>(			
				ApiConvert.statSocDEConverter.apply(service.creer(ApiConvert.statSocConverter.apply(p))), 
				HttpStatus.CREATED);
	}
	
	@PutMapping("/{uuid}")
	public ResponseEntity<StatSoc> modifier(@NotBlank @PathVariable String uuid, @Valid @RequestBody StatSoc p) {
		
		return new ResponseEntity<StatSoc> (
				ApiConvert.statSocDEConverter.apply(service.modifier(uuid, ApiConvert.statSocConverter.apply(p))),				
				HttpStatus.OK);
	}

	@DeleteMapping("/{uuid}")
	public ResponseEntity<StatSoc> supprimer(@NotBlank @PathVariable String uuid) {
			
			return new ResponseEntity<StatSoc> (
					ApiConvert.statSocDEConverter.apply(service.supprimer(uuid)),				
					HttpStatus.OK);
		}
}
