package com.toptal.fooddeli.orders.repository;

import com.toptal.fooddeli.orders.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByRestaurantId(Long restaurantId);

    List<Order> findByCustomerId(Long restaurantId);
}

