package com.toptal.fooddeli.orders.service;

import com.toptal.fooddeli.api.orders.OrderItemDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


@Data
@Builder
public class CreateOrderCommand {
    @NotNull
    private Long actorID;

    @NotNull
    private Long restaurantId;

    private List<@NotNull OrderItemDto> orderItems;

    @Size(min = 5, max = 32)
    private String couponCode;

    @PositiveOrZero
    private BigDecimal tip;
}
