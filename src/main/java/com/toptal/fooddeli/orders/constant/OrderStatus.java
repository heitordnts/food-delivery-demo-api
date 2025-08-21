package com.toptal.fooddeli.orders.constant;

public enum OrderStatus {
    PLACED, CANCELED, PROCESSING, IN_ROUTE, DELIVERED, RECEIVED;

    public boolean canTransitionTo(OrderStatus next) {
        return switch (this) {
            case PLACED -> next == PROCESSING || next == CANCELED;
            case PROCESSING -> next == IN_ROUTE;
            case IN_ROUTE -> next == DELIVERED;
            case DELIVERED, CANCELED, RECEIVED -> false;
        };
    }
}
