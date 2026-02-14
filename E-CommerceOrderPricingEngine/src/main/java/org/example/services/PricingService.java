package org.example.services;

import org.example.exceptions.EmptyOrderException;
import java.math.BigDecimal;
import java.util.List;

public class PricingService {

    private static final BigDecimal TAX_ELECTRONICS = new BigDecimal("0.18");
    private static final BigDecimal DISCOUNT_PREMIUM = new BigDecimal("0.10");
    private static final BigDecimal COUPON_FLAT200 = new BigDecimal("200");
    private static final BigDecimal THRESHOLD_COUPON = new BigDecimal("1000");

    public enum Category {
        ELECTRONICS,
        BOOKS
    }

    public static class OrderItem {
        private BigDecimal price;
        private int quantity;
        private Category category;

        public OrderItem(double price, int quantity, Category category) {
            this.price = BigDecimal.valueOf(price);
            this.quantity = quantity;
            this.category = category;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public int getQuantity() {
            return quantity;
        }

        public Category getCategory() {
            return category;
        }
    }

    public BigDecimal calculateFinalAmount(List<OrderItem> items, boolean isPremium, boolean isFirstTimeUser, String coupon) {
        if (items == null || items.isEmpty()) {
            throw new EmptyOrderException("Order has zero items");
        }

        BigDecimal total = BigDecimal.ZERO;

        // Step 1: Base total with category-specific tax
        for (OrderItem item : items) {
            BigDecimal itemTotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            if (item.getCategory() == Category.ELECTRONICS) {
                itemTotal = itemTotal.add(itemTotal.multiply(TAX_ELECTRONICS));
            }
            total = total.add(itemTotal);
        }

        // Step 2: Membership discount
        if (isPremium) {
            total = total.subtract(total.multiply(DISCOUNT_PREMIUM));
        }

        // Step 3: Coupon application
        if ("FLAT200".equalsIgnoreCase(coupon) && total.compareTo(THRESHOLD_COUPON) > 0) {
            total = total.subtract(COUPON_FLAT200);
        }

        // Step 4: Ensure non-negative
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }

        return total;
    }
}