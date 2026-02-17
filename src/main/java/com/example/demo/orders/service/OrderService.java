package com.example.demo.orders.service;

import com.example.demo.events.OrderEvent;
import com.example.demo.events.OrderEventType;
import com.example.demo.kafka.OrderEventPublisher;
import com.example.demo.orders.model.Order;
import com.example.demo.orders.repo.OrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventPublisher publisher;
    private final ObjectMapper objectMapper;

    public OrderService(OrderRepository orderRepository, OrderEventPublisher publisher, ObjectMapper objectMapper) {
        this.orderRepository = orderRepository;
        this.publisher = publisher;
        this.objectMapper = objectMapper;
    }

    public List<Order> list() {
        return orderRepository.findAll();
    }

    public Optional<Order> get(String id) {
        return orderRepository.findById(id);
    }

    public Order create(Order order) {
        order.setId(null);
        order.setCreatedAt(Instant.now());
        order.setUpdatedAt(Instant.now());
        Order saved = orderRepository.save(order);
        publishEvent(OrderEventType.ORDER_CREATED, saved);
        return saved;
    }

    public Optional<Order> update(String id, Order patch) {
        return orderRepository.findById(id).map(existing -> {
            if (patch.getCustomerId() != null && !patch.getCustomerId().isBlank()) {
                existing.setCustomerId(patch.getCustomerId());
            }
            if (patch.getItems() != null && !patch.getItems().isEmpty()) {
                existing.setItems(patch.getItems());
            }
            if (patch.getStatus() != null) {
                existing.setStatus(patch.getStatus());
            }
            existing.setUpdatedAt(Instant.now());
            Order saved = orderRepository.save(existing);
            publishEvent(OrderEventType.ORDER_UPDATED, saved);
            return saved;
        });
    }

    public boolean delete(String id) {
        return orderRepository.findById(id).map(existing -> {
            orderRepository.deleteById(id);
            publishEvent(OrderEventType.ORDER_DELETED, existing);
            return true;
        }).orElse(false);
    }

    private void publishEvent(OrderEventType type, Order order) {
        try {
            String payloadJson = objectMapper.writeValueAsString(order);
            OrderEvent event = new OrderEvent(
                    UUID.randomUUID().toString(),
                    type,
                    order.getId(),
                    payloadJson,
                    Instant.now()
            );
            publisher.publish(event);
        } catch (Exception e) {
            // For learning: bubble up (so you see it in logs and tests)
            throw new RuntimeException("Failed to publish order event", e);
        }
    }
}
