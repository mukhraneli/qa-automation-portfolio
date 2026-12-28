package com.example.qa.mobile;

import com.example.qa.mobile.pages.CartPage;
import com.example.qa.mobile.pages.CheckoutPage;
import com.example.qa.mobile.pages.LoginPage;
import com.example.qa.mobile.pages.MenuPage;
import com.example.qa.mobile.pages.ProductPage;
import com.example.qa.mobile.pages.ProductsPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.net.MalformedURLException;
import java.net.URI;

/** Starts My Demo App with cleared app data for every test and closes the session afterwards. */
abstract class BaseTest {

    private static final String SERVER_URL = "http://127.0.0.1:4723";
    private static final String DEVICE_ID = "emulator-5554"; // Pixel_8
    private static final String APP_PACKAGE = "com.saucelabs.mydemoapp.android";

    // Public demo credentials shown on the Login page
    protected static final String USERNAME = "bod@example.com";
    protected static final String PASSWORD = "10203040";

    protected static final String BACKPACK = "Sauce Labs Backpack";

    protected AndroidDriver driver;
    protected ProductsPage productsPage;
    protected ProductPage productPage;
    protected CartPage cartPage;
    protected MenuPage menuPage;
    protected LoginPage loginPage;
    protected CheckoutPage checkoutPage;

    @BeforeEach
    void startApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(DEVICE_ID)
                .setAppPackage(APP_PACKAGE)
                .setAppActivity(APP_PACKAGE + ".view.activities.SplashActivity")
                .setAppWaitActivity(APP_PACKAGE + ".view.activities.MainActivity")
                // false = app data is cleared before the test: empty cart, logged out.
                .setNoReset(false);

        driver = new AndroidDriver(URI.create(SERVER_URL).toURL(), options);
        productsPage = new ProductsPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
        checkoutPage = new CheckoutPage(driver);
        productsPage.waitUntilLoaded();
    }

    @AfterEach
    void closeSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void restartApp() {
        driver.terminateApp(APP_PACKAGE);
        driver.activateApp(APP_PACKAGE);
        productsPage.waitUntilLoaded();
    }

    // Opens a product from the catalog, adds it with quantity 1 and stays on the details page.
    protected void addToCart(String productName) {
        productsPage.open(productName);
        productPage.waitUntilLoaded(productName);
        productPage.addToCart();
    }
}
