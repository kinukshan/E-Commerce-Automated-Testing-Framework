package com.shopguard.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");
    private final By checkoutOverview = By.id("checkout_summary_container");
    private final By completeHeader = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).clear();
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void continueCheckout() {
        driver.findElement(continueButton).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(checkoutOverview),
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ));
    }

    public void finishCheckout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutOverview));
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText().trim();
    }

    public boolean isOverviewDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutOverview)).isDisplayed();
    }

    public boolean isOrderComplete() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).isDisplayed();
    }
}
