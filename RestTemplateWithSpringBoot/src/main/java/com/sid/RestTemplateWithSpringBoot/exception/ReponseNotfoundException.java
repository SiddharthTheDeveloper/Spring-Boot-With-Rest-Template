package com.sid.RestTemplateWithSpringBoot.exception;

import lombok.Data;


public class ReponseNotfoundException extends RuntimeException {

	public ReponseNotfoundException(String message) {
		super(message);
	}
	
	

}
