package com.iitj.vccAssignment1BackendService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BackendController {
	
	@GetMapping("/sendResponse")
	public String getResposeFromBackend() {
		return "Hello..!! From The Backend VM";
	}

}
