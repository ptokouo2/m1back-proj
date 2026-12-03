package org.etud.m1back.fedcorpcan.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.StringUtils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Implementation de la validation des dates
 */
public class ValidateurDateImpl implements ConstraintValidator<ValidateurDate, String> {
    
	/**
	 * Format de la date
	 */
	String format;
	
	boolean peutEtreNulle, datePassee, dateFuture;

    @Override
    public void initialize(ValidateurDate annotation) {
    	
    	this.format = annotation.format();
    	
    	this.peutEtreNulle = annotation.peutEtreNulle();
    	
    	this.datePassee = annotation.datePassee();
    	
    	this.dateFuture = annotation.dateFuture();
    }

    @Override
    public boolean isValid(String date, ConstraintValidatorContext constraintValidatorContext) {
    	
    	if (peutEtreNulle && StringUtils.isAllBlank(date)) { return true; }
    	
    	try { 
    			
    			LocalDate d = LocalDate.parse(date, DateTimeFormatter.ofPattern(this.format));
    			
    			if (this.datePassee && d.isAfter(LocalDate.now())) { return false; }
    			
    			if (this.dateFuture && d.isBefore(LocalDate.now())) { return false; }
    		
    	} 
    	
    	catch(Exception e) { return false; }
    	
    	return true;
    }
}