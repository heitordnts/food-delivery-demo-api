package com.toptal.fooddeli.orders.entity;

import com.toptal.fooddeli.orders.constant.OrderStatus;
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

    public static OrderStatusHistory with(Order relatedOrder){
        return OrderStatusHistory.builder()
                .order(relatedOrder)
                .createdAt(LocalDateTime.now())
                .finishedAt(null)
                .status(relatedOrder.getStatus())
                .build();
    }
}
