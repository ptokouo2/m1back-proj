package org.etud.m1back.fedcorpcan.web;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.etud.m1back.fedcorpcan.api.PatchParamAdresse;
import org.etud.m1back.fedcorpcan.api.PatchParamDescription;
import org.etud.m1back.fedcorpcan.api.PatchParamRegLeg;
import org.etud.m1back.fedcorpcan.api.PatchParamStatSoc;
import org.etud.m1back.fedcorpcan.api.ResultatSociete;
import org.etud.m1back.fedcorpcan.api.ResultatsStat;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
/**
 * Services web des societes
 */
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

	@PatchMapping("/{uuid}/regime-leg")
	public ResponseEntity<Soc> patch(@NotBlank @PathVariable String uuid, @Valid @RequestBody PatchParamRegLeg p) {
		
		return new ResponseEntity<Soc> (
				ApiConvert.societeDEConverter.apply(service.modifier(uuid, ApiConvert.patchParamRegLegConverter.apply(p), 
						EnmTypePatchSociete.REGIME_LEG)),				
				HttpStatus.OK);
	}

	@PatchMapping("/{uuid}/statut")
	public ResponseEntity<Soc> patch(@NotBlank @PathVariable String uuid, @Valid @RequestBody PatchParamStatSoc p) {
		
		return new ResponseEntity<Soc> (
				ApiConvert.societeDEConverter.apply(service.modifier(uuid, ApiConvert.patchParamStatSocConverter.apply(p), 
						EnmTypePatchSociete.STAT)),				
				HttpStatus.OK);
	}

	@PatchMapping("/{uuid}/description")
	public ResponseEntity<Soc> patch(@NotBlank @PathVariable String uuid, @Valid @RequestBody PatchParamDescription p) {
		
		return new ResponseEntity<Soc> (
				ApiConvert.societeDEConverter.apply(service.modifier(uuid, ApiConvert.patchParamDescriptionConverter.apply(p), 
						EnmTypePatchSociete.DESCRIPTION)),				
				HttpStatus.OK);
	}

	@PatchMapping("/{uuid}/adresse")
	public ResponseEntity<Soc> patch(@NotBlank @PathVariable String uuid, @Valid @RequestBody PatchParamAdresse p) {
		
		return new ResponseEntity<Soc> (
				ApiConvert.societeDEConverter.apply(service.modifier(uuid, ApiConvert.patchParamAdresseConverter.apply(p), 
						EnmTypePatchSociete.ADRESSE)),				
				HttpStatus.OK);
	}

	@DeleteMapping("/{uuid}")
	public ResponseEntity<Soc> supprimer(@NotBlank @PathVariable String uuid) {
			
			return new ResponseEntity<Soc> (
					ApiConvert.societeDEConverter.apply(service.supprimer(uuid)),				
					HttpStatus.OK);
	}
	
	@DeleteMapping(value = "purger")
	public ResponseEntity<String> purger() {
		
		return new ResponseEntity<String>(service.purger(), HttpStatus.OK);
	}
	
	@PostMapping("/importer")
	public ResponseEntity<Object> importer(@RequestParam("file") @NotNull  MultipartFile fichier) {
		
		String resultat = null;
		
		try { resultat = service.importerSocietes(fichier); } 
		
		catch(Exception e) {
	        e.printStackTrace();
			Map<String, Object> erreur = new LinkedHashMap<>();
	        
	    	erreur.put("timestamp", new Date());
	        
	    	erreur.put("statut", HttpStatus.BAD_REQUEST);
	    	
	    	erreur.put("erreur", e.getMessage());
	 
	        return new ResponseEntity<>(erreur, HttpStatus.BAD_REQUEST);			
		}

		return new ResponseEntity<>(resultat, HttpStatus.CREATED);
	}
}
