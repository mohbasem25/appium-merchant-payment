package com.merchant.automation.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.merchant.automation.utils.ConfigReader;

import java.time.Duration;
import java.util.List;

/**
 * Base page class providing common page object functionality.
 * All page objects should extend this class.
 */
public abstract class BasePage {
    
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait shortWait;
    
    private static final int DEFAULT_WAIT = 20;
    private static final int SHORT_WAIT = 5;
    
    /**
     * Constructor initializes driver and page elements.
     */
    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        int explicitWait = ConfigReader.getIntProperty("wait.explicit", DEFAULT_WAIT);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(SHORT_WAIT));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    
    // ======================== Wait Methods ========================
    
    /**
     * Wait for element to be visible.
     */
    protected WebElement waitForElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    /**
     * Wait for element to be visible by locator.
     */
    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Wait for element to be clickable.
     */
    protected WebElement waitForElementClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    /**
     * Wait for element to be clickable by locator.
     */
    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Wait for element to be present in DOM.
     */
    protected WebElement waitForElementPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Wait for element to disappear.
     */
    protected boolean waitForElementToDisappear(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    
    /**
     * Wait for text to be present in element.
     */
    protected boolean waitForTextPresent(WebElement element, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }
    
    // ======================== Click Methods ========================
    
    /**
     * Click on element with wait.
     */
    protected void click(WebElement element) {
        waitForElementClickable(element).click();
        logger.debug("Clicked on element: {}", element);
    }
    
    /**
     * Click on element by locator.
     */
    protected void click(By locator) {
        waitForElementClickable(locator).click();
        logger.debug("Clicked on element: {}", locator);
    }
    
    /**
     * Click with retry on failure.
     */
    protected void clickWithRetry(WebElement element, int maxRetries) {
        int attempts = 0;
        while (attempts < maxRetries) {
            try {
                waitForElementClickable(element).click();
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                attempts++;
                logger.warn("Click attempt {} failed, retrying...", attempts);
                sleep(500);
            }
        }
        throw new RuntimeException("Failed to click element after " + maxRetries + " attempts");
    }
    
    // ======================== Input Methods ========================
    
    /**
     * Clear and type text into element.
     */
    protected void type(WebElement element, String text) {
        WebElement el = waitForElementVisible(element);
        el.clear();
        el.sendKeys(text);
        logger.debug("Typed '{}' into element", text);
    }
    
    /**
     * Clear and type text by locator.
     */
    protected void type(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
        logger.debug("Typed '{}' into element: {}", text, locator);
    }
    
    /**
     * Type text without clearing first.
     */
    protected void typeWithoutClear(WebElement element, String text) {
        waitForElementVisible(element).sendKeys(text);
    }
    
    /**
     * Clear text from element.
     */
    protected void clearText(WebElement element) {
        waitForElementVisible(element).clear();
    }
    
    // ======================== Get Methods ========================
    
    /**
     * Get text from element.
     */
    protected String getText(WebElement element) {
        return waitForElementVisible(element).getText();
    }
    
    /**
     * Get text by locator.
     */
    protected String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }
    
    /**
     * Get attribute value from element.
     */
    protected String getAttribute(WebElement element, String attribute) {
        return waitForElementVisible(element).getAttribute(attribute);
    }
    
    // ======================== Verification Methods ========================
    
    /**
     * Check if element is displayed.
     */
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }
    
    /**
     * Check if element is displayed by locator.
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    /**
     * Check if element is displayed with wait.
     */
    protected boolean isElementDisplayedWithWait(WebElement element) {
        try {
            shortWait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    
    /**
     * Check if element is enabled.
     */
    protected boolean isElementEnabled(WebElement element) {
        return waitForElementVisible(element).isEnabled();
    }
    
    /**
     * Check if element is selected.
     */
    protected boolean isElementSelected(WebElement element) {
        return waitForElementVisible(element).isSelected();
    }
    
    // ======================== Scroll Methods ========================
    
    /**
     * Scroll down the screen.
     */
    protected void scrollDown() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.8);
        int endY = (int) (size.getHeight() * 0.2);
        
        performSwipe(startX, startY, startX, endY);
    }
    
    /**
     * Scroll up the screen.
     */
    protected void scrollUp() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.2);
        int endY = (int) (size.getHeight() * 0.8);
        
        performSwipe(startX, startY, startX, endY);
    }
    
    /**
     * Scroll to element.
     */
    protected void scrollToElement(WebElement element, int maxScrolls) {
        int scrollCount = 0;
        while (scrollCount < maxScrolls) {
            if (isElementDisplayed(element)) {
                return;
            }
            scrollDown();
            scrollCount++;
        }
        throw new RuntimeException("Element not found after " + maxScrolls + " scrolls");
    }
    
    /**
     * Perform swipe gesture.
     */
    private void performSwipe(int startX, int startY, int endX, int endY) {
        org.openqa.selenium.interactions.PointerInput finger = 
            new org.openqa.selenium.interactions.PointerInput(
                org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
        
        org.openqa.selenium.interactions.Sequence swipe = 
            new org.openqa.selenium.interactions.Sequence(finger, 0);
        
        swipe.addAction(finger.createPointerMove(Duration.ZERO, 
            org.openqa.selenium.interactions.PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), 
            org.openqa.selenium.interactions.PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(List.of(swipe));
    }
    
    // ======================== Utility Methods ========================
    
    /**
     * Hide keyboard if visible.
     */
    protected void hideKeyboard() {
        try {
            if (isAndroid()) {
                driver.navigate().back();
            } else {
                // For iOS, try tapping outside or use done button
                driver.navigate().back();
            }
        } catch (Exception e) {
            logger.debug("Keyboard not visible or cannot be hidden");
        }
    }
    
    /**
     * Take screenshot.
     */
    protected byte[] takeScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
    
    /**
     * Sleep for specified milliseconds.
     */
    protected void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Get list of elements.
     */
    protected List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }
    
    /**
     * Check if on Android platform.
     */
    protected boolean isAndroid() {
        String platformName = driver.getCapabilities().getPlatformName().toString();
        return platformName.equalsIgnoreCase("android");
    }
    
    /**
     * Check if on iOS platform.
     */
    protected boolean isIOS() {
        String platformName = driver.getCapabilities().getPlatformName().toString();
        return platformName.equalsIgnoreCase("ios");
    }
    
    /**
     * Navigate back.
     */
    protected void navigateBack() {
        driver.navigate().back();
    }
    
    /**
     * Get page source.
     */
    protected String getPageSource() {
        return driver.getPageSource();
    }
}
