package org.example.java_web_service_session18_bai3.repository;

import org.example.java_web_service_session18_bai3.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
