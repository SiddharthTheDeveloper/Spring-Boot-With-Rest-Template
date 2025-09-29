package com.sid.RestTemplateWithSpringBoot.Entity;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PostofficeResponse {

	private String message;
	private String status;
	private List<PostOffice> postoffice;
}
