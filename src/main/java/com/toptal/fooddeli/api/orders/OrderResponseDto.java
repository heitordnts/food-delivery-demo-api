package com.toptal.fooddeli.api.orders;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.toptal.fooddeli.orders.entity.Order;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record OrderResponseDto(
        Long id,
        Long userId,
        Long restaurantId,
        List<OrderItemDto> meals,
        List<OrderStatusHistoryDto> history,
        BigDecimal totalPrice,
        String status
) {

    public static OrderResponseDto fromEntity(Order entity) {
        var meals = entity.getMeals().stream().map(OrderItemDto::fromEntity).toList();
        var history = entity.getHistory().stream().map(OrderStatusHistoryDto::fromEntity).toList();
        return new OrderResponseDto(
                entity.getId(),
                entity.getCustomer().getId(),
                entity.getRestaurant().getId(),
                meals,
                history,
                entity.getTotal(),
                entity.getStatus().name()
        );
    }
}