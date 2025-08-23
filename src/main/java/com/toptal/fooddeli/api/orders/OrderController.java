package com.toptal.fooddeli.api.orders;

import com.toptal.fooddeli.auth.constant.Role;
import com.toptal.fooddeli.orders.entity.Order;
import com.toptal.fooddeli.orders.service.CreateOrderCommand;
import com.toptal.fooddeli.orders.service.OrderService;
import com.toptal.fooddeli.config.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER')")
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody CreateOrderInputDto request,
                                                        @AuthenticationPrincipal CustomUserDetails user) {

        var cmd = CreateOrderCommand.builder()
                .actorID(user.getId())
                .restaurantId(request.getRestaurantId())
                .orderItems(request.getOrderItems())
                .tip(request.getTip())
                .couponCode(request.getCouponCode())
                .build();

        Order order = orderService.createOrder(cmd);

        return ResponseEntity.ok(OrderResponseDto.fromEntity(order));
    }

    @GetMapping("/{restaurantId}")
    public List<OrderResponseDto> getOrders(@AuthenticationPrincipal CustomUserDetails user, @PathVariable Long restaurantId) {
        if (user.getRole().equals(Role.CUSTOMER)) {
            List<Order> ordersForCustomer = orderService.getOrdersForCustomer(user.getId());
            return ordersForCustomer.stream().map(OrderResponseDto::fromEntity).toList();
        } else if (user.getRole().equals(Role.OWNER)) {
            List<Order> ordersForOwner = orderService.getOrdersForRestaurant(user.getId(), restaurantId);
            return ordersForOwner.stream().map(OrderResponseDto::fromEntity).toList();
        }
        return new ArrayList<>();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponseDto> updateStatus(
            @PathVariable Long id,
            @RequestBody String status) {
        Order order = orderService.updateStatus(id, status);
        return ResponseEntity.ok(OrderResponseDto.fromEntity(order));
    }
}