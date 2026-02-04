package com.merchant.automation.utils;

import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot utility for capturing screenshots during test execution.
 */
public class ScreenshotUtils {
    
    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);
    
    private ScreenshotUtils() {
        // Private constructor
    }
    
    /**
     * Capture screenshot and save to file.
     * @param driver AppiumDriver instance
     * @param screenshotName Name for the screenshot
     * @return Path to the saved screenshot
     */
    public static String captureScreenshot(AppiumDriver driver, String screenshotName) {
        String screenshotDir = ConfigReader.getProperty("report.screenshot.path", "./reports/screenshots");
        
        // Create directory if not exists
        File dir = new File(screenshotDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = sanitizeFileName(screenshotName) + "_" + timestamp + ".png";
        String filePath = screenshotDir + "/" + fileName;
        
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);
            logger.info("Screenshot saved: {}", filePath);
            return filePath;
        } catch (IOException e) {
            logger.error("Failed to save screenshot: {}", e.getMessage());
            throw new RuntimeException("Failed to save screenshot", e);
        }
    }
    
    /**
     * Capture screenshot as Base64 string.
     * @param driver AppiumDriver instance
     * @return Base64 encoded screenshot string
     */
    public static String captureScreenshotAsBase64(AppiumDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }
    
    /**
     * Capture screenshot as byte array.
     * @param driver AppiumDriver instance
     * @return Screenshot as byte array
     */
    public static byte[] captureScreenshotAsBytes(AppiumDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
    
    /**
     * Capture and save screenshot with custom path.
     */
    public static String captureScreenshot(AppiumDriver driver, String screenshotName, String customPath) {
        File dir = new File(customPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = sanitizeFileName(screenshotName) + "_" + timestamp + ".png";
        String filePath = customPath + "/" + fileName;
        
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);
            logger.info("Screenshot saved: {}", filePath);
            return filePath;
        } catch (IOException e) {
            logger.error("Failed to save screenshot: {}", e.getMessage());
            throw new RuntimeException("Failed to save screenshot", e);
        }
    }
    
    /**
     * Sanitize filename by removing invalid characters.
     */
    private static String sanitizeFileName(String fileName) {
        return fileName.replaceAll("[^a-zA-Z0-9_-]", "_");
    }
    
    /**
     * Capture screenshot to file (alias for TestListener compatibility).
     */
    public static String captureScreenshotToFile(AppiumDriver driver, String screenshotName) {
        return captureScreenshot(driver, screenshotName);
    }
}
