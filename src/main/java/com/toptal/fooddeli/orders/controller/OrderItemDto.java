package com.toptal.fooddeli.orders.controller;

import com.toptal.fooddeli.orders.entity.Order;
import com.toptal.fooddeli.orders.entity.OrderItem;

public record OrderItemDto(
        Long mealId,
        Integer quantity
) {

    public static OrderItemDto fromEntity(OrderItem entity) {
        return new OrderItemDto(
                entity.getId(),
                entity.getQuantity()
        );
    }
}
