package com.ideauxtech.ecom.apigateway.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EcomApigatewayServicesApplication  {
//extends SpringBootServletInitializer
	public static void main(String[] args) {
		SpringApplication.run(EcomApigatewayServicesApplication.class, args);
	}

//	@Override
//	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
//		return application.sources(EcomApigatewayServicesApplication.class);
//	}
}
