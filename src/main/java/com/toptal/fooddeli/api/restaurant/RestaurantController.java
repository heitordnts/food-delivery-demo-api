package com.toptal.fooddeli.api.restaurant;


import com.toptal.fooddeli.restaurants.dto.MealDto;
import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.config.CustomUserDetails;
import com.toptal.fooddeli.restaurants.dto.RestaurantDto;
import com.toptal.fooddeli.restaurants.entity.Restaurant;
import com.toptal.fooddeli.restaurants.service.MealService;
import com.toptal.fooddeli.restaurants.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantService restaurantService;
    private final MealService mealService;

    public RestaurantController(RestaurantService rService, MealService mService) {
        restaurantService = rService;
        mealService = mService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER','CUSTOMER')")
    public List<RestaurantDto> getAllRestaurants(@AuthenticationPrincipal CustomUserDetails user) {
        if (user.getRole().name().equals("OWNER")) {
            return restaurantService.getRestaurantsByOwner(user.getId())
                    .stream()
                    .map(RestaurantDto::fromEntity)
                    .collect(Collectors.toList());
        }
        // Customers or Admins see all
        return restaurantService.getAllRestaurants()
                .stream()
                .map(RestaurantDto::fromEntity)
                .collect(Collectors.toList());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER')")
    public RestaurantDto createRestaurant(@Valid @RequestBody RestaurantDto dto,
                                          @AuthenticationPrincipal CustomUserDetails user) {

        dto.setOwnerId(user.getId());

        Restaurant saved = restaurantService.createRestaurant(dto);
        return RestaurantDto.fromEntity(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER')")
    public RestaurantDto updateRestaurant(@PathVariable Long id,
                                          @Valid @RequestBody RestaurantDto dto,
                                          @AuthenticationPrincipal User user) {
        Restaurant saved = restaurantService.updateRestaurant(dto);
        return RestaurantDto.fromEntity(saved);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER')")
    public void deleteRestaurant(@PathVariable Long id,
                                 @AuthenticationPrincipal CustomUserDetails user) {
        restaurantService.deleteRestaurant(id, user.getId());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER')")
    public RestaurantDto getRestaurant(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails user) {
        Restaurant restaurant = restaurantService.getRestaurantById(id);
        return RestaurantDto.fromEntity(restaurant);
    }

    @PostMapping("/{id}/meals")
    @PreAuthorize("hasAnyRole('OWNER')")
    public MealDto addMealsToRestaurant(@PathVariable Long id, @RequestBody MealDto dto, @AuthenticationPrincipal CustomUserDetails user) {
        Meal meal = mealService.createMeal(dto, user.getId());
        return MealDto.fromEntity(meal);
    }
}
