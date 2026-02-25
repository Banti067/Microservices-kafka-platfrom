package com.kafka.registration.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

	// kafka template mean it will take as key= service and value = String to store
	// into the broker and it should be auto wired here
	@Autowired
	private KafkaTemplate<String, Object> kafkatemplate;

	public void producerMessage(String _topic, Object _message) {

		kafkatemplate.send(_topic, _message);
	}
}
