package com.example.qa.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/** All checkout steps: your information, overview and complete. */
public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE_BUTTON = By.id("continue");
    private static final By FINISH_BUTTON = By.id("finish");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_TOTAL = By.cssSelector("[data-test='subtotal-label']");
    private static final By TAX = By.cssSelector("[data-test='tax-label']");
    private static final By TOTAL = By.cssSelector("[data-test='total-label']");
    private static final By COMPLETE_HEADER = By.cssSelector("[data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String firstName) {
        type(FIRST_NAME, firstName);
    }

    public void enterLastName(String lastName) {
        click(LAST_NAME);
        type(LAST_NAME, lastName);
    }

    public void enterPostalCode(String postalCode) {
        type(POSTAL_CODE, postalCode);
    }

    public void fillInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public String lastNameValue() {
        return visible(LAST_NAME).getDomProperty("value");
    }

    public void clickContinue() {
        click(CONTINUE_BUTTON);
    }

    public void waitForOverview() {
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
        visible(FINISH_BUTTON);
    }

    public String errorMessage() {
        return text(ERROR_MESSAGE);
    }

    public List<String> itemNames() {
        return texts(ITEM_NAME);
    }

    public String itemTotal() {
        return text(ITEM_TOTAL);
    }

    public String tax() {
        return text(TAX);
    }

    public String total() {
        return text(TOTAL);
    }

    public void clickFinish() {
        click(FINISH_BUTTON);
        waitForComplete();
    }

    public void doubleClickFinish() {
        new Actions(driver).doubleClick(visible(FINISH_BUTTON)).perform();
        waitForComplete();
        pause();
    }

    public String completeMessage() {
        return text(COMPLETE_HEADER);
    }

    public int completeMessageCount() {
        return driver.findElements(COMPLETE_HEADER).size();
    }

    private void waitForComplete() {
        wait.until(ExpectedConditions.urlContains("/checkout-complete.html"));
        visible(COMPLETE_HEADER);
    }
}
