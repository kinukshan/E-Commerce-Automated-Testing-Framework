package com.shopguard.base;

import com.shopguard.utils.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected WebDriver driver;

    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
