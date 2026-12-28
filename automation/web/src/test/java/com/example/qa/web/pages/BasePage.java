package com.example.qa.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/** Common actions for all pages: explicit waits, the slow-motion option and the cart icon. */
public abstract class BasePage {

    // Pause between actions in milliseconds. Only for demos: mvn test "-DslowMo=500"
    private static final long SLOW_MO_MS = Long.getLong("slowMo", 0);
    private static final long TYPING_DELAY_MS = 150;

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String title() {
        return text(TITLE);
    }

    /** Returns the number on the cart badge, or an empty string when no badge is displayed. */
    public String cartBadge() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        return badges.isEmpty() ? "" : badges.get(0).getText();
    }

    public void openCart() {
        click(CART_LINK);
        wait.until(ExpectedConditions.urlContains("/cart.html"));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected String text(By locator) {
        return visible(locator).getText();
    }

    protected List<String> texts(By locator) {
        return driver.findElements(locator).stream().map(WebElement::getText).toList();
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        pause();
    }

    // Types the text into the field. In slow mode it types one character at a time.
    protected void type(By locator, String text) {
        WebElement field = visible(locator);
        if (SLOW_MO_MS == 0) {
            field.sendKeys(text);
            return;
        }
        for (char c : text.toCharArray()) {
            field.sendKeys(String.valueOf(c));
            sleep(TYPING_DELAY_MS);
        }
        pause();
    }

    protected void pause() {
        sleep(SLOW_MO_MS);
    }

    // Slow-motion helper: the only place where Thread.sleep is used.
    private static void sleep(long millis) {
        if (SLOW_MO_MS > 0) {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
