package com.shopguard.ui;

import com.shopguard.base.BaseTest;
import com.shopguard.pages.CartPage;
import com.shopguard.pages.CheckoutPage;
import com.shopguard.pages.LoginPage;
import com.shopguard.pages.ProductsPage;
import com.shopguard.utils.DriverFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutTest extends BaseTest {
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
        assertTrue(productsPage.isPageLoaded());
        productsPage.addFirstProductToCart();
        productsPage.openCart();
        cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    public void TC_UI_015_successfulCheckout() {
        checkoutPage.fillCheckoutInformation("Jane", "Doe", "12345");
        checkoutPage.continueCheckout();
        assertTrue(checkoutPage.isOverviewDisplayed());
        checkoutPage.finishCheckout();
        assertTrue(checkoutPage.isOrderComplete());
    }

    @Test
    public void TC_UI_016_checkoutMissingFirstName() {
        checkoutPage.fillCheckoutInformation("", "Doe", "12345");
        checkoutPage.continueCheckout();
        assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"));
    }

    @Test
    public void TC_UI_017_checkoutMissingLastName() {
        checkoutPage.fillCheckoutInformation("Jane", "", "12345");
        checkoutPage.continueCheckout();
        assertTrue(checkoutPage.getErrorMessage().contains("Last Name is required"));
    }

    @Test
    public void TC_UI_018_checkoutMissingPostalCode() {
        checkoutPage.fillCheckoutInformation("Jane", "Doe", "");
        checkoutPage.continueCheckout();
        assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"));
    }

    @Test
    public void TC_UI_019_verifyCheckoutOverview() {
        checkoutPage.fillCheckoutInformation("Jane", "Doe", "12345");
        checkoutPage.continueCheckout();
        assertTrue(checkoutPage.isOverviewDisplayed());
    }

    @Test
    public void TC_UI_020_verifySuccessfulOrderConfirmation() {
        checkoutPage.fillCheckoutInformation("Jane", "Doe", "12345");
        checkoutPage.continueCheckout();
        checkoutPage.finishCheckout();
        assertTrue(checkoutPage.isOrderComplete());
    }
}
