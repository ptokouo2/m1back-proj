package org.etud.m1back.fedcorpcan.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.StringUtils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidatorDateImpl implements ConstraintValidator<ValidatorDate, String> {
    
	String format;
	
	boolean canBeNull, beforeToday, afterToday;

    @Override
    public void initialize(ValidatorDate annotation) {
    	
    	this.format = annotation.format();
    	
    	this.canBeNull = annotation.canBeNull();
    	
    	this.beforeToday = annotation.beforeToday();
    	
    	this.afterToday = annotation.afterToday();
    }

    @Override
    public boolean isValid(String date, ConstraintValidatorContext constraintValidatorContext) {
    	
    	if (canBeNull && StringUtils.isAllBlank(date)) { return true; }
    	
    	try { 
    			
    			LocalDate d = LocalDate.parse(date, DateTimeFormatter.ofPattern(this.format));
    			
    			if (this.beforeToday && d.isAfter(LocalDate.now())) { return false; }
    			
    			if (this.afterToday && d.isBefore(LocalDate.now())) { return false; }
    		
    	} 
    	
    	catch(Exception e) { return false; }
    	
    	return true;
    }
}