package com.toptal.fooddeli.orders.controller;

import com.toptal.fooddeli.orders.entity.OrderItem;
import com.toptal.fooddeli.orders.entity.OrderStatusHistory;

import java.time.LocalDateTime;

public record OrderStatusHistoryDto(
        String status,
        LocalDateTime updatedAt
) {

    public static OrderStatusHistoryDto fromEntity(OrderStatusHistory entity) {
        return new OrderStatusHistoryDto(
                entity.getStatus().name(),
                entity.getUpdatedAt()
        );
    }
}
