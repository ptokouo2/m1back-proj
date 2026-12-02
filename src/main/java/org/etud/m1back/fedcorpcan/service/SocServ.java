package org.etud.m1back.fedcorpcan.service;

import static org.springframework.util.CollectionUtils.isEmpty;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.etud.m1back.fedcorpcan.dao.RegLegDao;
import org.etud.m1back.fedcorpcan.dao.SocDao;
import org.etud.m1back.fedcorpcan.dao.StatSocDao;
import org.etud.m1back.fedcorpcan.dao.VilleDao;
import org.etud.m1back.fedcorpcan.entities.EntRegLeg;
import org.etud.m1back.fedcorpcan.entities.EntSoc;
import org.etud.m1back.fedcorpcan.entities.EntStatSoc;
import org.etud.m1back.fedcorpcan.entities.EntVille;
import org.etud.m1back.fedcorpcan.entities.SocCsv;
import org.etud.m1back.fedcorpcan.util.ApiConvert;
import org.etud.m1back.fedcorpcan.util.Consts;
import org.etud.m1back.fedcorpcan.util.EnmTypePatchSociete;
import org.etud.m1back.fedcorpcan.util.EnumStatistiques;
import org.etud.m1back.fedcorpcan.util.ResultatsStat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

@Service
public class SocServ {
	
	@Autowired SocDao dao;
	@Autowired StatSocDao daoStatSoc;
	@Autowired RegLegDao daoRegLeg;
	@Autowired VilleDao daoVille;
	
	public Optional<EntSoc> rechercherParId(String id) {
		return dao.rechercherParId(id);
	}
	
	public Optional<EntSoc> rechercherParNom(String nom) {
		return dao.rechercherParNom(nom);
	}
	
	public Optional<EntSoc> rechercherParNumeros(String numSociete, String numEntreprise) {
		return dao.rechercherParNumeros(numSociete, numEntreprise);
	}

	public Pair<List<EntSoc>, List<ResultatsStat>> recherherParRegimeLegislatif(String regime, List<EnumStatistiques> statistiques) {	
		List<EntSoc> resultats = dao.recherherParRegimeLegislatif(regime);
		return Pair.of(resultats, isEmpty(statistiques) ? new ArrayList<>() : calculerStatistiques(resultats, statistiques));
	}
	
	public Pair<List<EntSoc>, List<ResultatsStat>> rechercherParStatut(String statut, String details, List<EnumStatistiques> statistiques) {
		List<EntSoc> resultats = dao.rechercherParStatut(statut, details);
		return Pair.of(resultats, isEmpty(statistiques) ? new ArrayList<>() : calculerStatistiques(resultats, statistiques));
	}
	
	public Pair<List<EntSoc>, List<ResultatsStat>> rechercherParLocalisation(String ville, String province, String pays, List<EnumStatistiques> statistiques) {
		List<EntSoc> resultats = dao.rechercherParLocalisation(ville, province, pays);
		return Pair.of(resultats, isEmpty(statistiques) ? new ArrayList<>() : calculerStatistiques(resultats, statistiques));
	}
	
	public Pair<List<EntSoc>, List<ResultatsStat>> rechercherParCriteres(EntSoc criteres, List<EnumStatistiques> statistiques) {
		List<EntSoc> resultats = dao.rechercherParCriteres(criteres);
		return Pair.of(resultats, isEmpty(statistiques) ? new ArrayList<>() : calculerStatistiques(resultats, statistiques));
	}
	
	public EntSoc creer(EntSoc ent) {
		
		if(dao.rechercherParNomOUNumeros(ent.getDenomination(), ent.getNumSociete(), ent.getNumEntreprise()).isPresent()) {
			throw new RuntimeException(Consts.ENTITE_EXISTS + ": verifier les champs Denomination et/ou les numeros de la societe");
		}
		
		EntStatSoc statSoc = daoStatSoc.rechercherParStatutEtDetails(ent.getStatutSociete().getStatut(), ent.getStatutSociete().getDetails())
				.orElseThrow(() -> new RuntimeException("Statut introuvable !"));
		
		EntRegLeg regLeg = daoRegLeg.rechercherParRegimeLegislatif(ent.getRegimeLegislatif().getRegimeLegislatif())
				.orElseThrow(() -> new RuntimeException("Regime legislatif introuvable !"));
		
		EntVille ville = daoVille.rechercherParVilleProvincePays(ent.getVille().getVille(), ent.getVille().getProvince(), ent.getVille().getPays())
				.orElseThrow(() -> new RuntimeException("Ville introuvable !"));
		
		ent.setStatutSociete(statSoc);
		ent.setRegimeLegislatif(regLeg);
		ent.setVille(ville);
		
		return dao.sauvegarder(ent);
	}
	
