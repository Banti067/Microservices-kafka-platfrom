package com.kafka.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.notification.service.NotificationService;

@RestController
@RequestMapping("api/v1/")
public class NotificationController {
	
	@Autowired 
	NotificationService notifyService;
	
	@GetMapping("notification-status")
	public String readNotifyController() {		
		
		return "Notification service is running and listening to Kafka";
	}

}
