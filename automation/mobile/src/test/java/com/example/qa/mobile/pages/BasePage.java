package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

/** Common actions for all screens: explicit waits, scrolling and the header icons. */
public abstract class BasePage {

    private static final String APP_ID = "com.saucelabs.mydemoapp.android:id/";
    // Some screens (for example Back in checkout) take several seconds to update.
    private static final Duration TIMEOUT = Duration.ofSeconds(20);
    private static final int MAX_SCROLLS = 40;

    private static final By CART_ICON = AppiumBy.accessibilityId("View cart");
    private static final By MENU_ICON = AppiumBy.accessibilityId("View menu");
    private static final By CART_BADGE = id("cartTV");

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    protected static By id(String resourceId) {
        return AppiumBy.id(APP_ID + resourceId);
    }

    protected static String xpathById(String resourceId) {
        return "//*[@resource-id='" + APP_ID + resourceId + "']";
    }

    public void openCart() {
        click(CART_ICON);
    }

    public void openMenu() {
        click(MENU_ICON);
    }

    /** Waits until the cart badge shows the given number. */
    public void waitForCartBadge(String expected) {
        waitForText(CART_BADGE, expected);
    }

    /** Returns the number on the cart badge, or an empty string when no badge is displayed. */
    public String cartBadge() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        return badges.isEmpty() ? "" : badges.get(0).getText();
    }

    public void pressBack() {
        driver.navigate().back();
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isDisplayed(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /** Waits for the condition and returns false instead of failing when it is never met. */
    protected boolean appears(ExpectedCondition<?> condition, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout).until(condition);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected String text(By locator) {
        return visible(locator).getText();
    }

    protected List<String> texts(By locator) {
        return driver.findElements(locator).stream().map(WebElement::getText).toList();
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        visible(locator).sendKeys(text);
    }

    // On timeout the failure message shows the expected text.
    protected void waitForText(By locator, String expected) {
        wait.until(ExpectedConditions.textToBe(locator, expected));
    }

    /** Scrolls the screen once. Returns false when the end is already reached. */
    protected boolean scroll(String direction) {
        Dimension window = driver.manage().window().getSize();
        return (Boolean) driver.executeScript("mobile: scrollGesture", Map.of(
                "left", window.width / 10,
                "top", window.height / 4,
                "width", window.width * 8 / 10,
                "height", window.height / 2,
                "direction", direction,
                "percent", 0.5));
    }

    protected void scrollDownTo(By locator) {
        for (int i = 0; i < MAX_SCROLLS && !isDisplayed(locator); i++) {
            scroll("down");
        }
        visible(locator);
    }

    protected void scrollToTop() {
        for (int i = 0; i < MAX_SCROLLS && scroll("up"); i++) {
            // keep scrolling
        }
    }
}
