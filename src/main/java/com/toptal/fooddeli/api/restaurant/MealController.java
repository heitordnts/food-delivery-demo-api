package com.toptal.fooddeli.api.restaurant;

import com.toptal.fooddeli.restaurants.dto.MealDto;
import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.service.MealService;
import com.toptal.fooddeli.config.CustomUserDetails;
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

    @PutMapping("/meals/{mealId}")
    @PreAuthorize("hasAnyRole('OWNER')")
    public MealDto updateMeal(@PathVariable Long mealId,
                              @Valid @RequestBody MealDto dto,
                              @AuthenticationPrincipal CustomUserDetails user) {

        Meal saved = mealService.updateMeal(mealId, dto, user.getUser());
        return MealDto.fromEntity(saved);
    }
    @DeleteMapping("/meals/{mealId}")
    @PreAuthorize("hasAnyRole('OWNER')")
    public void deleteMeal(@PathVariable Long mealId,
                           @AuthenticationPrincipal CustomUserDetails user) {
        mealService.deleteMeal(mealId,user.getUser());
    }
}
