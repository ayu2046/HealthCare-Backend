package com.cts.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class MyPatientConfig {
 
	@Bean
	public OpenAPI makeOpenAPI() {
	    return new OpenAPI()
	         .info(new Info()
	            .title("Patient Management API")
	            .version("1.0")
	            .description("It allows to create web api end points to manage patient data")
	            .contact(new Contact().name("Naman Khurana").email("2440838@cognizant.com")));
	}
 
}