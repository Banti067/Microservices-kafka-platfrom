package com.kafka.notification.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.notification.dto.NotificationDTO;
import com.kafka.notification.service.NotificationService;

@Service
public class KafkaConsumer {

	@Autowired
	NotificationService notifyService;

	private final ObjectMapper objectMapper = new ObjectMapper();

	@KafkaListener(topics = "registration-success", groupId = "notification-group")
	public void consumerMessage(String message) {

		try {
			// 🔹 Kafka gives STRING
			// 🔹 Convert JSON String → DTO
			NotificationDTO dto = objectMapper.readValue(message, NotificationDTO.class);

			// 🔹 Pass to service
			notifyService.readNotification(dto);

		} catch (Exception e) {
			System.out.println("Kafka message parsing failed");
			System.out.println("Message: " + message);
			e.printStackTrace();
		}
	}
}
