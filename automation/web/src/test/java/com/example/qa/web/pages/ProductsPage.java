package com.example.qa.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The Products page, including the details view of a single product. */
public class ProductsPage extends BasePage {

    private static final By PRODUCT_LIST = By.cssSelector("[data-test='inventory-list']");
    private static final By PRODUCT = By.cssSelector("[data-test='inventory-item']");
    private static final By NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By DESCRIPTION = By.cssSelector("[data-test='inventory-item-desc']");
    private static final By PRICE = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SORT_DROPDOWN = By.cssSelector("[data-test='product-sort-container']");
    private static final By DETAILS_ADD_BUTTON = By.id("add-to-cart");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage waitUntilLoaded() {
        visible(PRODUCT_LIST);
        pause();
        return this;
    }

    public void refresh() {
        driver.navigate().refresh();
        waitUntilLoaded();
    }

    public void sortBy(String option) {
        new Select(visible(SORT_DROPDOWN)).selectByVisibleText(option);
        pause();
    }

    public List<String> productNames() {
        return texts(NAME);
    }

    public List<String> productPrices() {
        return texts(PRICE);
    }

    public Map<String, String> pricesByName() {
        Map<String, String> prices = new LinkedHashMap<>();
        for (WebElement product : driver.findElements(PRODUCT)) {
            prices.put(product.findElement(NAME).getText(), product.findElement(PRICE).getText());
        }
        return prices;
    }

    public Map<String, String> imagesByName() {
        Map<String, String> images = new LinkedHashMap<>();
        for (WebElement product : driver.findElements(PRODUCT)) {
            images.put(product.findElement(NAME).getText(),
                    product.findElement(By.tagName("img")).getDomAttribute("src"));
        }
        return images;
    }

    public void addToCart(String productName) {
        click(productButton(productName));
    }

    public void addAllToCart() {
        for (String name : productNames()) {
            addToCart(name);
        }
    }

    public String buttonText(String productName) {
        return text(productButton(productName));
    }

    public void openDetails(String productName) {
        click(By.xpath("//*[@data-test='inventory-item-name' and text()='" + productName + "']"));
        wait.until(ExpectedConditions.urlContains("/inventory-item.html"));
    }

    public String detailsName() {
        return text(NAME);
    }

    public String detailsDescription() {
        return text(DESCRIPTION);
    }

    public String detailsPrice() {
        return text(PRICE);
    }

    public String detailsButtonText() {
        return text(DETAILS_ADD_BUTTON);
    }

    private By productButton(String productName) {
        return By.xpath("//div[@data-test='inventory-item']"
                + "[.//*[@data-test='inventory-item-name' and text()='" + productName + "']]//button");
    }
}
