package com.hulkhiretech.payments.service.impl.validator;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.Validator;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class Check2Validator implements Validator{

	@Override
	public void validate(ReqPayment paymentDetails) {
		log.info("We are in check1Validator class");
		
	}

}
