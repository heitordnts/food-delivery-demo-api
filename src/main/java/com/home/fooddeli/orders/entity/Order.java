package com.home.fooddeli.orders.entity;

import com.home.fooddeli.auth.entity.User;
import com.home.fooddeli.orders.constant.OrderStatus;
import com.home.fooddeli.restaurants.entity.Restaurant;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private User customer;

    @ManyToOne(optional=false)
    private Restaurant restaurant;

    @ManyToOne
    private Coupon coupon;

    @Column(nullable=false)
    private BigDecimal total;

    private BigDecimal tip;

    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PLACED;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> meals = new ArrayList<>();

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderStatusHistory> history = new ArrayList<>();

    public void addStatusHistory(OrderStatus newStatus) {
        OrderStatusHistory newRegistry = OrderStatusHistory.of(this, newStatus);
        this.history.add(newRegistry);
    }
}