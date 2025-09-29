package com.sid.RestTemplateWithSpringBoot.Entity;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PostOffice {
	
	private String name;
	private String description;
	private String branchType;
	private String deliveryStatus;
	private String circle;
	private String district;
	private String division;
	private String region;
	private String block;
	private String state;
	private String country;
	private Integer pincode;
	

}
