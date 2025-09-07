package com.home.fooddeli.restaurants.service;

import com.home.fooddeli.restaurants.dto.RestaurantDto;
import com.home.fooddeli.restaurants.entity.Restaurant;
import com.home.fooddeli.restaurants.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public Restaurant createRestaurant(RestaurantDto dto) {
        var newRestaurant = Restaurant.builder().ownerId(dto.getOwnerId())
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        return restaurantRepository.save(newRestaurant);
    }

    public Restaurant updateRestaurant(RestaurantDto updatedRestaurant) {
        Restaurant restaurant = restaurantRepository.findById(updatedRestaurant.getId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        if (!restaurant.getOwnerId().equals(updatedRestaurant.getOwnerId())) {
            throw new SecurityException("You are not the owner of this restaurant");
        }

        restaurant.setName(updatedRestaurant.getName());
        restaurant.setDescription(updatedRestaurant.getDescription());

        return restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(Long id, Long ownerId) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new SecurityException("You are not the owner of this restaurant");
        }

        restaurantRepository.delete(restaurant);
    }

    public void deleteRestaurantAsAdmin(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        restaurantRepository.delete(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
    }

    public List<Restaurant> getRestaurantsByOwner(Long ownerId){
       return restaurantRepository.findByOwnerId(ownerId);
    }

    public List<Restaurant> findAll() {
        return restaurantRepository.findAll();
    }
}