	public EntSoc modifier(String id, EntSoc ent, EnmTypePatchSociete typePatching) {
		
		Optional<EntSoc> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}	
		
		Optional<EntSoc> resultat = dao.rechercherParNomOUNumeros(ent.getDenomination(), ent.getNumSociete(), ent.getNumEntreprise());
		
		if(resultat.isPresent() && !resultat.get().getId().equals(id)) {
			throw new RuntimeException(Consts.ENTITE_EXISTS + ": verifier les champs Denomination et/ou les numeros de la societe");
		}	

		EntSoc entSauv = entOpt.get();
		
		switch(typePatching) {
		case REGIME_LEG:
			entSauv.setRegimeLegislatif(daoRegLeg.rechercherParRegimeLegislatif(ent.getRegimeLegislatif().getRegimeLegislatif())
					.orElseThrow(() -> new RuntimeException("Regime legislatif introuvable !")));
			break;
		case STAT:
			entSauv.setStatutSociete(daoStatSoc.rechercherParStatutEtDetails(ent.getStatutSociete().getStatut(), ent.getStatutSociete().getDetails())
					.orElseThrow(() -> new RuntimeException("Statut introuvable !")));
			break;
		case ADDRESSE:
			entSauv.setRue(ent.getRue());
			entSauv.setComplementRue(ent.getComplementRue());
			entSauv.setCodePostal(ent.getCodePostal());
			entSauv.setVille(daoVille.rechercherParVilleProvincePays(ent.getVille().getVille(), ent.getVille().getProvince(), ent.getVille().getPays())
					.orElseThrow(() -> new RuntimeException("Ville introuvable !")));
			break;
		case DESCRIPTION:
			entSauv.setDenomination(ent.getDenomination());
			entSauv.setDateAnniversaire(ent.getDateAnniversaire());
			entSauv.setAnneeDernierDepot(ent.getAnneeDernierDepot());
			entSauv.setDateDerniereAssemblee(ent.getDateDerniereAssemblee());
			break;
		case FULL:
			entSauv.setDenomination(ent.getDenomination());
			entSauv.setDateAnniversaire(ent.getDateAnniversaire());
			entSauv.setAnneeDernierDepot(ent.getAnneeDernierDepot());
			entSauv.setDateDerniereAssemblee(ent.getDateDerniereAssemblee());
			entSauv.setRue(ent.getRue());
			entSauv.setComplementRue(ent.getComplementRue());
			entSauv.setCodePostal(ent.getCodePostal());
			entSauv.setVille(daoVille.rechercherParVilleProvincePays(ent.getVille().getVille(), ent.getVille().getProvince(), ent.getVille().getPays())
					.orElseThrow(() -> new RuntimeException("Ville introuvable !")));
			entSauv.setStatutSociete(daoStatSoc.rechercherParStatutEtDetails(ent.getStatutSociete().getStatut(), ent.getStatutSociete().getDetails())
					.orElseThrow(() -> new RuntimeException("Statut introuvable !")));
			entSauv.setRegimeLegislatif(daoRegLeg.rechercherParRegimeLegislatif(ent.getRegimeLegislatif().getRegimeLegislatif())
					.orElseThrow(() -> new RuntimeException("Regime legislatif introuvable !")));
			break;
			
		default: throw new RuntimeException("Type non supporte !");
		}
		
