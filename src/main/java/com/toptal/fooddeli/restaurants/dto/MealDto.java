package com.toptal.fooddeli.restaurants.dto;

import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.entity.Restaurant;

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
