package com.example.qa.web;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Visual layout checks are manual only; these tests cover images, prices and load time. */
class UiTest extends BaseTest {

    private static final Duration MAX_LOAD_TIME = Duration.ofSeconds(3);

    // Test case: WEB-UI-01
    @Test
    @Disabled("Known bug BUG-006: all products show the same dog photo for problem_user")
    void problemUserSeesSameImagesAndPricesAsStandardUser() {
        loginAs("standard_user");
        Map<String, String> expectedImages = productsPage.imagesByName();
        Map<String, String> expectedPrices = productsPage.pricesByName();

        loginPage.open();
        loginAs("problem_user");

        assertAll(
                () -> assertEquals(expectedImages, productsPage.imagesByName()),
                () -> assertEquals(expectedPrices, productsPage.pricesByName()));
    }

    // Test case: WEB-UI-02
    @Test
    @Disabled("Known bug BUG-001: backpack shows a dog photo for visual_user")
    void visualUserSeesSameImagesAsStandardUser() {
        loginAs("standard_user");
        Map<String, String> expectedImages = productsPage.imagesByName();

        loginPage.open();
        loginAs("visual_user");

        assertEquals(expectedImages, productsPage.imagesByName());
    }

    // Test case: WEB-UI-02
    @Test
    @Disabled("Known bug BUG-002: prices are wrong for visual_user")
    void visualUserSeesSamePricesAsStandardUser() {
        loginAs("standard_user");
        Map<String, String> expectedPrices = productsPage.pricesByName();

        loginPage.open();
        loginAs("visual_user");

        assertEquals(expectedPrices, productsPage.pricesByName());
    }

    // Test case: WEB-UI-02
    @Test
    @Disabled("Known bug BUG-008: prices change after every refresh for visual_user")
    void visualUserPricesDoNotChangeAfterRefresh() {
        loginAs("visual_user");
        Map<String, String> pricesBefore = productsPage.pricesByName();

        productsPage.refresh();

        assertEquals(pricesBefore, productsPage.pricesByName());
    }

    // Test case: WEB-UI-03
    // WEB-UI-03 is not described in test-cases/web/ui.md; the expected result comes from BUG-004.
    @Test
    @Disabled("Known bug BUG-004: Products page loads about 5 seconds for performance_glitch_user")
    void performanceGlitchUserSeesProductsPageWithinThreeSeconds() {
        loginPage.enterCredentials("performance_glitch_user", PASSWORD);

        long start = System.nanoTime();
        loginPage.clickLogin();
        productsPage.waitUntilLoaded();
        Duration loadTime = Duration.ofNanos(System.nanoTime() - start);

        assertTrue(loadTime.compareTo(MAX_LOAD_TIME) <= 0,
                "Products page was displayed after " + loadTime.toMillis() + " ms");
    }
}
