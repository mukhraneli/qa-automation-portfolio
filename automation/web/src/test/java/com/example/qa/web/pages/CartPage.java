package com.example.qa.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage {

    private static final By CART_LIST = By.cssSelector("[data-test='cart-list']");
    private static final By ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_QUANTITY = By.cssSelector("[data-test='item-quantity']");
    private static final By CHECKOUT_BUTTON = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage waitUntilLoaded() {
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        visible(CART_LIST);
        return this;
    }

    public List<String> itemNames() {
        return texts(ITEM_NAME);
    }

    public List<String> itemQuantities() {
        return texts(ITEM_QUANTITY);
    }

    public void remove(String productName) {
        int before = driver.findElements(ITEM_NAME).size();
        click(By.xpath("//div[@data-test='inventory-item']"
                + "[.//*[@data-test='inventory-item-name' and text()='" + productName + "']]//button"));
        wait.until(ExpectedConditions.numberOfElementsToBe(ITEM_NAME, before - 1));
    }

    public void scrollToCheckoutButton() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", visible(CHECKOUT_BUTTON));
        pause();
    }

    public void clickCheckout() {
        click(CHECKOUT_BUTTON);
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
    }
}
