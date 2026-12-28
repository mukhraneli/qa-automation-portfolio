package com.example.qa.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public static final String URL = "https://www.saucedemo.com/";

    private static final By USERNAME = By.id("user-name");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(URL);
        visible(LOGIN_BUTTON);
        pause();
        return this;
    }

    public void enterCredentials(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
    }

    public void clickLogin() {
        click(LOGIN_BUTTON);
    }

    public void login(String username, String password) {
        enterCredentials(username, password);
        clickLogin();
    }

    public String errorMessage() {
        return text(ERROR_MESSAGE);
    }

    public boolean isDisplayed() {
        return URL.equals(driver.getCurrentUrl()) && visible(LOGIN_BUTTON).isDisplayed();
    }
}
