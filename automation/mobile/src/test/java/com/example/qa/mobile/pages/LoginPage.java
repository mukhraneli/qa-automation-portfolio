package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class LoginPage extends BasePage {

    private static final By USERNAME = id("nameET");
    private static final By PASSWORD = id("passwordET");
    private static final By LOGIN_BUTTON = id("loginBtn");
    private static final By ERRORS = AppiumBy.xpath("//*[contains(@resource-id,'ErrorTV')]");

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        visible(LOGIN_BUTTON);
    }

    public boolean isOpened() {
        return isDisplayed(LOGIN_BUTTON);
    }

    /** Taps a user in the list below the form, which fills in the fields. */
    public void chooseListedUser(String listLabel) {
        click(AppiumBy.xpath("//android.widget.TextView[@text='" + listLabel + "']"));
    }

    public void enterCredentials(String username, String password) {
        visible(USERNAME).clear();
        type(USERNAME, username);
        visible(PASSWORD).clear();
        type(PASSWORD, password);
    }

    public void clickLogin() {
        click(LOGIN_BUTTON);
    }

    /** Waits until the app answers the login: an error on this page, or another page. */
    public void waitForResult() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(ERRORS),
                ExpectedConditions.invisibilityOfElementLocated(LOGIN_BUTTON)));
    }

    /** All error messages on the page, joined; empty when there are none. */
    public String errorMessage() {
        List<String> errors = texts(ERRORS);
        return String.join(" ", errors);
    }
}
