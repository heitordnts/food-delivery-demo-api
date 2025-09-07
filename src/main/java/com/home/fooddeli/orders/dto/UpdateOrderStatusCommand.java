package com.home.fooddeli.orders.dto;

import com.home.fooddeli.orders.constant.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateOrderStatusCommand {
    @NotNull
    private Long actorID;

    @NotNull
    private Long orderId;

    @NotNull
    private OrderStatus newStatus;
}
