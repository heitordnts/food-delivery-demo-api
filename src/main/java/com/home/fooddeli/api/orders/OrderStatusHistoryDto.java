package com.home.fooddeli.api.orders;

import com.home.fooddeli.orders.entity.OrderStatusHistory;

import java.time.LocalDateTime;

public record OrderStatusHistoryDto(
        String status,
        LocalDateTime createdAt,
        LocalDateTime finishedAt
) {

    public static OrderStatusHistoryDto fromEntity(OrderStatusHistory entity) {
        return new OrderStatusHistoryDto(
                entity.getStatus().name(),
                entity.getCreatedAt(),
                entity.getFinishedAt()
        );
    }
}
