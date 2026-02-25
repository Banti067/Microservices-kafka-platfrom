package com.kafka.registration.kafka.service;

public final class KafkaTopics {

    public static final String REGISTERED_TOPIC = "user-registered-topic";
    public static final String VERIFICATION_PENDING_TOPIC = "user-verification-pending-topic";
    public static final String VERIFIED_TOPIC = "user-verified-topic";

    private KafkaTopics() {}
}
