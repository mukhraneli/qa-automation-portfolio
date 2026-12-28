package com.example.qa.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ProductsTest extends BaseTest {

    @BeforeEach
    void logIn() {
        loginAs("standard_user");
    }

    // Test case: WEB-PROD-01
    @Test
    void sortByPriceLowToHighOrdersProductsByPrice() {
        productsPage.sortBy("Price (low to high)");

        List<String> names = productsPage.productNames();
        List<String> priceTexts = productsPage.productPrices();
        List<Double> prices = priceTexts.stream().map(p -> Double.parseDouble(p.replace("$", ""))).toList();
        assertAll(
                () -> assertEquals(prices.stream().sorted().toList(), prices),
                () -> assertEquals("Sauce Labs Onesie", names.get(0)),
                () -> assertEquals("$7.99", priceTexts.get(0)),
                () -> assertEquals("Sauce Labs Fleece Jacket", names.get(names.size() - 1)),
                () -> assertEquals("$49.99", priceTexts.get(priceTexts.size() - 1)));
    }

    // Test case: WEB-PROD-02
    @Test
    void sortByNameZToAOrdersProductsInReverseAlphabeticalOrder() {
        productsPage.sortBy("Name (Z to A)");

        List<String> names = productsPage.productNames();
        assertAll(
                () -> assertEquals(names.stream().sorted((a, b) -> b.compareTo(a)).toList(), names),
                () -> assertEquals("Test.allTheThings() T-Shirt (Red)", names.get(0)),
                () -> assertEquals("Sauce Labs Backpack", names.get(names.size() - 1)));
    }

    // Test case: WEB-PROD-03
    @Test
    void clickingProductNameOpensProductDetails() {
        productsPage.openDetails("Sauce Labs Backpack");

        assertAll(
                () -> assertEquals("Sauce Labs Backpack", productsPage.detailsName()),
                () -> assertFalse(productsPage.detailsDescription().isBlank(), "Description is empty"),
                () -> assertEquals("$29.99", productsPage.detailsPrice()),
                () -> assertEquals("Add to cart", productsPage.detailsButtonText()));
    }
}
