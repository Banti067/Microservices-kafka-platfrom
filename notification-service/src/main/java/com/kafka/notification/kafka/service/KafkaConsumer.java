package com.kafka.notification.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kafka.notification.service.NotificationService;

@Service
public class KafkaConsumer {

	@Autowired
	NotificationService notifyService;


	@KafkaListener(topics = "user-registered-topic", groupId = "notification-group-1")
    public void onRegistered(String message) {
		notifyService.readNotification(message, "REGISTERED");
    }

    @KafkaListener(topics = "user-verification-pending-topic", groupId = "notification-group-2")
    public void onVerificationPending(String message) {
    	notifyService.readNotification(message, "VERIFICATION_PENDING");
    }

    @KafkaListener(topics = "user-verified-topic", groupId = "notification-group-3")
    public void onVerified(String message) {
    	notifyService.readNotification(message, "VERIFIED");
    }
}
