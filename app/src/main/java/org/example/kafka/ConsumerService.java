package org.example.kafka;

import org.example.config.KafkaTopicConfig;
import org.example.model.MessageEntity;
import org.example.repo.MessageRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class ConsumerService {

    private final MessageRepository repo;
    private final Counter kafkaEventCounter;

    public ConsumerService(MessageRepository repo, MeterRegistry registry) {
        this.repo = repo;
        this.kafkaEventCounter = Counter.builder("kafka_events_received_total")
                .description("Total number of Kafka messages consumed")
                .register(registry);
    }

    @Transactional
    @KafkaListener(topics = KafkaTopicConfig.TOPIC, groupId = "metrics-consumer-group")
    public void listen(String payload) {
        try {
            MessageEntity entity = new MessageEntity(payload, Instant.now());
            repo.save(entity);
            kafkaEventCounter.increment();
            System.out.println("✅ Consumed and saved: " + payload);
        } catch (Exception ex) {
            System.err.println("❌ Error saving message: " + ex.getMessage());
        }
    }
}
