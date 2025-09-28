package com.hulkhiretech.payments.sevice.impl;

import org.junit.jupiter.api.Test;

import com.google.gson.Gson;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.impl.HmacSHA256ServiceImpl;

import lombok.extern.slf4j.Slf4j;
@Slf4j
public class HmacSHA256ServiceImplTest {
	private HmacSHA256ServiceImpl hmacSHA256ServiceImpl=new HmacSHA256ServiceImpl(new Gson());
	@Test
	public void testMethod() {
		log.info("This is the test method for HmacSHA256ServiceImpl");
		String jsonData= "{ \"customerId\": \"12345\", \"amount\": 1000, \"currency\": \"INR\" }";
		String hmacSign=hmacSHA256ServiceImpl.generateSHA256Signature(jsonData);
		log.info("generated hmac signature is "+hmacSign);
	}
	

}
