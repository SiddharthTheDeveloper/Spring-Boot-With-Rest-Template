package com.sid.RestTemplateWithSpringBoot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sid.RestTemplateWithSpringBoot.Entity.PostofficeResponse;
import com.sid.RestTemplateWithSpringBoot.service.PostofficeService;

@RestController
@RequestMapping("/postoffice")
public class PostofficeController {
	
	@Autowired
	PostofficeService postofficeService;
	
	@GetMapping("/city/{city}")
	public PostofficeResponse[] getCityDetails(@PathVariable String city)
	{
		
		 return postofficeService.getCityDetails(city);
	}
	
	

}
