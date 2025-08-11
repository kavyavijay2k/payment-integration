package com.hulkhiretech.payments.service.impl;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
@Service
public class PaymentServiceImpl implements PaymentService {
	org.slf4j.Logger logger=LoggerFactory.getLogger(PaymentServiceImpl.class);
	
	@Override
	public PaymentResponse createPayment(ReqPayment paymentDetails) {
		logger.info("Recived incoming payment details {}",paymentDetails);
		//its temporary ,replace with actual functional values later TODO
        PaymentResponse paymentResponse=new PaymentResponse();
        paymentResponse.setId("1234");
        paymentResponse.setRedirectUrl("https://example.com?redirect?paymentId="+ paymentResponse.getId());
        		
        logger.info("payment response created {}",paymentResponse);
		return paymentResponse;
	}

}
