package com.hulkhiretech.payments.service.interfaces;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.pojo.ReqPayment;
@Service
public interface Validator {

	public void validate(ReqPayment paymentDetails) ;

}
