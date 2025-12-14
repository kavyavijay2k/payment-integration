package com.hulkhiretech.payments.sevice.impl;

import org.junit.jupiter.api.Test;

import com.google.gson.Gson;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.impl.HmacSHA256ServiceImpl;

import lombok.extern.slf4j.Slf4j;
@Slf4j
public class HmacSHA256ServiceImplTest {
	
	Gson gson=new Gson();
	private HmacSHA256ServiceImpl hmacSHA256ServiceImpl=new HmacSHA256ServiceImpl(gson);
	@Test
	public void testMethod() {
		ReqPayment reqPayment = new ReqPayment();

        reqPayment.setAmt(1500);
        reqPayment.setCurrency("INR");
        reqPayment.setPaymentMethod("CARD");
        reqPayment.setPaymentType("SALE");
        reqPayment.setPaymentProvider("TRUSTLY");
        reqPayment.setCustomerId("CUST123");
        reqPayment.setEmail("customer@example.com");
        reqPayment.setPhone("+911234567890");
		
		log.info("This is the test method for HmacSHA256ServiceImpl");
		
		String jsonData= gson.toJson(reqPayment);
		log.info("json input is {}"+jsonData);
		String hmacSign=hmacSHA256ServiceImpl.generateSHA256Signature(jsonData);
		log.info("generated hmac signature is "+hmacSign);
	}
	

}
