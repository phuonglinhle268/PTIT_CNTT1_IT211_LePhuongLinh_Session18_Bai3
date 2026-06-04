package org.example.java_web_service_session18_bai3.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import org.example.java_web_service_session18_bai3.entity.*;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;

    private Integer quantity;

    private BigDecimal priceBuy;
}
