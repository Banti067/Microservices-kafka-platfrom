package com.kafka.notification.service;

import org.springframework.stereotype.Service;

import com.kafka.notification.dto.NotificationDTO;

@Service
public interface NotificationService {

	public void readNotification(NotificationDTO notification);
}
