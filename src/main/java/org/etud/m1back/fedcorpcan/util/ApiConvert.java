package org.etud.m1back.fedcorpcan.util;

import java.util.function.Function;

import org.etud.m1back.fedcorpcan.api.RegLeg;
import org.etud.m1back.fedcorpcan.entities.EntRegLeg;

public class ApiConvert {

	public static final Function<RegLeg, EntRegLeg> regLegConverter;

	static {
		
		regLegConverter = api -> {
			
			EntRegLeg ent = new EntRegLeg();
			
			
			return ent;
		};
	}
}
