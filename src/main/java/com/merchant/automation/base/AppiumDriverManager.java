package com.merchant.automation.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.merchant.automation.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.Map;

/**
 * Manages Appium driver lifecycle for Android and iOS platforms.
 * Implements thread-safe driver management for parallel test execution.
 */
public class AppiumDriverManager {
    
    private static final Logger logger = LogManager.getLogger(AppiumDriverManager.class);
    private static final ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();
    private static final String CAPABILITIES_FILE = "config/appium-capabilities.json";
    
    private AppiumDriverManager() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Get the current thread's driver instance.
     * @return AppiumDriver instance for the current thread
     */
    public static AppiumDriver getDriver() {
        return driverThreadLocal.get();
    }
    
    /**
     * Initialize driver based on platform and capability set.
     * @param platform Platform name (android/ios)
     * @param capabilitySet Capability set name from JSON config
     */
    public static void initializeDriver(String platform, String capabilitySet) {
        try {
            String appiumUrl = ConfigReader.getProperty("appium.server.url");
            URL serverUrl = new URL(appiumUrl);
            
            JsonNode capabilities = loadCapabilities(capabilitySet);
            
            AppiumDriver driver;
            if (platform.equalsIgnoreCase("android")) {
                driver = createAndroidDriver(serverUrl, capabilities);
            } else if (platform.equalsIgnoreCase("ios")) {
                driver = createIOSDriver(serverUrl, capabilities);
            } else {
                throw new IllegalArgumentException("Unsupported platform: " + platform);
            }
            
            configureTimeouts(driver);
            driverThreadLocal.set(driver);
            logger.info("Driver initialized successfully for platform: {} with capability set: {}", 
                       platform, capabilitySet);
            
        } catch (Exception e) {
            logger.error("Failed to initialize driver: {}", e.getMessage());
            throw new RuntimeException("Driver initialization failed", e);
        }
    }
    
    /**
     * Initialize driver with default capability set based on platform.
     * @param platform Platform name (android/ios)
     */
    public static void initializeDriver(String platform) {
        initializeDriver(platform, platform);
    }
    
    /**
     * Create Android driver with UiAutomator2 options.
     */
    private static AndroidDriver createAndroidDriver(URL serverUrl, JsonNode capabilities) {
        UiAutomator2Options options = new UiAutomator2Options();
        
        Iterator<Map.Entry<String, JsonNode>> fields = capabilities.fields();
        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> field = fields.next();
            String key = field.getKey();
            JsonNode value = field.getValue();
            
            if (value.isTextual()) {
                options.setCapability(key, value.asText());
            } else if (value.isBoolean()) {
                options.setCapability(key, value.asBoolean());
            } else if (value.isInt()) {
                options.setCapability(key, value.asInt());
            } else if (value.isLong()) {
                options.setCapability(key, value.asLong());
            }
        }
        
        logger.info("Creating Android driver with UiAutomator2");
        return new AndroidDriver(serverUrl, options);
    }
    
    /**
     * Create iOS driver with XCUITest options.
     */
    private static IOSDriver createIOSDriver(URL serverUrl, JsonNode capabilities) {
        XCUITestOptions options = new XCUITestOptions();
        
        Iterator<Map.Entry<String, JsonNode>> fields = capabilities.fields();
        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> field = fields.next();
            String key = field.getKey();
            JsonNode value = field.getValue();
            
            if (value.isTextual()) {
                options.setCapability(key, value.asText());
            } else if (value.isBoolean()) {
                options.setCapability(key, value.asBoolean());
            } else if (value.isInt()) {
                options.setCapability(key, value.asInt());
            } else if (value.isLong()) {
                options.setCapability(key, value.asLong());
            }
        }
        
        logger.info("Creating iOS driver with XCUITest");
        return new IOSDriver(serverUrl, options);
    }
    
    /**
     * Load capabilities from JSON file.
     */
    private static JsonNode loadCapabilities(String capabilitySet) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File file = new File(CAPABILITIES_FILE);
            JsonNode root = mapper.readTree(file);
            
            JsonNode capabilities = root.get(capabilitySet);
            if (capabilities == null) {
                throw new IllegalArgumentException("Capability set not found: " + capabilitySet);
            }
            
            return capabilities;
        } catch (Exception e) {
            logger.error("Failed to load capabilities: {}", e.getMessage());
            throw new RuntimeException("Failed to load capabilities from " + CAPABILITIES_FILE, e);
        }
    }
    
    /**
     * Configure implicit and explicit wait timeouts.
     */
    private static void configureTimeouts(AppiumDriver driver) {
        int implicitWait = ConfigReader.getIntProperty("wait.implicit", 10);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
    }
    
    /**
     * Quit driver and remove from thread local.
     */
    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                logger.info("Driver quit successfully");
            } catch (Exception e) {
                logger.error("Error quitting driver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }
    
    /**
     * Check if driver is active.
     */
    public static boolean isDriverActive() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver == null) {
            return false;
        }
        try {
            driver.getSessionId();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get Android driver instance.
     */
    public static AndroidDriver getAndroidDriver() {
        AppiumDriver driver = getDriver();
        if (driver instanceof AndroidDriver) {
            return (AndroidDriver) driver;
        }
        throw new IllegalStateException("Current driver is not an Android driver");
    }
    
    /**
     * Get iOS driver instance.
     */
    public static IOSDriver getIOSDriver() {
        AppiumDriver driver = getDriver();
        if (driver instanceof IOSDriver) {
            return (IOSDriver) driver;
        }
        throw new IllegalStateException("Current driver is not an iOS driver");
    }
}
