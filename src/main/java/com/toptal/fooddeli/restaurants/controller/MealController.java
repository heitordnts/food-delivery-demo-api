package com.toptal.fooddeli.restaurants.controller;

import com.toptal.fooddeli.restaurants.dto.MealDto;
import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.service.MealService;
import com.toptal.fooddeli.util.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/meals")
public class MealController {
    private final MealService mealService;


    // -------------------- UPDATE MEAL --------------------
    @PutMapping("/meals/{mealId}")
    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    public MealDto updateMeal(@PathVariable Long mealId,
                              @Valid @RequestBody MealDto dto,
                              @AuthenticationPrincipal CustomUserDetails user) {
        //certify if restaunt is owned by user

        Meal saved = mealService.updateMeal(dto);
        return MealDto.fromEntity(saved);
    }

    // -------------------- DELETE MEAL --------------------
    @DeleteMapping("/meals/{mealId}")
    @PreAuthorize("hasAnyRole('RESTAURANT_OWNER','ADMIN')")
    public void deleteMeal(@PathVariable Long mealId,
                           @AuthenticationPrincipal CustomUserDetails user) {
        mealService.deleteMeal(mealId);
    }
}
