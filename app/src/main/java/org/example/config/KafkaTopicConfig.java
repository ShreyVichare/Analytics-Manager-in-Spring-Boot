package org.example.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    public static final String TOPIC = "testy";

    @Bean
    public NewTopic createTopic() {
        return new NewTopic(TOPIC, 1, (short) 1);
    }
}
