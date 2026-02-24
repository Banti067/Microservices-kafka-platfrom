package com.kafka.registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.registration.dto.RegistrationDTO;
import com.kafka.registration.service.RegistrationService;

@RestController
@RequestMapping("api/v1/")
public class RegistrationController {

	@Autowired
	RegistrationService registerservice;
	
	@PostMapping("do-registration")
	public String userRegistration(@RequestBody RegistrationDTO registerDTO) {
		
		System.out.println("registrationController.userRegistration()::::::::::::::::::");
		
		String response = registerservice.userRegisterService(registerDTO);
		return response;
	}
}
