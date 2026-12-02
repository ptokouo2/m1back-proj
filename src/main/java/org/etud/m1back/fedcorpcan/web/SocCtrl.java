package org.etud.m1back.fedcorpcan.web;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.etud.m1back.fedcorpcan.api.ResultatSociete;
import org.etud.m1back.fedcorpcan.api.SearchParamLocalisation;
import org.etud.m1back.fedcorpcan.api.SearchParamNumero;
import org.etud.m1back.fedcorpcan.api.SearchParamRegLeg;
import org.etud.m1back.fedcorpcan.api.SearchParamSociete;
import org.etud.m1back.fedcorpcan.api.SearchParamStatSoc;
import org.etud.m1back.fedcorpcan.api.Soc;
import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.etud.m1back.fedcorpcan.service.SocServ;
import org.etud.m1back.fedcorpcan.util.ApiConvert;
import org.etud.m1back.fedcorpcan.util.EnmTypePatchSociete;
import org.etud.m1back.fedcorpcan.util.EnumStatistiques;
import org.etud.m1back.fedcorpcan.util.ResultatsStat;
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

@RestController
@RequestMapping("/societes")
@Transactional
@CrossOrigin(origins = {"http://localhost:8084"})
public class SocCtrl {

	@Autowired SocServ service;
	
	@GetMapping("/{uuid}")
	public ResponseEntity<Soc> rechercherParId(@NotBlank @PathVariable String uuid) {
		
		return new ResponseEntity<Soc>(
				service.rechercherParId(uuid).map(ApiConvert.societeDEConverter).orElse(null),
						HttpStatus.OK);
	}
	
	@GetMapping(value = "/search", params = "nom")
	public ResponseEntity<Soc> rechercherParNom(@NotBlank @RequestParam String nom) {
		
		return new ResponseEntity<Soc>(
				service.rechercherParNom(nom).map(ApiConvert.societeDEConverter).orElse(null),
						HttpStatus.OK);
	}
	
	@PostMapping("/search/numero")
	public ResponseEntity<List<Soc>> rechercherParNumeros(@Valid @RequestBody SearchParamNumero p) {		
		
		return new ResponseEntity<List<Soc>>(
				service.rechercherParNumeros(p.getNumSociete(), p.getNumEntreprise()).stream().map(ApiConvert.societeDEConverter).collect(Collectors.toList()),
				HttpStatus.OK);
	}
	
	@PostMapping("/search/regime-leg")
	public ResponseEntity<ResultatSociete> rechercherParRegimeLegislatif(@Valid @RequestBody SearchParamRegLeg p) {
		
		Pair<List<EntSoc>, List<ResultatsStat>> resultats = service.recherherParRegimeLegislatif(p.getRegimeLegislatif(), 
				p.getStatistiques().stream().map(EnumStatistiques::valueOf).collect(Collectors.toList()));
		
		List<Soc> societes = resultats.getLeft().stream().map(ApiConvert.societeDEConverter).collect(Collectors.toList());
		
		return new ResponseEntity<ResultatSociete>(new ResultatSociete(societes, resultats.getRight()), HttpStatus.OK);
	}
	
	@PostMapping("/search/statut")
	public ResponseEntity<ResultatSociete> rechercherParStatut(@Valid @RequestBody SearchParamStatSoc p) {
		
		Pair<List<EntSoc>, List<ResultatsStat>> resultats = service.rechercherParStatut(p.getStatut(), p.getDetails(), 
				p.getStatistiques().stream().map(EnumStatistiques::valueOf).collect(Collectors.toList()));
		
		List<Soc> societes = resultats.getLeft().stream().map(ApiConvert.societeDEConverter).collect(Collectors.toList());
		
		return new ResponseEntity<ResultatSociete>(new ResultatSociete(societes, resultats.getRight()), HttpStatus.OK);
	}

	@PostMapping("/search/localisation")
	public ResponseEntity<ResultatSociete> rechercherParLocalisation(@Valid @RequestBody SearchParamLocalisation p) {
		
		Pair<List<EntSoc>, List<ResultatsStat>> resultats = service.rechercherParLocalisation(p.getVille(),  p.getProvince(), p.getPays(), 
				p.getStatistiques().stream().map(EnumStatistiques::valueOf).collect(Collectors.toList()));
		
		List<Soc> societes = resultats.getLeft().stream().map(ApiConvert.societeDEConverter).collect(Collectors.toList());
		
		return new ResponseEntity<ResultatSociete>(new ResultatSociete(societes, resultats.getRight()), HttpStatus.OK);
	}

	@PostMapping("/search/criteres")
	public ResponseEntity<ResultatSociete> rechercherParCriteres(@Valid @RequestBody SearchParamSociete p) {
		
		Pair<List<EntSoc>, List<ResultatsStat>> resultats = service.rechercherParCriteres(ApiConvert.searchParamSocieteConverter.apply(p), 
				p.getStatistiques().stream().map(EnumStatistiques::valueOf).collect(Collectors.toList()));
		
		List<Soc> societes = resultats.getLeft().stream().map(ApiConvert.societeDEConverter).collect(Collectors.toList());
		
		return new ResponseEntity<ResultatSociete>(new ResultatSociete(societes, resultats.getRight()), HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<Soc> creer(@Valid @RequestBody Soc p) {
		
		return new ResponseEntity<Soc>(
				ApiConvert.societeDEConverter.apply(service.creer(ApiConvert.societeConverter.apply(p))), 
				HttpStatus.CREATED);
	}
	
	@PutMapping("/{uuid}")
	public ResponseEntity<Soc> modifier(@NotBlank @PathVariable String uuid, @Valid @RequestBody Soc p) {
		
		return new ResponseEntity<Soc> (
				ApiConvert.societeDEConverter.apply(service.modifier(uuid, ApiConvert.societeConverter.apply(p), 
						EnmTypePatchSociete.FULL)),				
				HttpStatus.OK);
	}

	@DeleteMapping("/{uuid}")
	public ResponseEntity<Soc> supprimer(@NotBlank @PathVariable String uuid) {
			
			return new ResponseEntity<Soc> (
					ApiConvert.societeDEConverter.apply(service.supprimer(uuid)),				
					HttpStatus.OK);
		}
}
