package com.home.fooddeli.orders.repository;

import com.home.fooddeli.orders.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByRestaurantId(Long restaurantId);

    List<Order> findByCustomerId(Long restaurantId);
}

