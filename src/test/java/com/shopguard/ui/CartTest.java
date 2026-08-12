package com.shopguard.ui;

import com.shopguard.base.BaseTest;
import com.shopguard.pages.CartPage;
import com.shopguard.pages.LoginPage;
import com.shopguard.pages.ProductsPage;
import com.shopguard.utils.DriverFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {
    private ProductsPage productsPage;
    private CartPage cartPage;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
        assertTrue(productsPage.isPageLoaded());
        cartPage = new CartPage(driver);
    }

    @Test
    public void TC_UI_011_addProductAndVerifyCart() {
        productsPage.addFirstProductToCart();
        productsPage.openCart();
        assertEquals(1, cartPage.getCartItemCount());
    }

    @Test
    public void TC_UI_012_removeProductFromCart() {
        productsPage.addFirstProductToCart();
        productsPage.openCart();
        assertEquals(1, cartPage.getCartItemCount());
        cartPage.removeFirstItem();
        assertEquals(0, cartPage.getCartItemCount());
    }

    @Test
    public void TC_UI_013_addMultipleProducts() {
        productsPage.addProductsToCart(2);
        productsPage.openCart();
        assertEquals(2, cartPage.getCartItemCount());
    }

    @Test
    public void TC_UI_014_verifyCorrectCartItemCount() {
        productsPage.addProductsToCart(3);
        productsPage.openCart();
        assertEquals(3, cartPage.getCartItemCount());
    }
}
