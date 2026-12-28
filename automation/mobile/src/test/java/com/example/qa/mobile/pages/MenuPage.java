package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/** The side menu. */
public class MenuPage extends BasePage {

    private static final By LOG_IN = AppiumBy.accessibilityId("Login Menu Item");
    private static final By LOG_OUT = AppiumBy.accessibilityId("Logout Menu Item");
    private static final By CONFIRM_LOG_OUT = AppiumBy.id("android:id/button1");

    public MenuPage(AndroidDriver driver) {
        super(driver);
    }

    public void clickLogIn() {
        click(LOG_IN);
    }

    public String logOutText() {
        return text(LOG_OUT);
    }

    public void logOut() {
        click(LOG_OUT);
        click(CONFIRM_LOG_OUT);
    }
}
