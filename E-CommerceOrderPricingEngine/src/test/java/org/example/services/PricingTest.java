package org.example.services;

import org.example.exceptions.EmptyOrderException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PricingTest {

    private final PricingService service = new PricingService();

    @Test
    void validOrderWithElectronicsAndBooks() {
        List<PricingService.OrderItem> items = Arrays.asList(
                new PricingService.OrderItem(1000, 1, PricingService.Category.ELECTRONICS),
                new PricingService.OrderItem(500, 2, PricingService.Category.BOOKS)
        );
        BigDecimal result = service.calculateFinalAmount(items, false, false, null);
        Assertions.assertEquals(2180.0, result.doubleValue(), 0.01);
    }

    @Test
    void premiumAndCouponCombined() {
        List<PricingService.OrderItem> items = Arrays.asList(
                new PricingService.OrderItem(2000, 1, PricingService.Category.ELECTRONICS)
        );
        BigDecimal result = service.calculateFinalAmount(items, true, false, "FLAT200");
        Assertions.assertEquals(1924.0, result.doubleValue(), 0.01);
    }

    @Test
    void couponInvalidBecauseTotalLessThan1000() {
        List<PricingService.OrderItem> items = Arrays.asList(
                new PricingService.OrderItem(400, 1, PricingService.Category.BOOKS)
        );
        BigDecimal result = service.calculateFinalAmount(items, false, false, "FLAT200");
        Assertions.assertEquals(400.0, result.doubleValue(), 0.01);
    }

    @Test
    void edgeCaseDiscountMakesTotalNegative() {
        List<PricingService.OrderItem> items = Arrays.asList(
                new PricingService.OrderItem(10, 1, PricingService.Category.BOOKS)
        );
        BigDecimal result = service.calculateFinalAmount(items, true, false, "FLAT200");
        Assertions.assertTrue(result.compareTo(BigDecimal.ZERO) >= 0);
    }

    @Test
    void zeroItemsThrowsException() {
        Assertions.assertThrows(EmptyOrderException.class, () ->
                service.calculateFinalAmount(Collections.emptyList(), false, false, null));
    }

    @ParameterizedTest
    @EnumSource(PricingService.Category.class)
    void parameterizedTaxCategories(PricingService.Category category) {
        List<PricingService.OrderItem> items = Arrays.asList(
                new PricingService.OrderItem(100, 1, category)
        );
        BigDecimal result = service.calculateFinalAmount(items, false, false, null);

        if (category == PricingService.Category.ELECTRONICS) {
            Assertions.assertEquals(118.0, result.doubleValue(), 0.01);
        } else if (category == PricingService.Category.BOOKS) {
            Assertions.assertEquals(100.0, result.doubleValue(), 0.01);
        }
    }
}