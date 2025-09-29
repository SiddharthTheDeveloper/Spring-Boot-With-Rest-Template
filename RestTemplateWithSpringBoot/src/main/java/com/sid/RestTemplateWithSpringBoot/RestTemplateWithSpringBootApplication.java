package com.sid.RestTemplateWithSpringBoot;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class RestTemplateWithSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestTemplateWithSpringBootApplication.class, args);
	}
	
	
	/*
	 * @Bean RestTemplate resttemplate() { return new RestTemplate(); }
	 */
}
