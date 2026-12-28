package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CartPage extends BasePage {

    private static final By ITEM_TITLES = id("titleTV");
    private static final By ITEM_COLOR = AppiumBy.accessibilityId("Displays color of selected product");
    private static final By QUANTITY = id("noTV");
    private static final By PLUS = AppiumBy.accessibilityId("Increase item quantity");
    private static final By MINUS = AppiumBy.accessibilityId("Decrease item quantity");
    private static final By REMOVE = AppiumBy.accessibilityId("Removes product from cart");
    private static final By ITEM_COUNT = id("itemsTV");
    private static final By TOTAL_PRICE = id("totalPriceTV");
    private static final By CHECKOUT = AppiumBy.accessibilityId("Confirms products for checkout");
    private static final By EMPTY_TITLE = id("noItemTitleTV");
    private static final By GO_SHOPPING = id("shoppingBt");

    private static final int MAX_SCROLLS = 10;

    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        visible(CHECKOUT);
    }

    public void waitUntilEmpty() {
        visible(EMPTY_TITLE);
    }

    public String emptyMessage() {
        return text(EMPTY_TITLE);
    }

    public boolean isGoShoppingDisplayed() {
        return isDisplayed(GO_SHOPPING);
    }

    /** Names of the items that are currently on the screen. */
    public List<String> visibleItemNames() {
        return texts(ITEM_TITLES);
    }

    /** Scrolls to the bottom of the cart and returns every item name seen on the way. */
    public Set<String> scrollThroughItems() {
        Set<String> names = new LinkedHashSet<>(visibleItemNames());
        boolean canScroll = true;
        for (int i = 0; i < MAX_SCROLLS && canScroll; i++) {
            canScroll = scroll("down");
            names.addAll(visibleItemNames());
        }
        return names;
    }

    public String quantity() {
        return text(QUANTITY);
    }

    public void increaseQuantity() {
        click(PLUS);
    }

    public void decreaseQuantity() {
        click(MINUS);
    }

    public void remove() {
        click(REMOVE);
    }

    public void waitForQuantity(String expected) {
        waitForText(QUANTITY, expected);
    }

    public void waitForTotalPrice(String expected) {
        waitForText(TOTAL_PRICE, expected);
    }

    public String itemCount() {
        return text(ITEM_COUNT);
    }

    public String totalPrice() {
        return text(TOTAL_PRICE);
    }

    public boolean isCheckoutButtonDisplayed() {
        return isDisplayed(CHECKOUT);
    }

    public void proceedToCheckout() {
        click(CHECKOUT);
    }

    /** The color dot has no text, so its color is read from the middle of a screenshot of it. */
    public Color itemColor() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ITEM_COLOR));
        byte[] png = driver.findElement(ITEM_COLOR).getScreenshotAs(OutputType.BYTES);
        try {
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
            return new Color(image.getRGB(image.getWidth() / 2, image.getHeight() / 2));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
