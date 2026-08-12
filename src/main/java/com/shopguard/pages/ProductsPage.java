package com.shopguard.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By inventoryContainer = By.id("inventory_container");
    private final By inventoryItem = By.cssSelector(".inventory_item");
    private final By addToCartButton = By.cssSelector("button.btn_inventory");
    private final By cartBadge = By.cssSelector("a.shopping_cart_link .shopping_cart_badge");
    private final By cartLink = By.cssSelector("a.shopping_cart_link");
    private final By sortDropdown = By.cssSelector("select.product_sort_container");
    private final By itemPrice = By.cssSelector(".inventory_item_price");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer)).isDisplayed();
    }

    public int getProductCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        return driver.findElements(inventoryItem).size();
    }

    public void addFirstProductToCart() {
        WebElement firstButton = findAddToCartButtonAtIndex(0);
        firstButton.click();
    }

    public void addProductsToCart(int count) {
        List<WebElement> itemButtons = findAddToCartButtons();
        for (int i = 0; i < Math.min(count, itemButtons.size()); i++) {
            itemButtons.get(i).click();
        }
    }

    private List<WebElement> findAddToCartButtons() {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItem));
        return products.stream()
                .map(product -> product.findElement(By.cssSelector("button.btn_inventory")))
                .filter(button -> button.isDisplayed() && button.getText().toUpperCase().contains("ADD TO CART"))
                .collect(Collectors.toList());
    }

    private WebElement findAddToCartButtonAtIndex(int index) {
        List<WebElement> buttons = findAddToCartButtons();
        if (buttons.size() <= index) {
            throw new IllegalStateException("No ADD TO CART button found at index " + index);
        }
        return buttons.get(index);
    }

    public String getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) {
            return "0";
        }
        return wait.until(ExpectedConditions.visibilityOf(badges.get(0))).getText().trim();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public void sortProducts(String sortValue) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)));
        select.selectByValue(sortValue);
    }

    public List<Double> getVisibleProductPrices() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        List<WebElement> prices = driver.findElements(itemPrice);
        return prices.stream()
                .map(WebElement::getText)
                .map(text -> text.replace("$", ""))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }
}
