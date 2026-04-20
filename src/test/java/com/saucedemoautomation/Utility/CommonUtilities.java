package com.saucedemoautomation.Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;

/**
 * CommonUtilities provides common helper methods for test automation
 */
public class CommonUtilities {

    private WebDriver driver;
    private WebDriverWait wait;

    public CommonUtilities(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, SauceDemoTestData.DEFAULT_WAIT_TIME);
    }

    /**
     * Wait for element to be visible and clickable, then click
     */
    public void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    /**
     * Wait for element to be visible and get text
     */
    public String getText(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    /**
     * Wait for element to be visible and send keys
     */
    public void sendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Check if element is displayed
     */
    public boolean isElementDisplayed(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get element count
     */
    public int getElementCount(By locator) {
        try {
            return driver.findElements(locator).size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Wait for element to disappear
     */
    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Scroll to element
     */
    public void scrollToElement(WebElement element) {
        org.openqa.selenium.JavascriptExecutor js =
            (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Wait with custom timeout
     */
    public void waitForElementWithTimeout(By locator, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, timeoutInSeconds);
        customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Get attribute value
     */
    public String getAttribute(By locator, String attributeName) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getAttribute(attributeName);
    }
}

