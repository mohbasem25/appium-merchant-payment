package com.merchant.automation.utils;

import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

/**
 * Advanced wait utilities for handling various synchronization scenarios.
 */
public class WaitUtils {
    
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    
    private WaitUtils() {
        // Private constructor
    }
    
    // ======================== Standard Waits ========================
    
    /**
     * Wait for element to be visible.
     */
    public static WebElement waitForVisible(AppiumDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Wait for element to be visible with default timeout.
     */
    public static WebElement waitForVisible(AppiumDriver driver, By locator) {
        int timeout = ConfigReader.getIntProperty("wait.explicit", 20);
        return waitForVisible(driver, locator, timeout);
    }
    
    /**
     * Wait for element to be clickable.
     */
    public static WebElement waitForClickable(AppiumDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Wait for element to be clickable with default timeout.
     */
    public static WebElement waitForClickable(AppiumDriver driver, By locator) {
        int timeout = ConfigReader.getIntProperty("wait.explicit", 20);
        return waitForClickable(driver, locator, timeout);
    }
    
    /**
     * Wait for element to be present in DOM.
     */
    public static WebElement waitForPresence(AppiumDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Wait for element to disappear.
     */
    public static boolean waitForInvisibility(AppiumDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    
    // ======================== Text Waits ========================
    
    /**
     * Wait for specific text to be present in element.
     */
    public static boolean waitForTextPresent(AppiumDriver driver, By locator, String text, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }
    
    /**
     * Wait for element text to match exactly.
     */
    public static boolean waitForTextMatch(AppiumDriver driver, WebElement element, String expectedText, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                try {
                    return element.getText().equals(expectedText);
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            }
        });
    }
    
    /**
     * Wait for element text to contain specific substring.
     */
    public static boolean waitForTextContains(AppiumDriver driver, WebElement element, String text, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                try {
                    return element.getText().contains(text);
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            }
        });
    }
    
    // ======================== Fluent Waits ========================
    
    /**
     * Create a fluent wait with custom polling interval.
     */
    public static <T> T fluentWait(AppiumDriver driver, Function<WebDriver, T> condition, 
                                   int timeoutSeconds, int pollingMillis) {
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
            .withTimeout(Duration.ofSeconds(timeoutSeconds))
            .pollingEvery(Duration.ofMillis(pollingMillis))
            .ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class);
        
        return wait.until(condition);
    }
    
    /**
     * Wait for custom condition with fluent wait.
     */
    public static boolean waitForCondition(AppiumDriver driver, ExpectedCondition<Boolean> condition, 
                                          int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        try {
            return wait.until(condition);
        } catch (TimeoutException e) {
            return false;
        }
    }
    
    // ======================== Loading Waits ========================
    
    /**
     * Wait for loading indicator to disappear.
     */
    public static void waitForLoadingComplete(AppiumDriver driver, By loadingIndicator, int timeoutSeconds) {
        logger.debug("Waiting for loading to complete...");
        waitForInvisibility(driver, loadingIndicator, timeoutSeconds);
    }
    
    /**
     * Wait for page to be stable (no DOM changes).
     */
    public static void waitForPageStable(AppiumDriver driver, int stableDurationMillis) {
        String previousSource = null;
        long startTime = System.currentTimeMillis();
        long stableStartTime = 0;
        
        while (System.currentTimeMillis() - startTime < 30000) { // Max 30 seconds
            String currentSource = driver.getPageSource();
            
            if (currentSource.equals(previousSource)) {
                if (stableStartTime == 0) {
                    stableStartTime = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - stableStartTime >= stableDurationMillis) {
                    logger.debug("Page stable for {} ms", stableDurationMillis);
                    return;
                }
            } else {
                stableStartTime = 0;
                previousSource = currentSource;
            }
            
            sleep(100);
        }
    }
    
    // ======================== Element Count Waits ========================
    
    /**
     * Wait for specific number of elements.
     */
    public static boolean waitForElementCount(AppiumDriver driver, By locator, int expectedCount, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        try {
            wait.until(ExpectedConditions.numberOfElementsToBe(locator, expectedCount));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    
    /**
     * Wait for at least specified number of elements.
     */
    public static boolean waitForMinElementCount(AppiumDriver driver, By locator, int minCount, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return driver.findElements(locator).size() >= minCount;
            }
        });
    }
    
    // ======================== Attribute Waits ========================
    
    /**
     * Wait for element attribute to have specific value.
     */
    public static boolean waitForAttributeValue(AppiumDriver driver, WebElement element, 
                                                String attribute, String value, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.attributeToBe(element, attribute, value));
    }
    
    /**
     * Wait for element attribute to contain specific value.
     */
    public static boolean waitForAttributeContains(AppiumDriver driver, By locator, 
                                                   String attribute, String value, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.attributeContains(locator, attribute, value));
    }
    
    // ======================== Utility ========================
    
    /**
     * Simple sleep.
     */
    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Check if element exists without waiting.
     */
    public static boolean isElementPresent(AppiumDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
