package org.example.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "analytics_events")
public class MessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 4000)
    private String payload;

    private Instant receivedAt;

    public MessageEntity() {}

    public MessageEntity(String payload, Instant receivedAt) {
        this.payload = payload;
        this.receivedAt = receivedAt;
    }

    public Long getId() { return id; }
    public String getPayload() { return payload; }
    public Instant getReceivedAt() { return receivedAt; }

    public void setId(Long id) { this.id = id; }
    public void setPayload(String payload) { this.payload = payload; }
    public void setReceivedAt(Instant receivedAt) { this.receivedAt = receivedAt; }
}