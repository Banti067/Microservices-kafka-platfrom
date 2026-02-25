package com.kafka.registration.kafka.service;

import com.kafka.registration.enums.RegistrationStatus;

public class KafkaTopicResolver {

	public static String resolve(RegistrationStatus status) {

        if (status == null) {
            throw new IllegalArgumentException("RegistrationStatus cannot be null");
        }

        switch (status) {
            case REGISTERED:
                return KafkaTopics.REGISTERED_TOPIC;

            case VERIFICATION_PENDING:
                return KafkaTopics.VERIFICATION_PENDING_TOPIC;

            case VERIFIED:
                return KafkaTopics.VERIFIED_TOPIC;

            default:
                throw new IllegalStateException("Unknown status: " + status);
        }
    }
}
