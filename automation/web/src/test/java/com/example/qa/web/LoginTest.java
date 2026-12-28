package com.example.qa.web;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest extends BaseTest {

    // Test case: WEB-LOGIN-01
    @Test
    void validLoginOpensProductsPage() {
        loginPage.login("standard_user", PASSWORD);

        productsPage.waitUntilLoaded();
        assertEquals("Products", productsPage.title());
    }

    // Test case: WEB-LOGIN-02
    @Test
    void wrongPasswordShowsError() {
        loginPage.login("standard_user", "wrong_password");

        assertEquals("Epic sadface: Username and password do not match any user in this service",
                loginPage.errorMessage());
        assertTrue(loginPage.isDisplayed(), "User should stay on the login page");
    }

    // Test case: WEB-LOGIN-03
    @Test
    void lockedOutUserShowsError() {
        loginPage.login("locked_out_user", PASSWORD);

        assertEquals("Epic sadface: Sorry, this user has been locked out.", loginPage.errorMessage());
        assertTrue(loginPage.isDisplayed(), "User should stay on the login page");
    }
}
