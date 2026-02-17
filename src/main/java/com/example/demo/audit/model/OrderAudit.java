package com.example.demo.audit.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "order_audits")
public class OrderAudit {

    @Id
    private String id;

    private String orderId;
    private String eventType;
    private String payloadJson;
    private Instant receivedAt = Instant.now();

    public OrderAudit() {}

    public OrderAudit(String orderId, String eventType, String payloadJson) {
        this.orderId = orderId;
        this.eventType = eventType;
        this.payloadJson = payloadJson;
        this.receivedAt = Instant.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getPayloadJson() { return payloadJson; }
    public void setPayloadJson(String payloadJson) { this.payloadJson = payloadJson; }

    public Instant getReceivedAt() { return receivedAt; }
    public void setReceivedAt(Instant receivedAt) { this.receivedAt = receivedAt; }
}
