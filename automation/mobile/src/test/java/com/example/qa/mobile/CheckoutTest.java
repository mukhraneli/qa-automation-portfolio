package com.example.qa.mobile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CheckoutTest extends BaseTest {

    private static final String FULL_NAME = "Giorgi Test";
    private static final String ADDRESS = "1 Test Street";
    private static final String CITY = "Tbilisi";
    private static final String ZIP = "0100";
    private static final String COUNTRY = "Georgia";
    // Dummy test card
    private static final String CARD_NUMBER = "4111111111111111";
    private static final String EXPIRATION = "1230";
    private static final String SECURITY_CODE = "123";

    // Precondition: the user is logged in, the backpack is in the cart and the cart page is open.
    @BeforeEach
    void openCartWithBackpack() {
        menuPage.openMenu();
        menuPage.clickLogIn();
        loginPage.chooseListedUser(USERNAME);
        loginPage.clickLogin();
        productsPage.waitUntilLoaded();
        addToCart(BACKPACK);
        productPage.waitForCartBadge("1");
        productPage.openCart();
        cartPage.waitUntilLoaded();
    }

    // Test case: MOB-CHECKOUT-01
    @Test
    void validDataCompletesOrder() {
        goToReview();
        assertEquals(BACKPACK, checkoutPage.textOf("titleTV"));
        assertEquals("$ 35.98", checkoutPage.textOf("totalAmountTV"));
        checkoutPage.scrollToText("amountTV");
        assertAll(
                () -> assertEquals(FULL_NAME, checkoutPage.textOf("fullNameTV")),
                () -> assertEquals(ADDRESS, checkoutPage.textOf("addressTV")),
                () -> assertEquals(CITY + ", ", checkoutPage.textOf("cityTV")),
                () -> assertEquals(COUNTRY + ", " + ZIP, checkoutPage.textOf("countryTV")),
                () -> assertEquals(FULL_NAME, checkoutPage.textOf("cardHolderTV")),
                () -> assertEquals("4111 1111 1111 1111", checkoutPage.textOf("cardNumberTV")),
                () -> assertEquals("Exp: 12/30", checkoutPage.textOf("expirationDateTV")),
                () -> assertEquals("$5.99", checkoutPage.textOf("amountTV")));

        checkoutPage.placeOrder();
        checkoutPage.waitForComplete();
        assertEquals("Checkout Complete", checkoutPage.completeTitle());
        assertEquals("Thank you for your order", checkoutPage.thankYouMessage());

        checkoutPage.continueShopping();
        productsPage.waitUntilLoaded();
        productsPage.openCart();
        cartPage.waitUntilEmpty();
    }

    // Test case: MOB-CHECKOUT-02
    @Test
    @Disabled("Known bug BUG-013: zip code and country error messages are cut off")
    void emptyRequiredFieldsShowReadableErrors() {
        cartPage.proceedToCheckout();
        checkoutPage.clickToPayment();
        String zipError = checkoutPage.textOf("zipErrorTV");
        String countryError = checkoutPage.textOf("countryErrorTV");
        assertTrue(checkoutPage.isShippingFormOpened(), "User should stay on the shipping form");
        for (String error : new String[]{"fullNameErrorTV", "address1ErrorTV", "cityErrorTV"}) {
            assertTrue(checkoutPage.isShown(error), error + " is not displayed");
        }

        checkoutPage.fillShipping(FULL_NAME, ADDRESS, CITY, ZIP, COUNTRY);
        checkoutPage.clickToPayment();
        checkoutPage.waitForPaymentForm();
        checkoutPage.clickReviewOrder();
        checkoutPage.textOf("nameErrorTV");
        assertTrue(checkoutPage.isPaymentFormOpened(), "User should stay on the payment form");
        // "Card Number" is marked with an icon only, without a text.
        for (String error : new String[]{"cardNumberErrorIV", "expirationDateErrorTV", "securityCodeErrorTV"}) {
            assertTrue(checkoutPage.isShown(error), error + " is not displayed");
        }

        // A complete message is a full sentence, like the other ones on the form.
        assertAll(
                () -> assertTrue(zipError.endsWith("."), "Zip code error is cut off: '" + zipError + "'"),
                () -> assertTrue(countryError.endsWith("."), "Country error is cut off: '" + countryError + "'"));
    }

    // Test case: MOB-CHECKOUT-03
    @Test
    void doubleTapOnPlaceOrderShowsOneConfirmation() {
        goToReview();

        checkoutPage.doubleTapPlaceOrder();
        checkoutPage.waitForComplete();

        assertEquals(1, checkoutPage.completeTitleCount());
        checkoutPage.continueShopping();
        productsPage.waitUntilLoaded();
    }

    // Test case: MOB-CHECKOUT-04
    @Test
    @Disabled("Known bug BUG-011: order can be placed again after Back on \"Checkout Complete\"")
    void backFromCompleteDoesNotAllowPlacingOrderAgain() {
        goToReview();
        checkoutPage.placeOrder();
        checkoutPage.waitForComplete();

        checkoutPage.pressBack();

        assertFalse(checkoutPage.placeOrderReappears(), "\"Place Order\" is available again after Back");
    }

    private void goToReview() {
        cartPage.proceedToCheckout();
        checkoutPage.fillShipping(FULL_NAME, ADDRESS, CITY, ZIP, COUNTRY);
        checkoutPage.clickToPayment();
        checkoutPage.fillPayment(FULL_NAME, CARD_NUMBER, EXPIRATION, SECURITY_CODE);
        checkoutPage.clickReviewOrder();
        checkoutPage.waitForReview();
    }
}
