package com.iitj.vccAssignment1FrontendService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iitj.vccAssignment1FrontendService.service.FrontendService;

@RestController
public class FontendController {
	
	@Autowired
	FrontendService frontendSevice;

	 @GetMapping("/getRespsonseFromBacked")
	 public String getResponseFromBackend() {
	     return frontendSevice.GetResponseFromBankendService();
	 }
}
