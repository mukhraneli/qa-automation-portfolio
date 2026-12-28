package com.example.qa.web;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutTest extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String FIRST_NAME = "Giorgi";
    private static final String LAST_NAME = "Test";
    private static final String POSTAL_CODE = "0100";

    // Precondition: the user is logged in, the backpack is in the cart and the cart page is open.
    private void openCartWithBackpack(String username) {
        loginAs(username);
        productsPage.addToCart(BACKPACK);
        productsPage.openCart();
        cartPage.waitUntilLoaded();
    }

    // Test case: WEB-CHECKOUT-01
    @Test
    void validInformationCompletesOrder() {
        openCartWithBackpack("standard_user");

        cartPage.clickCheckout();
        checkoutPage.fillInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        checkoutPage.waitForOverview();
        assertAll(
                () -> assertEquals(List.of(BACKPACK), checkoutPage.itemNames()),
                () -> assertEquals("Item total: $29.99", checkoutPage.itemTotal()),
                () -> assertEquals("Tax: $2.40", checkoutPage.tax()),
                () -> assertEquals("Total: $32.39", checkoutPage.total()));
        checkoutPage.clickFinish();

        assertEquals("Checkout: Complete!", checkoutPage.title());
        assertEquals("Thank you for your order!", checkoutPage.completeMessage());
        assertEquals("", checkoutPage.cartBadge(), "Cart should be empty");
    }

    // Test case: WEB-CHECKOUT-02
    @Test
    void emptyFirstNameShowsError() {
        openCartWithBackpack("standard_user");

        cartPage.clickCheckout();
        checkoutPage.enterLastName(LAST_NAME);
        checkoutPage.enterPostalCode(POSTAL_CODE);
        checkoutPage.clickContinue();

        assertEquals("Error: First Name is required", checkoutPage.errorMessage());
        assertEquals("Checkout: Your Information", checkoutPage.title());
    }

    // Test case: WEB-CHECKOUT-03
    @Test
    void doubleClickOnFinishShowsOneConfirmation() {
        openCartWithBackpack("standard_user");
        cartPage.clickCheckout();
        checkoutPage.fillInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        checkoutPage.waitForOverview();

        checkoutPage.doubleClickFinish();

        assertEquals("Checkout: Complete!", checkoutPage.title());
        assertEquals(1, checkoutPage.completeMessageCount());
        assertEquals("", checkoutPage.cartBadge(), "Cart should be empty");
    }

    // Test case: WEB-CHECKOUT-04
    @Test
    @Disabled("Known bug BUG-007: last name is typed into the First Name field for problem_user")
    void problemUserCanEnterLastName() {
        openCartWithBackpack("problem_user");

        cartPage.clickCheckout();
        checkoutPage.enterFirstName(FIRST_NAME);
        checkoutPage.enterLastName(LAST_NAME);
        assertEquals(LAST_NAME, checkoutPage.lastNameValue(), "Last Name field value");
        checkoutPage.enterPostalCode(POSTAL_CODE);
        checkoutPage.clickContinue();

        checkoutPage.waitForOverview();
        assertEquals("Checkout: Overview", checkoutPage.title());
    }
}
