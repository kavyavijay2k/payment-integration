package com.hulkhiretech.payments.controller;




import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.constant.ValidatorEnum;
import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.HmacSHA256Service;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import com.hulkhiretech.payments.service.interfaces.Validator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(Constant.PAYMENTS_ENDPOINT)
@Slf4j
@RequiredArgsConstructor
public class PaymentController {
	
	
	private final PaymentService paymentService;
	
	
	
	
//	PaymentController(PaymentService paymentService,HmacSHA256Service hmacSHA256Service){
//		this.paymentService=paymentService;
//		this.hmacSHA256Service=hmacSHA256Service;
//	}///// instead of this final keyword in the declaration and use @@RequiredArgsConstructor annotation
	
	
	
	
     //private Logger logger= (Logger) LoggerFactory.getLogger(PaymentController.class);
	@PostMapping
	public PaymentResponse createPayment(@RequestBody ReqPayment paymentDetails) {
		log.info("Received payment details {}", paymentDetails);
		
		
	//this will be handled in filters---	hmacSHA256Service.verifyHmacSignature(hmacSignature, paymentDetails);
		
		PaymentResponse response=paymentService.createPayment(paymentDetails);
		log.info("responde is {}",response);
		return response;
	}

}
