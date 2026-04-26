package com.devPontes.tradeME.configs;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



public class WebMvcConfig implements WebMvcConfigurer {

	@Override
	public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
		Map<String, MediaType> mediaType = new HashMap<>();
		mediaType.put("xml", MediaType.APPLICATION_XML);
		mediaType.put("json", MediaType.APPLICATION_JSON);
		mediaType.put("pdf", MediaType.APPLICATION_PDF);
		
		configurer.mediaTypes(mediaType);
		
	}
	
	
	
}
