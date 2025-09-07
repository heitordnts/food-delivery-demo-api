package com.home.fooddeli.orders.service;


import com.home.fooddeli.auth.constant.Role;
import com.home.fooddeli.auth.entity.User;
import com.home.fooddeli.orders.constant.OrderStatus;
import com.home.fooddeli.orders.entity.Order;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.Set;

@Component
public class OrderStatusTransitionValidator {

   record Triple (
      OrderStatus from,
      OrderStatus to,
      Set<Role> role
   ){}


   private static final Set<Triple> LUT = Set.of(
           new Triple(OrderStatus.PLACED, OrderStatus.PROCESSING,Set.of(Role.OWNER)),
           new Triple(OrderStatus.PLACED, OrderStatus.CANCELED,Set.of(Role.CUSTOMER,Role.OWNER)),
           new Triple(OrderStatus.PROCESSING, OrderStatus.IN_ROUTE,Set.of(Role.OWNER)),
           new Triple(OrderStatus.IN_ROUTE, OrderStatus.DELIVERED,Set.of(Role.OWNER)),
           new Triple(OrderStatus.DELIVERED, OrderStatus.RECEIVED,Set.of(Role.CUSTOMER))
   );
    public static boolean validate(User user, Order order, @NotNull OrderStatus newStatus) {
        if(!LUT.contains(new Triple(order.getStatus(),newStatus, Set.of(user.getRole())))){
           return false;
        }
        if(user.getRole() == Role.OWNER && !Objects.equals(user.getId(), order.getRestaurant().getOwnerId())){
            return false;
        }
        return user.getRole() != Role.CUSTOMER || Objects.equals(user, order.getCustomer());
    }
}
