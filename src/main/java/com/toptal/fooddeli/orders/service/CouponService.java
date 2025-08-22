package com.toptal.fooddeli.orders.service;


import com.toptal.fooddeli.api.admin.CouponSpecDto;
import com.toptal.fooddeli.orders.entity.Coupon;
import com.toptal.fooddeli.orders.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CouponService {
    private final CouponRepository repository;
    public void createCoupon(CouponSpecDto couponDto) {
        Coupon newCoupon = Coupon.builder().code(couponDto.couponCode())
                        .active(true)
                        .expireAt(LocalDateTime.now().plusDays(1L))
                        .percentDiscount(couponDto.percentDiscount()).build();
       repository.save(newCoupon) ;
    }
}
