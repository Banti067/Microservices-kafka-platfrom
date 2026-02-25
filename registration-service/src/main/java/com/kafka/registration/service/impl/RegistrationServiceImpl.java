package com.kafka.registration.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.registration.dto.RegistrationDTO;
import com.kafka.registration.entity.RegistrationEntity;
import com.kafka.registration.enums.RegistrationStatus;
import com.kafka.registration.kafka.service.KafkaProducer;
import com.kafka.registration.kafka.service.KafkaTopicResolver;
import com.kafka.registration.repository.RegistrationRepository;
import com.kafka.registration.service.RegistrationService;

@Service
public class RegistrationServiceImpl implements RegistrationService {

	@Autowired
	RegistrationRepository registerRepo;

	@Autowired
	KafkaProducer kafkaProducer;

	@Override
	public String userRegisterService(RegistrationDTO registerDTO) {

		System.out.println("registrationServiceImpl.userRegisterService()::::::::::::");

//		String message = mapObjToJson(registerDTO);
//		System.out.println("registrationServiceImpl.userRegisterService()....." + message);
//		
//		kafkaproducer.producerMessage("registration-success", message);

		// Decide status dynamically
		RegistrationStatus status = registerDTO.getStatus() != null ? registerDTO.getStatus()
				: RegistrationStatus.REGISTERED;

		RegistrationEntity registerEntity = new RegistrationEntity();
		registerEntity.setFirstName(registerDTO.getFirstName());
		registerEntity.setLastName(registerDTO.getLastName());
		registerEntity.setPhoneNumber(registerDTO.getPhoneNumber());
		registerEntity.setEmail(registerDTO.getEmail());
		registerEntity.setStatus(status);

		registerRepo.save(registerEntity);

		// Create Kafka Event (service boundary contract)
		RegistrationDTO eventDto = new RegistrationDTO();
		eventDto.setFirstName(registerEntity.getFirstName());
		eventDto.setLastName(registerEntity.getLastName());
		eventDto.setPhoneNumber(registerEntity.getPhoneNumber());
		eventDto.setEmail(registerEntity.getEmail());
		eventDto.setStatus(registerEntity.getStatus());

		// Resolve topic
		String topic = KafkaTopicResolver.resolve(status);

		// Send event to correct topic
		kafkaProducer.producerMessage(topic, eventDto);

		return "User processed with status: " + status;
	}

//	private String mapObjToJson(RegistrationDTO order) {
//		ObjectMapper mapper = new ObjectMapper();
//
//		String json = null;
//		try {
//			json = mapper.writeValueAsString(order);
//		} catch (JsonProcessingException e) {
//			e.printStackTrace();
//		}
//
//		return json;
//	}

}
