package com.toptal.fooddeli.orders.controller;

import java.math.BigDecimal;
import java.util.List;

public record OrderDto(
        Long userId,
        Long restaurantId,
        List<OrderItemDto> items,
        String coupomCode,
        BigDecimal tip
) {

}
