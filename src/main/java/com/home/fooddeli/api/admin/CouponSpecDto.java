package com.home.fooddeli.api.admin;

public record CouponSpecDto(
        String couponCode,
        Integer percentDiscount
) {
}
