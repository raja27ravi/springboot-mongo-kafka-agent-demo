package com.example.demo.events;

import java.time.Instant;

public class OrderEvent {
    private String eventId;
    private OrderEventType type;
    private String orderId;
    private String payloadJson;
    private Instant occurredAt;

    public OrderEvent() {}

    public OrderEvent(String eventId, OrderEventType type, String orderId, String payloadJson, Instant occurredAt) {
        this.eventId = eventId;
        this.type = type;
        this.orderId = orderId;
        this.payloadJson = payloadJson;
        this.occurredAt = occurredAt;
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public OrderEventType getType() { return type; }
    public void setType(OrderEventType type) { this.type = type; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getPayloadJson() { return payloadJson; }
    public void setPayloadJson(String payloadJson) { this.payloadJson = payloadJson; }

    public Instant getOccurredAt() { return occurredAt; }
    public void setOccurredAt(Instant occurredAt) { this.occurredAt = occurredAt; }
}
