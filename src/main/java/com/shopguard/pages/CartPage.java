package com.shopguard.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItems = By.cssSelector(".cart_item");
    private final By cartItemsContainer = By.cssSelector(".cart_list");
    private final By cartItemNames = By.cssSelector(".inventory_item_name");
    private final By removeButtons = By.cssSelector("button.cart_button");
    private final By checkoutButton = By.id("checkout");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getCartItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemsContainer));
        return driver.findElements(cartItems).size();
    }

    public List<String> getCartItemNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemsContainer));
        List<WebElement> items = driver.findElements(cartItemNames);
        return items.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void removeFirstItem() {
        List<WebElement> removeButtonsList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(removeButtons));
        if (!removeButtonsList.isEmpty()) {
            removeButtonsList.get(0).click();
        }
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public boolean hasCartBadge() {
        return !driver.findElements(cartBadge).isEmpty();
    }
}
