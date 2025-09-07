package com.home.fooddeli.restaurants.dto;

import com.home.fooddeli.restaurants.entity.Meal;
import com.home.fooddeli.restaurants.entity.Restaurant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantDto {
    Long id;
    Long ownerId;
    String name;
    String description;
    List<Meal> meals;

    public static RestaurantDto fromEntity(Restaurant entity) {
        return new RestaurantDto(entity.getId(),
                entity.getOwnerId(),
                entity.getName(),
                entity.getDescription(),
                entity.getMeals());
    }
}
