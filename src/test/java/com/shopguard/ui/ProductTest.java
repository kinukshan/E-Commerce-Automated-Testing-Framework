package com.shopguard.ui;

import com.shopguard.base.BaseTest;
import com.shopguard.pages.LoginPage;
import com.shopguard.pages.ProductsPage;
import com.shopguard.utils.DriverFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
        assertTrue(productsPage.isPageLoaded());
    }

    @Test
    public void TC_UI_006_verifyProductsDisplayed() {
        assertTrue(productsPage.getProductCount() > 0, "Product list should display at least one item");
    }

    @Test
    public void TC_UI_007_addProductToCart() {
        productsPage.addFirstProductToCart();
        assertEquals("1", productsPage.getCartBadgeCount());
    }

    @Test
    public void TC_UI_008_verifyCartBadgeUpdates() {
        productsPage.addFirstProductToCart();
        assertEquals("1", productsPage.getCartBadgeCount());
        productsPage.openCart();
        assertEquals(1, new com.shopguard.pages.CartPage(driver).getCartItemCount());
    }

    @Test
    public void TC_UI_009_sortLowToHigh() {
        productsPage.sortProducts("lohi");
        List<Double> prices = productsPage.getVisibleProductPrices();
        assertTrue(isSortedAscending(prices));
    }

    @Test
    public void TC_UI_010_sortHighToLow() {
        productsPage.sortProducts("hilo");
        List<Double> prices = productsPage.getVisibleProductPrices();
        assertTrue(isSortedDescending(prices));
    }

    private boolean isSortedAscending(List<Double> prices) {
        for (int i = 1; i < prices.size(); i++) {
            if (prices.get(i) < prices.get(i - 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean isSortedDescending(List<Double> prices) {
        for (int i = 1; i < prices.size(); i++) {
            if (prices.get(i) > prices.get(i - 1)) {
                return false;
            }
        }
        return true;
    }
}
