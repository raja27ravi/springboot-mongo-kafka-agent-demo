package com.example.demo.audit.repo;

import com.example.demo.audit.model.OrderAudit;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderAuditRepository extends MongoRepository<OrderAudit, String> {
}
