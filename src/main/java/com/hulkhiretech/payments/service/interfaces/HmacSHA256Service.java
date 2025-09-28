package com.hulkhiretech.payments.service.interfaces;

import java.io.UnsupportedEncodingException;

public interface HmacSHA256Service {
	public String generateSHA256Signature(String jsonData);

	

}
