package com.hulkhiretech.payments.service.interfaces;

import java.io.UnsupportedEncodingException;

import com.hulkhiretech.payments.pojo.ReqPayment;

public interface HmacSHA256Service {
	public String generateSHA256Signature(String jsonData);
    
	public void verifyHmacSignature(String incomingHmacSignature, ReqPayment paymentDetails);
	
	public String getClientId();
	

}
