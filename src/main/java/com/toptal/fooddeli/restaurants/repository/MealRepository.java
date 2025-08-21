package com.toptal.fooddeli.restaurants.repository;

import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal, Long> {
    List<Meal> findByRestaurantId(Long restaurantId);
}