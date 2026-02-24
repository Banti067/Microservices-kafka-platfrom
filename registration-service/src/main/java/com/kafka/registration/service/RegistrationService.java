package com.kafka.registration.service;

import org.springframework.stereotype.Service;

import com.kafka.registration.dto.RegistrationDTO;

@Service
public interface RegistrationService {

	public String userRegisterService(RegistrationDTO registerDTO ) ;
		
	
	
}
