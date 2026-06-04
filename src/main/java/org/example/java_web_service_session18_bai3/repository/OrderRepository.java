package org.example.java_web_service_session18_bai3.repository;

import org.example.java_web_service_session18_bai3.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUsername(String username);
}
