package com.sid.RestTemplateWithSpringBoot.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.sid.RestTemplateWithSpringBoot.Entity.PostofficeResponse;

public interface PostofficeService {
	
	public PostofficeResponse[] getCityDetails(String city);
	

}
