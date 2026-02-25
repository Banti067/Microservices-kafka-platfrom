package com.kafka.registration.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    // user-registered-topic with 5 partitions
    @Bean
    public NewTopic userRegisteredTopic() {
        return new NewTopic("user-registered-topic", 5, (short) 1);
    }

    // user-verification-pending-topic with 5 partitions
    @Bean
    public NewTopic userVerificationPendingTopic() {
        return new NewTopic("user-verification-pending-topic", 5, (short) 1);
    }

    // user-verified-topic with 5 partitions
    @Bean
    public NewTopic userVerifiedTopic() {
        return new NewTopic("user-verified-topic", 5, (short) 1);
    }
}
