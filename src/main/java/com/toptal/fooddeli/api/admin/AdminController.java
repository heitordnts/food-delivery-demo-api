package com.toptal.fooddeli.api.admin;

import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.auth.service.AuthService;
import com.toptal.fooddeli.auth.service.UserService;
import com.toptal.fooddeli.orders.service.CouponService;
import com.toptal.fooddeli.restaurants.dto.MealDto;
import com.toptal.fooddeli.restaurants.dto.RestaurantDto;
import com.toptal.fooddeli.restaurants.service.MealService;
import com.toptal.fooddeli.restaurants.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final AuthService authService;
    private final RestaurantService restaurantService;
    private final MealService mealService;
    private final CouponService couponService;

    // ========== USERS ==========

    @GetMapping("/users")
    public List<UserDto> getAllUsers() {
        return userService.findAll().stream().map(UserDto::fromEntity).toList();
    }

    @GetMapping("/users/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return UserDto.fromEntity(userService.findById(id));
    }

    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserDto userToCreate) {
        User user = userService.createUser(userToCreate);
        return UserDto.fromEntity(user);
    }

    @PutMapping("/users/{id}")
    public UserDto updateUser(@PathVariable Long id, @RequestBody UserDto updatedUser) {
        User user = userService.updateUser(id, updatedUser);
        return UserDto.fromEntity(user);
    }

    @PatchMapping("/users/{id}/block")
    public void blockUser(@PathVariable Long id, @RequestBody BlockUserRequest request) {
        userService.setBlocked(id, request.blocked());
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // ========== RESTAURANTS ==========

    @GetMapping("/restaurants")
    public List<RestaurantDto> getAllRestaurants() {
        return restaurantService.findAll().stream().map(RestaurantDto::fromEntity).toList();
    }

    @GetMapping("/restaurants/{id}")
    public RestaurantDto getRestaurant(@PathVariable Long id) {
        return RestaurantDto.fromEntity(restaurantService.getRestaurantById(id));
    }

    @PostMapping("/restaurants")
    public RestaurantDto createRestaurant(@RequestBody RestaurantDto dto) {
        return RestaurantDto.fromEntity(restaurantService.createRestaurant(dto));
    }

    @PutMapping("/restaurants/{id}")
    public RestaurantDto updateRestaurant(@PathVariable Long id, @RequestBody RestaurantDto dto) {
        return RestaurantDto.fromEntity(restaurantService.updateRestaurant(dto));
    }

    @DeleteMapping("/restaurants/{id}")
    public void deleteRestaurant(@PathVariable Long id) {
        restaurantService.deleteRestaurantAsAdmin(id);
    }

    // ========== MEALS ==========

    @GetMapping("/meals")
    public List<MealDto> getAllMeals() {
        return mealService.getAll().stream().map(MealDto::fromEntity).toList();
    }

    @GetMapping("/meals/{id}")
    public MealDto getMeal(@PathVariable Long id) {
        return MealDto.fromEntity(mealService.getById(id));
    }

    @PostMapping("/meals")
    public MealDto createMeal(@RequestBody MealDto dto) {
        return MealDto.fromEntity(mealService.createMealAsAdmin(dto));
    }

    @PutMapping("/meals/{id}")
    public MealDto updateMeal(@PathVariable Long id, @RequestBody MealDto dto) {
        var agent = authService.getAuthenticatedUser();
        return MealDto.fromEntity(mealService.updateMeal(id,dto,agent));
    }

    @DeleteMapping("/meals/{id}")
    public void deleteMeal(@PathVariable Long id) {
        var agent = authService.getAuthenticatedUser();
        mealService.deleteMeal(id,agent);
    }

    @PostMapping("/coupon")
    public void createCoupon(@RequestBody CouponSpecDto couponDto) {
        couponService.createCoupon(couponDto);
    }
}
