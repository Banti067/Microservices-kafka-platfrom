package com.kafka.notification.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.notification.dto.NotificationDTO;
import com.kafka.notification.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

	  private final ObjectMapper objectMapper = new ObjectMapper();

	    @Override
	    public void readNotification(String message, String status) {

	        try {
	            Map<String, Object> event =
	                    objectMapper.readValue(message, Map.class);

	            NotificationDTO dto = new NotificationDTO();
	            dto.setFirstName((String) event.get("firstName"));
	            dto.setLastName((String) event.get("lastName"));
	            dto.setEmail((String) event.get("email"));
	            dto.setPhoneNumber((String) event.get("phoneNumber"));
	            dto.setStatus(status);

	            System.out.println("=================================");
	            System.out.println("NOTIFICATION RECEIVED");
	            System.out.println("Status : " + dto.getStatus());
	            System.out.println("Name   : " + dto.getFirstName() + " " + dto.getLastName());
	            System.out.println("Email  : " + dto.getEmail());
	            System.out.println("Phone  : " + dto.getPhoneNumber());
	            System.out.println("=================================");

	        } catch (Exception e) {
	            System.err.println("Failed to parse Kafka message: " + message);
	            e.printStackTrace();
	        }
	    }

}
