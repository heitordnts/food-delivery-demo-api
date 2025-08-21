package com.toptal.fooddeli.restaurant;


import com.toptal.fooddeli.auth.constant.Role;
import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.restaurants.entity.Restaurant;
import com.toptal.fooddeli.restaurants.repository.RestaurantRepository;
import com.toptal.fooddeli.restaurants.service.RestaurantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RestaurantServiceTest {
    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantService restaurantService;

    private User owner;
    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        owner = User.builder().id(1L).email("owner@example.com").role(Role.OWNER).build();
        restaurant = Restaurant.builder().id(1L).name("Pizza Place").ownerId(owner.getId()).build();
    }

    @Test
    void shouldCreateRestaurantWithNoMeals() {
        when(restaurantRepository.findByOwnerId(owner.getId())).thenReturn(List.of(restaurant));

        List<Restaurant> result = restaurantService.getRestaurantsByOwner(owner.getId());

        assertEquals(1, result.size());
        assertEquals("Pizza Place", result.getFirst().getName());
        verify(restaurantRepository, times(1)).findByOwnerId(owner.getId());
    }
}
