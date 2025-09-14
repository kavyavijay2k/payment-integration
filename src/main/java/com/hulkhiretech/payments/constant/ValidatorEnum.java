package com.hulkhiretech.payments.constant;

import java.util.HashMap;
import java.util.Map;

import com.hulkhiretech.payments.service.impl.validator.Check1Validator;
import com.hulkhiretech.payments.service.impl.validator.Check2Validator;
import com.hulkhiretech.payments.service.interfaces.Validator;

public enum ValidatorEnum {
	CHECK1_VALIDATOR_RULE("CHECK1_VALIDATOR_RULE",  Check1Validator.class),
	CHECK2_VALIDATOR_RULE("CHECK2_VALIDATOR_RULE",  Check2Validator.class);

	private final String ruleName;
	private final Class<? extends Validator> validatorClass;
	private static final Map<String,ValidatorEnum>NAME_TO_ENUM_MAP=new HashMap<>();
	
	static {
		for(ValidatorEnum type:values()) {
			NAME_TO_ENUM_MAP.put(type.ruleName, type);
		}
	}
	
	ValidatorEnum(String ruleName, Class<? extends Validator> validatorClass ) {
		this.ruleName=ruleName;
		this.validatorClass=validatorClass;
	}
	
	public static Class<? extends Validator> getValidatorClassByName(String ruleName) {
		ValidatorEnum type=NAME_TO_ENUM_MAP.get(ruleName);
		if(type== null) {
			return null;
		}
		return type.validatorClass;
		
		
	}

}
