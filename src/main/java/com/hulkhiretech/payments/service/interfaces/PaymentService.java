package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.pojo.ReqPayment;

public interface PaymentService {
	
	public PaymentResponse createPayment(ReqPayment paymentDetails); 

}
