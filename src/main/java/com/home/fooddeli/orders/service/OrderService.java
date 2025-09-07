package com.home.fooddeli.orders.service;

import com.home.fooddeli.api.orders.OrderItemDto;
import com.home.fooddeli.auth.constant.Role;
import com.home.fooddeli.auth.entity.User;
import com.home.fooddeli.auth.repository.UserRepository;
import com.home.fooddeli.orders.constant.OrderStatus;
import com.home.fooddeli.orders.dto.CreateOrderCommand;
import com.home.fooddeli.orders.dto.UpdateOrderStatusCommand;
import com.home.fooddeli.orders.entity.Coupon;
import com.home.fooddeli.orders.entity.Order;
import com.home.fooddeli.orders.entity.OrderItem;
import com.home.fooddeli.shared.exception.UnauthorizedActionException;
import com.home.fooddeli.orders.repository.CouponRepository;
import com.home.fooddeli.orders.repository.OrderRepository;
import com.home.fooddeli.restaurants.entity.Meal;
import com.home.fooddeli.restaurants.entity.Restaurant;
import com.home.fooddeli.restaurants.repository.RestaurantRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final CouponRepository couponRepository;
    private final OrderPriceCalculator orderPriceCalculator;

    @Transactional
    public Order createOrder(@NotNull CreateOrderCommand dto) {
        User user = userRepository.findById(dto.getActorID())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new UnauthorizedActionException("Only customers can place orders");
        }
        Restaurant restaurant = restaurantRepository.findById(dto.getRestaurantId())
                .orElseThrow(() -> new EntityNotFoundException("Restaurant not found"));

        Map<Long, Meal> restaurantMeals = restaurant.getMeals().stream()
                .collect(Collectors.toMap(Meal::getId, Function.identity()));

        Order order = new Order();

        List<OrderItem> items = new ArrayList<>();
        for (OrderItemDto itemDto : dto.getOrderItems()) {
            Meal meal = restaurantMeals.get(itemDto.mealId());
            if (meal == null) {
                log.warn("Skipping invalid meal ID {} for restaurant {}", itemDto.mealId(), restaurant.getId());
                continue;
            }
            if (itemDto.quantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive for meal ID " + itemDto.mealId());
            }
            items.add(OrderItem.of(order,meal, itemDto.quantity()));
        }

        if (items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one valid meal");
        }

        order.setCustomer(user);
        order.setRestaurant(restaurant);
        order.getMeals().addAll(items);

        Coupon coupon = null;
        if (dto.getCouponCode() != null) {
            var OptCoupon = couponRepository.findByCode(dto.getCouponCode());
            if (OptCoupon.isPresent()) {
                var value = OptCoupon.get();
                order.setCoupon(value);
                coupon = value;
            }
        }

        order.setTip(dto.getTip());
        order.setTotal(orderPriceCalculator.calculateTotal(items, coupon, dto.getTip()));

        order.addStatusHistory(OrderStatus.PLACED);

        return orderRepository.save(order);
    }

    @Transactional
    public Order updateStatus(@NotNull UpdateOrderStatusCommand command) {
        Order order = orderRepository.findById(command.getOrderId())
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));

        User user = userRepository.findById(command.getActorID())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        if(!OrderStatusTransitionValidator.validate(user, order, command.getNewStatus())){
            throw new UnauthorizedActionException("Invalid transition");
        }

        order.getHistory().getLast().setFinishedAt(LocalDateTime.now());

        order.setStatus(command.getNewStatus());
        order.addStatusHistory(command.getNewStatus());

        return orderRepository.save(order);
    }

    public List<Order> getOrdersForRestaurant(Long ownerId, Long restaurantId) {
        var result = orderRepository.findByRestaurantId(restaurantId);
        if (!result.isEmpty() && result.getFirst().getRestaurant().getOwnerId().equals(ownerId)) {
            return result;
        }
        return new ArrayList<>();
    }

    public List<Order> getOrdersForCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
