package com.example.qa.mobile;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CartTest extends BaseTest {

    // Test case: MOB-CART-01
    @Test
    void addedProductIsShownInCart() {
        addToCart(BACKPACK);
        productPage.waitForCartBadge("1");
        productPage.openCart();
        cartPage.waitUntilLoaded();

        assertEquals(List.of(BACKPACK), cartPage.visibleItemNames());
        assertEquals("1", cartPage.quantity());
        assertEquals("$ 29.99", cartPage.totalPrice());
        Color color = cartPage.itemColor();
        assertTrue(color.getRed() < 60 && color.getGreen() < 60 && color.getBlue() < 60,
                "Color in the cart should be black, but is " + color);
    }

    // Test case: MOB-CART-02
    @Test
    void removedProductDisappearsFromCart() {
        openCartWithBackpack(1);

        cartPage.remove();
        cartPage.waitUntilEmpty();

        assertEquals(List.of(), cartPage.visibleItemNames());
        assertEquals("", cartPage.cartBadge(), "Cart badge should not be displayed");
        assertEquals("No Items", cartPage.emptyMessage());
        assertTrue(cartPage.isGoShoppingDisplayed(), "Go Shopping button");
    }

    // Test case: MOB-CART-03
    @Test
    void quantityCanBeChangedWithPlusAndMinus() {
        openCartWithBackpack(2);

        cartPage.increaseQuantity();
        assertCart("3", "$ 89.97");

        cartPage.decreaseQuantity();
        cartPage.waitForQuantity("2");
        cartPage.decreaseQuantity();
        assertCart("1", "$ 29.99");

        cartPage.decreaseQuantity();
        cartPage.waitUntilEmpty();
        assertEquals(List.of(), cartPage.visibleItemNames());
    }

    // Test case: MOB-CART-04
    @Test
    @Disabled("Known bug BUG-012: \"1 Items\" is displayed instead of \"1 Item\"")
    void oneItemIsWrittenInSingular() {
        openCartWithBackpack(1);

        assertEquals("1 Item", cartPage.itemCount());
    }

    // Test case: MOB-CART-05
    @Test
    void manyItemsCanBeScrolledAndAreTotalled() {
        List<String> products = List.of(BACKPACK, "Sauce Labs Backpack (orange)", "Sauce Labs Backpack (red)");
        for (int i = 0; i < products.size(); i++) {
            addToCart(products.get(i));
            productPage.waitForCartBadge(String.valueOf(i + 1));
            productPage.pressBack();
            productsPage.waitUntilLoaded();
        }

        productsPage.openCart();
        cartPage.waitUntilLoaded();
        Set<String> listed = cartPage.scrollThroughItems();

        assertEquals(Set.copyOf(products), listed);
        assertEquals("3 Items", cartPage.itemCount());
        assertEquals("$ 89.97", cartPage.totalPrice());
        assertTrue(cartPage.isCheckoutButtonDisplayed(), "Proceed To Checkout should stay visible");
    }

    private void openCartWithBackpack(int quantity) {
        productsPage.open(BACKPACK);
        productPage.waitUntilLoaded(BACKPACK);
        for (int i = 1; i < quantity; i++) {
            productPage.increaseQuantity();
        }
        productPage.waitForQuantity(String.valueOf(quantity));
        productPage.addToCart();
        productPage.openCart();
        cartPage.waitUntilLoaded();
    }

    private void assertCart(String quantity, String total) {
        cartPage.waitForQuantity(quantity);
        cartPage.waitForCartBadge(quantity);
        cartPage.waitForTotalPrice(total);
    }
}
