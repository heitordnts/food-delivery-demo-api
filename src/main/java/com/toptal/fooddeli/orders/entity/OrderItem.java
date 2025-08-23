package com.toptal.fooddeli.orders.entity;

import com.toptal.fooddeli.restaurants.entity.Meal;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_item")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @OneToOne
    private Meal meal;

    private Integer quantity;

    private BigDecimal price;

    public static OrderItem of(Long id, Meal meal, Integer quantity) {
       return OrderItem.builder().id(id).meal(meal).quantity(quantity).build();
    }
    public static OrderItem of(Order order, Meal meal, Integer quantity) {
        return OrderItem.builder().order(order).meal(meal).quantity(quantity).price(meal.getPrice()).build();
    }
}
