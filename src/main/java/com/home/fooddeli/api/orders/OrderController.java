package com.home.fooddeli.api.orders;

import com.home.fooddeli.auth.constant.Role;
import com.home.fooddeli.orders.constant.OrderStatus;
import com.home.fooddeli.orders.dto.UpdateOrderStatusCommand;
import com.home.fooddeli.orders.entity.Order;
import com.home.fooddeli.orders.dto.CreateOrderCommand;
import com.home.fooddeli.orders.service.OrderService;
import com.home.fooddeli.config.CustomUserDetails;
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
    @PreAuthorize("hasAnyRole('OWNER')")
    public List<OrderResponseDto> getOrdersForOwner(@AuthenticationPrincipal CustomUserDetails user, @PathVariable Long restaurantId) {
        List<Order> result = new ArrayList<>();
        //TODO: this verification should be in the service/aplication layer
        if (user.getRole().equals(Role.OWNER)) {
            result = orderService.getOrdersForRestaurant(user.getId(), restaurantId);
        }
        return result.stream().map(OrderResponseDto::fromEntity).toList();
    }

    @GetMapping()
    @PreAuthorize("hasAnyRole('CUSTOMER')")
    public List<OrderResponseDto> getOrdersForCustomer(@AuthenticationPrincipal CustomUserDetails user) {
        List<Order> result = new ArrayList<>();
        //TODO: this verification should be in the service/aplication layer
        if (user.getRole().equals(Role.CUSTOMER)) {
            result = orderService.getOrdersForCustomer(user.getId());
        }
        return result.stream().map(OrderResponseDto::fromEntity).toList();
    }

    @PatchMapping("/{orderId}/status")
    public ResponseEntity<OrderResponseDto> updateStatus(
            @PathVariable Long orderId,
            @RequestBody UpdateStatusInputDto inputDTO,
            @AuthenticationPrincipal CustomUserDetails user) {

        var cmd = UpdateOrderStatusCommand.builder()
                .actorID(user.getId())
                .orderId(orderId)
                .newStatus(OrderStatus.valueOf(inputDTO.newOrderStatus()))
                .build();

        Order order = orderService.updateStatus(cmd);
        return ResponseEntity.ok(OrderResponseDto.fromEntity(order));
    }
}