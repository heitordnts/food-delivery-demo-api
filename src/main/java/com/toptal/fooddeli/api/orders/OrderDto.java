package com.toptal.fooddeli.api.orders;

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
