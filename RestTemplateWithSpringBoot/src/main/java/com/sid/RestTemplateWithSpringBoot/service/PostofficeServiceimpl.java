package com.sid.RestTemplateWithSpringBoot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import com.sid.RestTemplateWithSpringBoot.Entity.PostofficeResponse;
import com.sid.RestTemplateWithSpringBoot.exception.ReponseNotfoundException;

@Service
public class PostofficeServiceimpl  implements PostofficeService {
	
	@Autowired
	RestTemplate restTemplate;

	@Override
	public PostofficeResponse[] getCityDetails(String city) {
		
		String url= "https://api.postalpincode.in/postoffice/"+city;
		
		PostofficeResponse[]  postofficeResponse =restTemplate.getForObject(url, PostofficeResponse[].class);
		
		if (postofficeResponse == null || postofficeResponse.length ==0)
		{
			throw new ReponseNotfoundException("No post office found for ="+city);
		}
		
		return postofficeResponse;
	}

}
