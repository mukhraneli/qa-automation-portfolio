package com.example.qa.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartTest extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";

    @BeforeEach
    void logIn() {
        loginAs("standard_user");
    }

    // Test case: WEB-CART-01
    @Test
    void addedProductIsListedInCart() {
        productsPage.addToCart(BACKPACK);
        assertEquals("Remove", productsPage.buttonText(BACKPACK));
        assertEquals("1", productsPage.cartBadge());

        productsPage.openCart();
        cartPage.waitUntilLoaded();

        assertEquals(List.of(BACKPACK), cartPage.itemNames());
        assertEquals(List.of("1"), cartPage.itemQuantities());
    }

    // Test case: WEB-CART-02
    @Test
    void removedProductDisappearsFromCart() {
        productsPage.addToCart(BACKPACK);
        productsPage.openCart();
        cartPage.waitUntilLoaded();

        cartPage.remove(BACKPACK);

        assertEquals(List.of(), cartPage.itemNames());
        assertEquals("", cartPage.cartBadge(), "Cart badge should not be displayed");
    }

    // Test case: WEB-CART-03
    @Test
    void allProductsAreListedAndCheckoutIsReachable() {
        List<String> allProducts = productsPage.productNames();
        assertEquals(6, allProducts.size());

        productsPage.addAllToCart();
        assertEquals("6", productsPage.cartBadge());
        productsPage.openCart();
        cartPage.waitUntilLoaded();
        assertEquals(allProducts, cartPage.itemNames());

        cartPage.scrollToCheckoutButton();
        cartPage.clickCheckout();

        assertEquals("Checkout: Your Information", checkoutPage.title());
    }
}
