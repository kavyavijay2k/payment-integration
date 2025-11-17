package com.hulkhiretech.payments.security;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.google.gson.Gson;
import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.pojo.ReqPayment;
import com.hulkhiretech.payments.service.interfaces.HmacSHA256Service;
import com.hulkhiretech.payments.util.RequestUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class HmacFilter extends OncePerRequestFilter {
	
	//it is not spring bean, it is we manually calling by giving constractor in security configuration
	private  HmacSHA256Service hmacSHA256Service;
	
	public HmacFilter(HmacSHA256Service hmacSHA256Service) {
		this.hmacSHA256Service=hmacSHA256Service;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest requestRef, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		log.info("hmac filter processing request");
		WrappedRequest wrappedRequest = new WrappedRequest(requestRef);


		String incommingHmacSignature= wrappedRequest.getHeader(Constant.HMAC_SIGNATURE);
		ReqPayment reqObj= RequestUtil.extractPaymentRequest(wrappedRequest);
		log.info("Hmac extracted request reqObj={}",reqObj);
		hmacSHA256Service.verifyHmacSignature(incommingHmacSignature, reqObj); //TODO hmac service verification logic will come here


		log.info("access granted for the request");
		SecurityContext context = SecurityContextHolder.createEmptyContext(); 
		Authentication authentication =new HmacAuthenticationToken(hmacSHA256Service.getClientId(), incommingHmacSignature);
		context.setAuthentication(authentication);

		SecurityContextHolder.setContext(context);
		log.info("security context set with authentication");
		filterChain.doFilter(wrappedRequest, response);
		return;






	}

}
