package com.shopguard.ui;

import com.shopguard.base.BaseTest;
import com.shopguard.pages.LoginPage;
import com.shopguard.pages.ProductsPage;
import com.shopguard.utils.DriverFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @Test
    public void TC_UI_001_validLogin() {
        loginPage.login("standard_user", "secret_sauce");
        ProductsPage productsPage = new ProductsPage(driver);
        assertTrue(productsPage.isPageLoaded(), "Products page should load after valid login");
    }

    @Test
    public void TC_UI_002_invalidPassword() {
        loginPage.login("standard_user", "wrong_password");
        assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
    }

    @Test
    public void TC_UI_003_emptyUsername() {
        loginPage.login("", "secret_sauce");
        assertTrue(loginPage.getErrorMessage().contains("Username is required"));
    }

    @Test
    public void TC_UI_004_emptyPassword() {
        loginPage.login("standard_user", "");
        assertTrue(loginPage.getErrorMessage().contains("Password is required"));
    }

    @Test
    public void TC_UI_005_lockedOutUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }
}
