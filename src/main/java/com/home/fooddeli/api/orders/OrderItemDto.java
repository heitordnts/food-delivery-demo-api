package com.home.fooddeli.api.orders;

import com.home.fooddeli.orders.entity.OrderItem;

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
