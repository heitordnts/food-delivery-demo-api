package com.toptal.fooddeli.restaurants.service;

import com.toptal.fooddeli.auth.constant.Role;
import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.auth.service.UserService;
import com.toptal.fooddeli.restaurants.dto.MealDto;
import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.entity.Restaurant;
import com.toptal.fooddeli.restaurants.repository.MealRepository;
import com.toptal.fooddeli.restaurants.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class MealService {

    private final MealRepository mealRepository;
    private final RestaurantRepository restaurantRepository;
    private final UserService userService;

    public Meal createMeal(MealDto dto, Long creatorId) {
        Restaurant restaurant = restaurantRepository.findById(dto.restaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        if(!Objects.equals(creatorId, restaurant.getOwnerId())) {
            throw new IllegalArgumentException("The creator of the meal doesn't own the restaurant");
        }

        var newMeal = Meal.builder().name(dto.name())
                .restaurantId(dto.restaurantId())
                .description(dto.description())
                .price(dto.price())
                .build();

        return mealRepository.save(newMeal);
    }

    public Meal createMealAsAdmin(MealDto dto) {
        Restaurant restaurant = restaurantRepository.findById(dto.restaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        var newMeal = Meal.builder().name(dto.name())
                .restaurantId(dto.restaurantId())
                .description(dto.description())
                .price(dto.price())
                .build();

        return mealRepository.save(newMeal);
    }

    public Meal updateMeal(Long id, MealDto dto, User agent) {
        Meal meal = mealRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Meal not found"));

        var restaurant =  restaurantRepository.findById(dto.restaurantId()).orElseThrow();

        if(!Objects.equals(agent.getId(), restaurant.getOwnerId()) || !agent.getRole().equals(Role.ADMIN)) {
            throw new IllegalArgumentException("The agent doesn't own the restaurant");
        }

        meal.setName(dto.name());
        meal.setDescription(dto.description());
        meal.setPrice(dto.price());

        return mealRepository.save(meal);
    }

    public void deleteMeal(Long mealId, User agent) {
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new IllegalArgumentException("Meal not found"));
        Restaurant restaurant = restaurantRepository.findById(meal.getRestaurantId()).orElseThrow();

        if(!Objects.equals(agent.getId(), restaurant.getOwnerId())
                || !agent.getRole().equals(Role.ADMIN)) {
            throw new IllegalArgumentException("The agent doesn't own the restaurant");
        }

        mealRepository.delete(meal);
    }

    public List<Meal> getMealsByRestaurant(Long restaurantId) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        return mealRepository.findByRestaurantId(restaurant.getId());
    }

    public List<Meal> getAll(){
        return mealRepository.findAll();
    }

    public Meal getById(Long id) {
        return mealRepository.findById(id).orElseThrow();
    }

}