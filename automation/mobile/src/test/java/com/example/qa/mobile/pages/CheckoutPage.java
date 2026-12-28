package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Map;

/** The checkout screens: shipping form, payment form, order review and "Checkout Complete". */
public class CheckoutPage extends BasePage {

    private static final By TO_PAYMENT = AppiumBy.accessibilityId("Saves user info for checkout");
    private static final By REVIEW_ORDER =
            AppiumBy.accessibilityId("Saves payment info and launches screen to review checkout data");
    private static final By PLACE_ORDER = AppiumBy.accessibilityId("Completes the process of checkout");
    private static final By COMPLETE_TITLE = id("completeTV");
    private static final By THANK_YOU = id("thankYouTV");
    private static final By CONTINUE_SHOPPING = id("shoopingBt");

    // Time for Back to take effect; it takes several seconds in this app.
    private static final Duration BACK_TIMEOUT = Duration.ofSeconds(15);

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
    }

    public void fillShipping(String fullName, String address, String city, String zip, String country) {
        type(id("fullNameET"), fullName);
        type(id("address1ET"), address);
        type(id("cityET"), city);
        type(id("zipET"), zip);
        type(id("countryET"), country);
    }

    public void clickToPayment() {
        click(TO_PAYMENT);
    }

    public boolean isShippingFormOpened() {
        return isDisplayed(TO_PAYMENT);
    }

    public void fillPayment(String fullName, String cardNumber, String expirationDate, String securityCode) {
        type(id("nameET"), fullName);
        type(id("cardNumberET"), cardNumber);
        type(id("expirationDateET"), expirationDate);
        type(id("securityCodeET"), securityCode);
    }

    public void clickReviewOrder() {
        click(REVIEW_ORDER);
    }

    public boolean isPaymentFormOpened() {
        return isDisplayed(REVIEW_ORDER);
    }

    public void waitForPaymentForm() {
        visible(REVIEW_ORDER);
    }

    /** Text of the element with this id, for example an error message. Waits until it is visible. */
    public String textOf(String resourceId) {
        return text(id(resourceId));
    }

    public boolean isShown(String resourceId) {
        return isDisplayed(id(resourceId));
    }

    public void waitForReview() {
        visible(PLACE_ORDER);
    }

    public void scrollToText(String resourceId) {
        scrollDownTo(id(resourceId));
    }

    public void placeOrder() {
        click(PLACE_ORDER);
    }

    public void doubleTapPlaceOrder() {
        Rectangle button = wait.until(ExpectedConditions.elementToBeClickable(PLACE_ORDER)).getRect();
        driver.executeScript("mobile: doubleClickGesture", Map.of(
                "x", button.x + button.width / 2,
                "y", button.y + button.height / 2));
    }

    public void waitForComplete() {
        visible(COMPLETE_TITLE);
    }

    public int completeTitleCount() {
        return driver.findElements(COMPLETE_TITLE).size();
    }

    public String completeTitle() {
        return text(COMPLETE_TITLE);
    }

    public String thankYouMessage() {
        return text(THANK_YOU);
    }

    public void continueShopping() {
        click(CONTINUE_SHOPPING);
    }

    /** Waits after Back and returns true if "Place Order" comes back. */
    public boolean placeOrderReappears() {
        return appears(ExpectedConditions.visibilityOfElementLocated(PLACE_ORDER), BACK_TIMEOUT);
    }
}
