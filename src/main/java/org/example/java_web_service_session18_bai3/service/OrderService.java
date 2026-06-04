package org.example.java_web_service_session18_bai3.service;


import lombok.RequiredArgsConstructor;

import org.example.java_web_service_session18_bai3.entity.Order;
import org.example.java_web_service_session18_bai3.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(String username) {

        Order order = Order.builder()
                .username(username)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .build();

        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(String username) {
        return orderRepository.findByUsername(username);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay don"));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
