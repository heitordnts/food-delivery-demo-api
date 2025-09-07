package com.home.fooddeli.api.orders;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusInputDto(
        @NotNull @NotBlank String newOrderStatus
        ) {
}
