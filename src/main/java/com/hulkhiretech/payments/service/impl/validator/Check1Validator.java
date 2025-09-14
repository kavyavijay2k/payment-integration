package com.hulkhiretech.payments.service.impl.validator;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.constant.ErrorEnum;
import com.hulkhiretech.payments.exception.ValidationException;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.Validator;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Check1Validator implements Validator {

	@Override
	public void validate(ReqPayment paymentDetails) {
		log.info("We are in check1Validator class");
		//temp logic to throw exception
		
		if((paymentDetails.getCustomerId()==null)||paymentDetails.getCustomerId().isEmpty()){
			log.error("customer id is missing.");
			 ValidationException customerIdException = new ValidationException(ErrorEnum.CUSTOMER_ID_MISSING.getErrorCode(), ErrorEnum.CUSTOMER_ID_MISSING.getErrorMessage());
			 log.error("validation failed :{}",customerIdException.getMessage());
			throw customerIdException;
		}
	}
	
	
	

}
