package com.hulkhiretech.payments.security;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.hulkhiretech.payments.constant.ErrorEnum;
import com.hulkhiretech.payments.exception.ValidationException;
import com.hulkhiretech.payments.pojo.ErrorResponse;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class ExceptionHandlerFilter extends OncePerRequestFilter{

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			log.info("exception filter before calling the hmac filter");
			filterChain.doFilter(request, response);
			log.info("exception filter after calling do filter");
			
		}catch(ValidationException ex){
			log.error("validation exception is {}"+ex.getMessage());
			ErrorResponse paymentResponse = new ErrorResponse(
					ex.getErrorCode(),
					ex.getErrorMessage());
			
			log.error(" paymentResponse is -> " + paymentResponse);
			Gson gson = new Gson();
			response.setStatus(HttpStatus.BAD_REQUEST.value());
			response.setContentType("application/json");
			response.getWriter().write(gson.toJson(paymentResponse));
			response.getWriter().flush();
			//other way to do above code
//			JsonObject errorJson=new JsonObject();
//			errorJson.addProperty("errorCode", ex.getErrorCode());
//			errorJson.addProperty("errorMessage", ex.getErrorMessage());
//			
//			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//			response.setContentType("application/json");
//			response.getWriter().write(errorJson.toString());
		}catch (Exception ex) {
			log.error(" generic exception message is -> " + ex.getMessage());
			
			ErrorResponse paymentResponse = new ErrorResponse(
					ErrorEnum.GenericError.getErrorCode(),
					ErrorEnum.GenericError.getErrorMessage());
			log.error(" paymentResponse is -> " + paymentResponse);
			Gson gson = new Gson();
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setContentType("application/json");
			response.getWriter().write(gson.toJson(paymentResponse));
			response.getWriter().flush();
		

//			JsonObject errorJson=new JsonObject();
//			errorJson.addProperty("errorCode", "Genaric");
//			errorJson.addProperty("errorMessage", "something went wrong!!");
//			
//			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//			response.setContentType("application/json");
//			response.getWriter().write(errorJson.toString());

		}
		
	}

}
