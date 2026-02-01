package com.iitj.vccAssignment1FrontendService.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class FrontendService {
	
	private final RestTemplate restTemplate = new RestTemplate();
	
	public String GetResponseFromBankendService() {
		String backendUrl = "http://192.168.1.12:8080/sendResponse";
		
		try {
			return restTemplate.getForObject(backendUrl, String.class);
		} catch (RestClientException e) {
			System.out.println("Exception : " + e.getMessage());
			return null;
		}
		
	}

	
	
			
}
