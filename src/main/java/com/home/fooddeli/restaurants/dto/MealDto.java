package com.home.fooddeli.restaurants.dto;

import com.home.fooddeli.restaurants.entity.Meal;

import java.math.BigDecimal;


public record MealDto(
        Long id,
        Long restaurantId,
        String name,
        String description,
        BigDecimal price
) {

    public static MealDto fromEntity(Meal entity) {
        return new MealDto(entity.getId(),
                entity.getRestaurantId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice());
    }
}
