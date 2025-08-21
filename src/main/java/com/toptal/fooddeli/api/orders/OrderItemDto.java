package com.toptal.fooddeli.api.orders;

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
