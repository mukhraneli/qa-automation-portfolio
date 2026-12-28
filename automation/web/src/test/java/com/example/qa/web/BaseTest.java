package com.example.qa.web;

import com.example.qa.web.pages.CartPage;
import com.example.qa.web.pages.CheckoutPage;
import com.example.qa.web.pages.LoginPage;
import com.example.qa.web.pages.ProductsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

/** Opens a new maximized Chrome window on the login page for every test and closes it afterwards. */
abstract class BaseTest {

    // Public demo password of saucedemo.com
    protected static final String PASSWORD = "secret_sauce";

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;
    protected CartPage cartPage;
    protected CheckoutPage checkoutPage;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        // Keeps Chrome's "change your password" popup from covering the page during the run.
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_leak_detection", false));
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        loginPage.open();
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void loginAs(String username) {
        loginPage.login(username, PASSWORD);
        productsPage.waitUntilLoaded();
    }
}
