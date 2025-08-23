package com.toptal.fooddeli.api.orders;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


@Data
public class CreateOrderInputDto {
    @NotNull
    private Long restaurantId;

    private List<@NotNull OrderItemDto> orderItems;

    @Size(min = 5, max = 32)
    private String couponCode;

    @PositiveOrZero
    private BigDecimal tip;
}
