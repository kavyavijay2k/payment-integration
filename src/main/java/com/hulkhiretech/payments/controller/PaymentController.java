package com.hulkhiretech.payments.controller;



import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.PaymentService;

import ch.qos.logback.classic.Logger;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/payments")
@Slf4j
public class PaymentController {
	
	private PaymentService paymentService;
	PaymentController(PaymentService paymentService){
		this.paymentService=paymentService;
	}
     //private Logger logger= (Logger) LoggerFactory.getLogger(PaymentController.class);
	@PostMapping
	public PaymentResponse createPayment(@RequestBody ReqPayment paymentDetails) {
		log.info("Received payment details {}", paymentDetails);
		
		PaymentResponse response=paymentService.createPayment(paymentDetails);
		log.info("responde is {}",response);
		return response;
	}

}
