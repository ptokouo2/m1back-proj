package org.etud.m1back.fedcorpcan.util;

import java.net.BindException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import jakarta.validation.ConstraintViolationException;

/**
 * Classe d'interception et de conversion des messages d'erreur 
 */
@ControllerAdvice
public class CtrlExceptionHandler {

	/**
	 * Intercepteur des erreurs de binding de la requete cliente aux APIs
	 * 
	 * @param ex l'erreur
	 * 
	 * @return le message d'erreur
	 */
 	@ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    private ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        
    	Map<String, Object> objectBody = new LinkedHashMap<>();
        
    	objectBody.put("date", new Date());
    	
    	objectBody.put("statut", HttpStatus.BAD_REQUEST);
 
        Set<String> exceptionalErrors = ex.getBindingResult().getAllErrors().stream()
        		
        		.map(x -> x.getDefaultMessage())
                
        		.collect(Collectors.toSet());
 
        objectBody.put("erreurs", exceptionalErrors);
 
        return new ResponseEntity<>(objectBody, HttpStatus.BAD_REQUEST);
    }
    
	/**
	 * Intercepteur de erreurs de violation de contraintes BD
	 * 
	 * @param ex l'erreur
	 * 
	 * @return le message d'erreur
	 */
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> handleConstraintViolationException(ConstraintViolationException ex) {
        
    	Map<String, Object> objectBody = new LinkedHashMap<>();
        
    	objectBody.put("date", new Date());
    	
    	objectBody.put("statut", HttpStatus.BAD_REQUEST);
 
        Set<String> exceptionalErrors = ex.getConstraintViolations().stream()
        		
        		.map(x -> x.getMessage())
                
        		.collect(Collectors.toSet());
 
        objectBody.put("erreurs", exceptionalErrors);
 
        return new ResponseEntity<>(objectBody, HttpStatus.BAD_REQUEST);
	}
 	
	/**
	 * Intercepteur de erreurs liees a la taille d'un televersement de fichier
	 * 
	 * @param ex l'erreur
	 * 
	 * @return le message d'erreur
	 */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<Object> handleMaxUploadSizeExceeded(MaxUploadSizeExceededException ex) {
    	
    	Map<String, Object> objectBody = new LinkedHashMap<>();
        
    	objectBody.put("date", new Date());
    	
    	objectBody.put("statut", HttpStatus.PAYLOAD_TOO_LARGE);
    	
    	objectBody.put("erreurs", new HashSet<String>(Arrays.asList("Fichier trop lourd")));
         
        return new ResponseEntity<>(objectBody, HttpStatus.PAYLOAD_TOO_LARGE);
    }
    
	/**
	 * Intercepteur d'autres types d'erreurs
	 * 
	 * @param ex l'erreur
	 * 
	 * @return le message d'erreur
	 */
 	@ExceptionHandler({RuntimeException.class, Exception.class})
    private ResponseEntity<Object> handleExceptionInternal(Exception ex) {
    	
    	Map<String, Object> objectBody = new LinkedHashMap<>();
        
    	objectBody.put("date", new Date());
        
    	objectBody.put("statut", HttpStatus.BAD_REQUEST);
    	
    	objectBody.put("erreurs", new HashSet<String>(Arrays.asList(ex.getMessage().split(Consts.ERR_SEP))));
 
        return new ResponseEntity<>(objectBody, HttpStatus.BAD_REQUEST);
    }
}