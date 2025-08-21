package com.toptal.fooddeli.restaurants.service;

import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.restaurants.dto.MealDto;
import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.entity.Restaurant;
import com.toptal.fooddeli.restaurants.repository.MealRepository;
import com.toptal.fooddeli.restaurants.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MealService {

    private final MealRepository mealRepository;
    private final RestaurantRepository restaurantRepository;

    public Meal createMeal(MealDto dto) {
        Restaurant restaurant = restaurantRepository.findById(dto.restaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        var newMeal = Meal.builder().name(dto.name())
                .restaurantId(dto.restaurantId())
                .description(dto.description())
                .price(dto.price())
                .build();

        return mealRepository.save(newMeal);
    }

    public Meal updateMeal(MealDto dto) {
        Meal meal = mealRepository.findById(dto.id())
                .orElseThrow(() -> new IllegalArgumentException("Meal not found"));

        meal.setName(dto.name());
        meal.setDescription(dto.description());
        meal.setPrice(dto.price());

        return mealRepository.save(meal);
    }

    public void deleteMeal(Long mealId) {
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new IllegalArgumentException("Meal not found"));
        mealRepository.delete(meal);
    }

    public List<Meal> getMealsByRestaurant(Long restaurantId) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        return mealRepository.findByRestaurantId(restaurant.getId());
    }
}