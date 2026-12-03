package org.etud.m1back.fedcorpcan.web;

import java.util.List;
import java.util.stream.Collectors;

import org.etud.m1back.fedcorpcan.api.Ville;
import org.etud.m1back.fedcorpcan.service.VilleServ;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

/**
 * Services web des villes
 */
@RestController
@RequestMapping("/villes-sieges")
@Transactional
@CrossOrigin(origins = {"http://localhost:8084"})
public class VilleCtrl {

	@Autowired VilleServ service;
	
	@GetMapping
	public ResponseEntity<List<Ville>> rechercherTout() {
		
		return new ResponseEntity<List<Ville>>(
				service.rechercherTout().stream().map(ApiConvert.villeDEConverter).collect(Collectors.toList()), 
				HttpStatus.OK);
	}
	
	@GetMapping("/{uuid}")
	public ResponseEntity<Ville> rechercherParId(@NotBlank @PathVariable String uuid) {
		
		return new ResponseEntity<Ville>(
				service.rechercherParId(uuid).map(ApiConvert.villeDEConverter).orElse(null),				
						HttpStatus.OK);
	}
	
	@GetMapping(value = "search", params = {"province", "pays"})
	public ResponseEntity<List<Ville>> rechercherParProvince(@RequestParam String province, @RequestParam String pays) {
		
		return new ResponseEntity<List<Ville>>(
				service.rechercherParProvincePays(province, pays).stream().map(ApiConvert.villeDEConverter).collect(Collectors.toList()),				
						HttpStatus.OK);
	}

	@GetMapping(value = "search", params = "pays")
	public ResponseEntity<List<Ville>> rechercherParPays(@NotBlank @RequestParam String pays) {
		
		return new ResponseEntity<List<Ville>>(
				service.rechercherParPays(pays).stream().map(ApiConvert.villeDEConverter).collect(Collectors.toList()),				
						HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<Ville> creer(@Valid @RequestBody Ville p) {
		
		return new ResponseEntity<Ville>(			
				ApiConvert.villeDEConverter.apply(service.creer(ApiConvert.villeConverter.apply(p))), 
				HttpStatus.CREATED);
	}
	
	@PutMapping("/{uuid}")
	public ResponseEntity<Ville> modifier(@NotBlank @PathVariable String uuid, @Valid @RequestBody Ville p) {
		
		return new ResponseEntity<Ville> (
				ApiConvert.villeDEConverter.apply(service.modifier(uuid, ApiConvert.villeConverter.apply(p))),				
				HttpStatus.OK);
	}

	@DeleteMapping("/{uuid}")
	public ResponseEntity<Ville> supprimer(@NotBlank @PathVariable String uuid) {
			
			return new ResponseEntity<Ville> (
					ApiConvert.villeDEConverter.apply(service.supprimer(uuid)),				
					HttpStatus.OK);
		}
}
