package com.example.demo.kafka;

import com.example.demo.audit.model.OrderAudit;
import com.example.demo.audit.repo.OrderAuditRepository;
import com.example.demo.events.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private final OrderAuditRepository auditRepository;

    public OrderEventConsumer(OrderAuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    @KafkaListener(topics = "${app.kafka.topic.orders}", groupId = "${spring.kafka.consumer.group-id}")
    public void onMessage(OrderEvent event) {
        // Persist an audit entry for learning/traceability
        OrderAudit audit = new OrderAudit(event.getOrderId(), event.getType().name(), event.getPayloadJson());
        auditRepository.save(audit);
    }
}
