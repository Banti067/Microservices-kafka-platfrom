package com.kafka.notification.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public interface NotificationService {

	 public void readNotification(String message, String status);
}
