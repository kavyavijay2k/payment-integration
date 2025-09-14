package com.hulkhiretech.payments.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.constant.ValidatorEnum;
import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import com.hulkhiretech.payments.service.interfaces.Validator;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {
	//TODO read from property file
	@Value("${validator.rules}")
	public String validationRules;

	@Value("${mytestkey}")
	public String mytestkey;
	
	private ApplicationContext applicationContext;
	
	public PaymentServiceImpl(ApplicationContext applicationContext) {
		this.applicationContext=applicationContext;
	}
	
	@Override
	public PaymentResponse createPayment(ReqPayment paymentDetails) {
		log.info("Recived incoming payment details {}",paymentDetails);
		//split by comma
		
		paymentDetails.getCustomerId().length();
		
		String[] rules=validationRules.split(",");
		for(String rule:rules) {
			log.info("Applying validation rules:{}",rule);
			Class<? extends Validator> validatorClass=
					ValidatorEnum.getValidatorClassByName(rule);
			Validator validatorBean=null;
			if(validatorClass!=null) {
			   validatorBean=applicationContext.getBean(validatorClass);
			}
			
			if((validatorBean==null)||validatorClass==null) {
				log.warn("validatorBean or validator class not found {}",rule);
				continue;
			}
			log.info("validator retrived:{}",validatorBean.getClass().getSimpleName());
			validatorBean.validate(paymentDetails);
		}
		//its temporary ,replace with actual functional values later TODO
        PaymentResponse paymentResponse=new PaymentResponse();
        paymentResponse.setId("1234");
        paymentResponse.setRedirectUrl("https://example.com?redirect?paymentId="+ paymentResponse.getId());
        		
        log.info("payment response created {}",paymentResponse);
		return paymentResponse;
	}
		@PostConstruct
		public void init() {
			log.info("*** calling init and mytestkey{}",mytestkey);		
					
	}
}

