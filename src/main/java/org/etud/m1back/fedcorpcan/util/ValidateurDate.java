package org.etud.m1back.fedcorpcan.util;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.CONSTRUCTOR;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE_USE;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/**
 * Interface de validation des dates
 */
@Target({ METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidateurDateImpl.class)
public @interface ValidateurDate {
    
	String format() default "yyyy-MM-dd";
	
	boolean peutEtreNulle() default false;
	
	boolean datePassee() default false;
	
	boolean dateFuture() default false;

	String message();

    Class<?>[] groupes() default {};
    
    Class<? extends Payload>[] payload() default {};
}