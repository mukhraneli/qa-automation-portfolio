package com.example.qa.mobile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest extends BaseTest {

    @BeforeEach
    void openLoginPage() {
        menuPage.openMenu();
        menuPage.clickLogIn();
        loginPage.waitUntilLoaded();
    }

    // Test case: MOB-LOGIN-01
    @Test
    void validCredentialsLogIn() {
        loginPage.chooseListedUser(USERNAME);
        loginPage.clickLogin();

        productsPage.waitUntilLoaded();
        menuPage.openMenu();
        assertEquals("Log Out", menuPage.logOutText());
    }

    // Test case: MOB-LOGIN-02
    @Test
    @Disabled("Known bug BUG-009: user is logged in with invalid credentials")
    void invalidCredentialsAreRejected() {
        String unknownUser = errorAfterLogin("wrong@example.com", "wrongpass");
        if (!loginPage.isOpened()) {
            // Log out so that the second case can still be checked.
            menuPage.openMenu();
            menuPage.logOut();
            loginPage.waitUntilLoaded();
        }
        String wrongPassword = errorAfterLogin(USERNAME, "wrongpass");

        assertAll(List.of(unknownUser, wrongPassword).stream().map(error -> () ->
                assertTrue(error.contains("do not match"),
                        "Expected a 'credentials do not match' error on the Login page, got: '" + error + "'")));
    }

    // Test case: MOB-LOGIN-03
    @Test
    void lockedOutUserSeesError() {
        loginPage.chooseListedUser("alice@example.com (locked out)");
        loginPage.clickLogin();
        loginPage.waitForResult();

        assertEquals("Sorry this user has been locked out.", loginPage.errorMessage());
        assertTrue(loginPage.isOpened(), "User should stay on the Login page");
    }

    private String errorAfterLogin(String username, String password) {
        loginPage.enterCredentials(username, password);
        loginPage.clickLogin();
        loginPage.waitForResult();
        return loginPage.errorMessage();
    }
}
