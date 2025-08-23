package com.toptal.fooddeli.orders.service;

import com.toptal.fooddeli.orders.entity.Coupon;
import com.toptal.fooddeli.orders.entity.OrderItem;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Component
public class OrderPriceCalculator {

    public BigDecimal calculateTotal(List<OrderItem> items, @Nullable Coupon coupon, @Nullable BigDecimal tip) {
        BigDecimal subtotal = items.stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal total = subtotal;
        if (coupon != null) {
            BigDecimal discountRate = BigDecimal.valueOf(coupon.getPercentDiscount())
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            total = total.subtract(total.multiply(discountRate));
        }

        // 3. Add tip
        if (tip != null && tip.compareTo(BigDecimal.ZERO) > 0) {
            total = total.add(tip);
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }

}