		return dao.sauvegarder(entSauv);
	}

	public EntSoc supprimer(String id) {
		
		Optional<EntSoc> entOpt = dao.rechercherParId(id);
		
		if(!entOpt.isPresent()) {
			throw new RuntimeException(Consts.ENTITE_NOT_EXISTS);
		}
		
		return dao.supprimer(entOpt.get());
	}
	
	public String importerSocietes(MultipartFile fichier) throws Exception {
		
		List<SocCsv> donnees = extraireSocietes(fichier);
		
		if(CollectionUtils.isEmpty(donnees)) {
			return "0 societes importees";
		}
		
		Set<EntStatSoc> listeStatSoc = new HashSet<>();
		Set<EntRegLeg> listeRegLeg = new HashSet<>();
		Set<EntVille> listeVille = new HashSet<>();
		Set<EntSoc> listeSociete = new HashSet<>();
		
		for(SocCsv donnee: donnees) {
			
			listeStatSoc.add(new EntStatSoc(donnee.getStatut(), donnee.getDetailsStatut()));
			listeRegLeg.add(new EntRegLeg(donnee.getRegimeLegislatif()));
			listeVille.add(new EntVille(donnee.getVille(), donnee.getProvince(), donnee.getPays()));
			listeSociete.add(ApiConvert.csvConverter.apply(donnee));
		}
		
		listeStatSoc = new HashSet<>(daoStatSoc.enregistrerTout(listeStatSoc));
		listeRegLeg = new HashSet<>(daoRegLeg.enregistrerTout(listeRegLeg));
		listeVille = new HashSet<>(daoVille.enregistrerTout(listeVille));
		
		for(EntSoc societe: listeSociete) {
			societe.setStatutSociete(listeStatSoc.stream()
					.filter(s -> s.equals(new EntStatSoc(societe.getStatutSociete().getStatut(), societe.getStatutSociete().getDetails())))
					.findFirst().get());
			societe.setRegimeLegislatif(listeRegLeg.stream()
					.filter(s -> s.equals(new EntRegLeg(societe.getRegimeLegislatif().getRegimeLegislatif())))
					.findFirst().get());
			societe.setVille(listeVille.stream()
					.filter(s -> s.equals(new EntVille(societe.getVille().getVille(), societe.getVille().getProvince(), societe.getVille().getPays())))
					.findFirst().get());
		}
		
		listeSociete = new HashSet<>(dao.enregistrerTout(listeSociete));
		
		return String.format("Enregistrees: societes[%d] - statuts[%d] - regimes legislatifs[%d] - villes[%d]", 
				listeSociete.size(), listeStatSoc.size(), listeRegLeg.size(), listeVille.size());
    }
	
	
	private List<SocCsv> extraireSocietes(MultipartFile fichier) throws Exception {
		
		try (Reader reader = new BufferedReader(new InputStreamReader(fichier.getInputStream(), StandardCharsets.UTF_8))) {
            
            CsvToBean<SocCsv> csvToSoc = new CsvToBeanBuilder<SocCsv>(reader)
                    .withType(SocCsv.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();

            return csvToSoc.parse();
        }
	}

	private List<ResultatsStat> calculerStatistiques(List<EntSoc> listeSocietes, List<EnumStatistiques> statistiques) {

	    List<ResultatsStat> resultats = new ArrayList<>();

	    if (isEmpty(listeSocietes)) { return resultats; }
	    
	    Map<String, Long> donnees = null;

	    for (EnumStatistiques statistique : statistiques) {

	    	donnees = new TreeMap<>();

	        for (EntSoc socIt : listeSocietes) {	        	
	        	donnees.merge(getCleGroupage(statistique, socIt), 1L, Long::sum);
	        }

	        resultats.add(new ResultatsStat(statistique.getTitre(), donnees));
	    }

	    return resultats;
	}

	private String getCleGroupage(EnumStatistiques statistique, EntSoc soc) {
        
        if(statistique == EnumStatistiques.REGIME_LEG) {
        	return soc.getRegimeLegislatif().getRegimeLegislatif();
        }
        
        if(statistique == EnumStatistiques.STAT) {
        	return soc.getStatutSociete().getStatut()
        			+ " - "
        			+ (soc.getStatutSociete().getDetails() == null ? "Aucun" : soc.getStatutSociete().getDetails());
        }
        
        if(statistique == EnumStatistiques.VILLE) {
        	return soc.getVille().getVille() + " - " + soc.getVille().getPays();
        }

        if(statistique == EnumStatistiques.PROVINCE) {
        	return (soc.getVille().getProvince() == null ? "Aucune" : soc.getVille().getProvince())
             		+ " - "
             		+ soc.getVille().getPays();
        }
             
        if(statistique == EnumStatistiques.PAYS) {
        	return soc.getVille().getPays();
        }
        
        throw new RuntimeException("Type de statistiques non supporte!");
	}
}