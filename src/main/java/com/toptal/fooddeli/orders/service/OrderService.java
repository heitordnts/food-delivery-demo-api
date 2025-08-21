package com.toptal.fooddeli.orders.service;

import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.auth.repository.UserRepository;
import com.toptal.fooddeli.orders.constant.OrderStatus;
import com.toptal.fooddeli.orders.entity.Coupon;
import com.toptal.fooddeli.orders.entity.Order;
import com.toptal.fooddeli.orders.entity.OrderStatusHistory;
import com.toptal.fooddeli.orders.repository.CouponRepository;
import com.toptal.fooddeli.orders.repository.OrderRepository;
import com.toptal.fooddeli.restaurants.entity.Meal;
import com.toptal.fooddeli.restaurants.entity.Restaurant;
import com.toptal.fooddeli.restaurants.repository.RestaurantRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final CouponRepository couponRepository;

    @Transactional
    public Order createOrder(Long customerId, Long restaurantId, List<Long> mealIds, String couponCode, BigDecimal tip) {
        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new EntityNotFoundException("Restaurant not found"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setRestaurant(restaurant);

        BigDecimal total = restaurant.getMeals().stream()
                .filter(meal -> mealIds.contains(meal.getId()))
                .map(Meal::getPrice)
                .reduce(BigDecimal::add)
                .orElseThrow();

        order.setTotal(total);

        if (couponCode != null) {
            Coupon coupon = couponRepository.findByCode(couponCode)
                    .orElseThrow(() -> new EntityNotFoundException("Coupon not found"));
            order.setCoupon(coupon);
            double discount = coupon.getPercentDiscount()/100.0;
            total = total.subtract(total.multiply(BigDecimal.valueOf(discount)));
            order.setTotal(total);
        }

        OrderStatusHistory firstStatusRecord = OrderStatusHistory.with(order);
        order.addStatusHistory(firstStatusRecord);

        return orderRepository.save(order);
    }

    @Transactional
    public Order updateStatus(Long orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));

        OrderStatus changeTo = OrderStatus.valueOf(newStatus);
        if(!order.getStatus().canTransitionTo(changeTo)){
            throw new IllegalArgumentException("Can't transition to this status");
        }

        order.setStatus(changeTo);

        OrderStatusHistory newStatusHistory = OrderStatusHistory.with(order);
        order.addStatusHistory(newStatusHistory);
        return orderRepository.save(order);
    }

    public List<Order> getOrdersForRestaurant(Long ownerId, Long restaurantId) {
       var result = orderRepository.findByRestaurantId(restaurantId);
       if(!result.isEmpty() && result.getFirst().getRestaurant().getOwnerId().equals(ownerId)){
           return result;
       }
       return new ArrayList<>();
    }

    public List<Order> getOrdersForCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
