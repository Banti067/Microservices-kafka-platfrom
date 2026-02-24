package com.kafka.notification.service.impl;

import org.springframework.stereotype.Service;

import com.kafka.notification.dto.NotificationDTO;
import com.kafka.notification.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

	@Override
	public void readNotification(NotificationDTO notifyDTO) {

		System.out.println("Processing notification...");
		System.out.println("Name  : " + notifyDTO.getFirstName() + " " + notifyDTO.getLastName());
		System.out.println("Email : " + notifyDTO.getEmail());
		System.out.println("Phone : " + notifyDTO.getPhoneNumber());

		// here you can add email / SMS / DB save logic

	}

}
