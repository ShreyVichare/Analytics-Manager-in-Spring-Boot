package org.example.controller;

import org.example.config.KafkaTopicConfig;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ProducerController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/event")
    public ResponseEntity<String> sendEvent(@RequestBody String payload) {
        kafkaTemplate.send(KafkaTopicConfig.TOPIC, payload);
        return ResponseEntity.ok("✅ Sent to Kafka: " + payload);
    }
}
