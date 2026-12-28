package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

/** Product details page. */
public class ProductPage extends BasePage {

    private static final By TITLE = id("productTV");
    private static final By IMAGE = AppiumBy.accessibilityId("Displays selected product");
    private static final By PRICE = id("priceTV");
    private static final By RATING = id("rattingV");
    private static final By COLORS = AppiumBy.accessibilityId("Displays available colors of selected product");
    private static final By COLOR_MARK = AppiumBy.accessibilityId("Indicates when color is selected");
    private static final By MINUS = AppiumBy.accessibilityId("Decrease item quantity");
    private static final By PLUS = AppiumBy.accessibilityId("Increase item quantity");
    private static final By QUANTITY = id("noTV");
    private static final By ADD_TO_CART = AppiumBy.accessibilityId("Tap to add product to cart");
    private static final By HIGHLIGHTS = id("productHeightLightsTV");

    public ProductPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded(String productName) {
        waitForText(TITLE, productName);
        visible(ADD_TO_CART);
    }

    /** Waits for the details page of the product and returns false if it never opens. */
    public boolean opens(String productName) {
        return appears(ExpectedConditions.textToBe(TITLE, productName), Duration.ofSeconds(10));
    }

    public String price() {
        return text(PRICE);
    }

    /** Returns the names of the page elements that are not displayed, before scrolling. */
    public List<String> missingElements() {
        return List.of(
                        List.of("image", IMAGE), List.of("price", PRICE), List.of("rating", RATING),
                        List.of("color options", COLORS), List.of("quantity selector", QUANTITY),
                        List.of("Add to cart button", ADD_TO_CART))
                .stream()
                .filter(element -> !isDisplayed((By) element.get(1)))
                .map(element -> (String) element.get(0))
                .toList();
    }

    public void scrollToHighlights() {
        scrollDownTo(HIGHLIGHTS);
    }

    public void increaseQuantity() {
        click(PLUS);
    }

    public void decreaseQuantity() {
        click(MINUS);
    }

    public void waitForQuantity(String expected) {
        waitForText(QUANTITY, expected);
    }

    public boolean isAddToCartEnabled() {
        return visible(ADD_TO_CART).isEnabled();
    }

    public void addToCart() {
        click(ADD_TO_CART);
    }

    public void selectColor(String color) {
        click(colorOption(color));
    }

    /** Waits until the selection mark surrounds the given color. */
    public void waitForSelectedColor(String color) {
        wait.withMessage(color + " color is not marked as selected").until(d -> {
            Rectangle mark = d.findElement(COLOR_MARK).getRect();
            Rectangle option = d.findElement(colorOption(color)).getRect();
            Point center = new Point(option.x + option.width / 2, option.y + option.height / 2);
            return center.x > mark.x && center.x < mark.x + mark.width;
        });
    }

    private static By colorOption(String color) {
        return AppiumBy.accessibilityId(color + " color");
    }
}
