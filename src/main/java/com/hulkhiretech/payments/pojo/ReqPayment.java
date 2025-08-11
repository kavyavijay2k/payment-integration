package com.hulkhiretech.payments.pojo;

import lombok.Data;

@Data
public class ReqPayment {
	private double amt;
    private String currency;
    private String paymentMethod;  // CARD or APM
    private String paymentType;    // sale
    private String paymentProvider; // trustly
    private String customerId;
    private String email;
    private String phone;
	}
