package com.home.fooddeli.orders.entity;

import com.home.fooddeli.orders.constant.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "order_status_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class OrderStatusHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime finishedAt;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    public static OrderStatusHistory of(Order relatedOrder, OrderStatus newStatus){
        return OrderStatusHistory.builder()
                .order(relatedOrder)
                .createdAt(LocalDateTime.now())
                .finishedAt(null)
                .status(newStatus)
                .build();
    }
}
