package com.sid.RestTemplateWithSpringBoot.exception;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(ReponseNotfoundException.class)
	public ResponseEntity<Map<String, Object>> exceptionhandler(ReponseNotfoundException ex)
	{
		Map<String,Object> error = new HashMap<>();
		 error.put("timestamp=",LocalDate.now());
		 error.put("status=" ,HttpStatus.INTERNAL_SERVER_ERROR);
		 error.put("Details=",ex.getMessage());
		
		 return new ResponseEntity<> (error,HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
