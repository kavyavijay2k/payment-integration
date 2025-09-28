package com.hulkhiretech.payments.service.impl;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.HmacSHA256Service;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class HmacSHA256ServiceImpl implements HmacSHA256Service {
	private Gson gson;
	public HmacSHA256ServiceImpl(Gson gson ) {
		this.gson=gson;
	}
	@Override
	public String generateSHA256Signature(String jsonData){
	
         // Your JSON input string
           jsonData = "{ \"customerId\": \"12345\", \"amount\": 1000, \"currency\": \"INR\" }";
         String signature=null;
         // Secret key
         String secretKey = "my_secrate";

         

        
         try {
        	 SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes("UTF-8"), "HmacSHA256");

    // Create Mac instance with HmacSHA256 algorithm
        	 Mac mac = Mac.getInstance("HmacSHA256");
        	 mac.init(secretKeySpec);

    // Compute HMAC over data
        	 byte[] hmacBytes = mac.doFinal(jsonData.getBytes("UTF-8"));

    // Return Base64 encoded signature
        	 signature= Base64.getEncoder().encodeToString(hmacBytes);
        	 log.info("Hmac signature is "+signature);
         }
         catch (NoSuchAlgorithmException |InvalidKeyException e) {
        	 e.printStackTrace();
         } catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
         return signature;
	
	}
	public boolean verifyHmacSHA256Signature(ReqPayment paymentDetails,
			String incomingReqSignature) {
		
		String generatedSignature=generateSHA256Signature(gson.toJson(paymentDetails)); 
				
				
//				if(generatedSignature == null || incomingReqSignature == null) {
//					log.warn("generated incoming signature is null");
//					return false;
//				}
				return generatedSignature.equals(incomingReqSignature);
		
	}

	

}
