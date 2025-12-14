package com.hulkhiretech.payments.service.impl;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.hulkhiretech.payments.constant.ErrorEnum;
import com.hulkhiretech.payments.exception.ValidationException;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.HmacSHA256Service;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class HmacSHA256ServiceImpl implements HmacSHA256Service {
	private Gson gson;
	@Value("${merchant.client.id}")
	public String clientId;
	public HmacSHA256ServiceImpl(Gson gson ) {
		this.gson=gson;
	}
	@Override
	public String generateSHA256Signature(String jsonData){
//	
//         // Your JSON input string
//           jsonData = "{ \"customerId\": \"12345\", \"amount\": 1000, \"currency\": \"INR\" }";
//         String signature=null;
//         // Secret key
//         String secretKey = "my_secrate";
//
//         
//
//        
//         try {
//        	 SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes("UTF-8"), "HmacSHA256");
//
//    // Create Mac instance with HmacSHA256 algorithm
//        	 Mac mac = Mac.getInstance("HmacSHA256");
//        	 mac.init(secretKeySpec);
//
//    // Compute HMAC over data
//        	 byte[] hmacBytes = mac.doFinal(jsonData.getBytes("UTF-8"));
//
//    // Return Base64 encoded signature
//        	 signature= Base64.getEncoder().encodeToString(hmacBytes);
//        	 log.info("generated Hmac signature is "+signature);
//         }
		String signature = null;
	    String secretKey = "my_secrate";
	 try {
	        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes("UTF-8"), "HmacSHA256");

	        Mac mac = Mac.getInstance("HmacSHA256");
	        mac.init(secretKeySpec);

	        byte[] hmacBytes = mac.doFinal(jsonData.getBytes("UTF-8"));

	        signature = Base64.getEncoder().encodeToString(hmacBytes);
	        log.info("Generated HMAC signature = {}", signature);

	    } catch (Exception e) {
	        log.error("Error generating HMAC signature", e);
	    }
	    return signature;
	}
//         catch (NoSuchAlgorithmException |InvalidKeyException e) {
//        	 e.printStackTrace();
//         } catch (IllegalStateException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (UnsupportedEncodingException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//         return signature;
//	
//	}
	@Override
	public void verifyHmacSignature(String incomingHmacSignature, ReqPayment paymentDetails) {
		if(incomingHmacSignature==null||incomingHmacSignature.isEmpty()){
			log.error("hmac signature is null or empty");
			
			 
			throw new ValidationException(
					 ErrorEnum.Hmsc_Signature_MISSING.getErrorCode(), 
					 ErrorEnum.Hmsc_Signature_MISSING.getErrorMessage());
		}
		
		String jsonReq=gson.toJson(paymentDetails);
		
		String generatedHmacSignature=generateSHA256Signature(jsonReq);
		log.info("generated hmac signature {}",generatedHmacSignature);
		if(!incomingHmacSignature.equals(generatedHmacSignature)) {
			log.error("Hmac signature verification failed: incoming {}, generated {}",incomingHmacSignature, generatedHmacSignature);
			
			throw new ValidationException(
					 ErrorEnum.Invalid_Hmac_Signature.getErrorCode(), 
					 ErrorEnum.Invalid_Hmac_Signature.getErrorMessage());
		}
		log.info("verification completed for the hmac signature,Hmac incomming signature is {}",incomingHmacSignature);
	}
	@Override
	public String getClientId() {
		// TODO Auto-generated method stub
		return clientId;
	}
	

	

}
