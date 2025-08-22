package com.toptal.fooddeli.api.admin;

public record CouponSpecDto(
        String couponCode,
        Integer percentDiscount
) {
}
