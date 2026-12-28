package com.example.qa.mobile;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CatalogTest extends BaseTest {

    private static final int PRODUCT_COUNT = 24;
    private static final String GREEN_BACKPACK = "Sauce Labs Backpack (green)";

    // Test case: MOB-CATALOG-01
    @Test
    void productsCanBeSortedByName() {
        List<String> byDefault = new ArrayList<>(productsPage.allProducts().keySet());
        byte[] ascendingIcon = productsPage.sortIconImage();

        productsPage.sortBy("nameDesCL");
        List<String> descending = new ArrayList<>(productsPage.allProducts().keySet());

        assertEquals(PRODUCT_COUNT, byDefault.size(), "Products in the catalog");
        assertEquals(byDefault.stream().sorted().toList(), byDefault, "Default order should be A to Z");
        assertEquals(byDefault.stream().sorted(Comparator.reverseOrder()).toList(), descending,
                "Order should be Z to A with no product missing");
        assertFalse(Arrays.equals(ascendingIcon, productsPage.sortIconImage()), "Sort icon should change");
    }

    // Test case: MOB-CATALOG-02
    @Test
    void productsCanBeSortedByPrice() {
        productsPage.sortBy("priceAscCL");
        List<BigDecimal> ascending = prices(productsPage.allProducts());
        productsPage.sortBy("priceDesCL");
        List<BigDecimal> descending = prices(productsPage.allProducts());

        assertEquals(ascending.stream().sorted().toList(), ascending);
        assertEquals(descending.stream().sorted(Comparator.reverseOrder()).toList(), descending);
        assertEquals(new BigDecimal("7.99"), ascending.get(0));
        assertEquals(new BigDecimal("49.99"), ascending.get(PRODUCT_COUNT - 1));
        assertEquals(new BigDecimal("49.99"), descending.get(0));
        assertEquals(new BigDecimal("7.99"), descending.get(PRODUCT_COUNT - 1));
    }

    // Test case: MOB-CATALOG-03
    @Test
    @Disabled("Known bug BUG-010: app crashes when \"Sauce Labs Backpack (green)\" is opened")
    void productDetailsCanBeOpened() {
        checkDetails(BACKPACK);
        restartApp();
        checkDetails(GREEN_BACKPACK);
    }

    // Test case: MOB-CATALOG-04
    @Test
    void selectedColorAndQuantityAreAddedToCart() {
        productsPage.open(BACKPACK);
        productPage.waitUntilLoaded(BACKPACK);
        productPage.decreaseQuantity();
        productPage.waitForQuantity("0");
        assertFalse(productPage.isAddToCartEnabled(), "Add to cart should be disabled at quantity 0");

        productPage.increaseQuantity();
        productPage.increaseQuantity();
        productPage.waitForQuantity("2");
        productPage.selectColor("Blue");
        productPage.waitForSelectedColor("Blue");
        productPage.addToCart();
        productPage.waitForCartBadge("2");
        productPage.openCart();
        cartPage.waitUntilLoaded();

        assertEquals(List.of(BACKPACK), cartPage.visibleItemNames());
        assertEquals("2", cartPage.quantity());
        assertEquals("$ 59.98", cartPage.totalPrice());
        Color color = cartPage.itemColor();
        assertTrue(color.getBlue() > color.getRed() && color.getBlue() > color.getGreen(),
                "Color in the cart should be blue, but is " + color);
    }

    private void checkDetails(String productName) {
        productsPage.open(productName);
        assertTrue(productPage.opens(productName), "Details page of " + productName + " did not open");
        assertEquals(List.of(), productPage.missingElements(), "Missing on the details page");
        assertEquals("$ 29.99", productPage.price());
        productPage.scrollToHighlights();
    }

    // Prices are displayed as "$ 29.99".
    private static List<BigDecimal> prices(Map<String, String> products) {
        assertEquals(PRODUCT_COUNT, products.size(), "Products in the catalog");
        return products.values().stream().map(price -> new BigDecimal(price.replace("$", "").trim())).toList();
    }
}
