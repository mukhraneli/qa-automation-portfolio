package com.example.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductsPage extends BasePage {

    private static final By PAGE_TITLE = AppiumBy.xpath(xpathById("productTV") + "[@text='Products']");
    private static final By PRODUCT_TITLES = id("titleTV");
    private static final By SORT_ICON = id("sortIV");

    private static final int MAX_SCROLLS = 40;

    public ProductsPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        visible(PAGE_TITLE);
        visible(PRODUCT_TITLES);
    }

    public boolean isOpened() {
        return isDisplayed(PAGE_TITLE);
    }

    // The title is not clickable, so we click the image above it.
    public void open(String productName) {
        By image = AppiumBy.xpath(xpathById("titleTV") + "[@text='" + productName + "']"
                + "/preceding-sibling::*[@content-desc='Product Image']");
        scrollDownTo(image);
        click(image);
    }

    /** Sort options: "nameAscCL", "nameDesCL", "priceAscCL", "priceDesCL". */
    public void sortBy(String option) {
        click(SORT_ICON);
        click(id(option));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(id(option)));
        visible(PRODUCT_TITLES);
    }

    public byte[] sortIconImage() {
        return visible(SORT_ICON).getScreenshotAs(OutputType.BYTES);
    }

    /**
     * Scrolls from the top through the whole catalog. Returns name and price of every product,
     * in the order in which the names appear on the screen.
     */
    public Map<String, String> allProducts() {
        scrollToTop();
        Map<String, String> products = new LinkedHashMap<>();
        boolean canScroll = true;
        for (int i = 0; i < MAX_SCROLLS; i++) {
            collectVisible(products);
            if (!canScroll) {
                break;
            }
            canScroll = scroll("down");
        }
        scrollToTop();
        return products;
    }

    private void collectVisible(Map<String, String> products) {
        List<String> names = new ArrayList<>(texts(PRODUCT_TITLES));
        if (names.size() != names.stream().distinct().count()) {
            throw new AssertionError("The same product is listed twice: " + names);
        }
        for (String name : names) {
            // A price can still be below the screen edge; it is read after the next scroll.
            products.putIfAbsent(name, "");
            List<WebElement> price = driver.findElements(AppiumBy.xpath(
                    xpathById("titleTV") + "[@text='" + name + "']/following-sibling::*[@content-desc='Product Price']"));
            if (!price.isEmpty()) {
                products.put(name, price.get(0).getText());
            }
        }
    }
}
