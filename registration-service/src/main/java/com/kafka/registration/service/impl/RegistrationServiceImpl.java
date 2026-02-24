package com.kafka.registration.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.registration.dto.RegistrationDTO;
import com.kafka.registration.kafka.service.KafkaProducer;
import com.kafka.registration.service.RegistrationService;

@Service
public class RegistrationServiceImpl implements RegistrationService{
	
	@Autowired
	KafkaProducer kafkaproducer;

	@Override
	public String userRegisterService(RegistrationDTO registerDTO) {
		
		System.out.println("registrationServiceImpl.userRegisterService()::::::::::::");
		
		String message = mapObjToJson(registerDTO);
		System.out.println("registrationServiceImpl.userRegisterService()....." + message);
		
		kafkaproducer.producerMessage("registration-success", message);
		
		return "User Registered Successfully";
	}
	
	private String mapObjToJson(RegistrationDTO order) {
		ObjectMapper mapper = new ObjectMapper();

		String json = null;
		try {
			json = mapper.writeValueAsString(order);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}

		return json;
	}

}
