package com.merchant.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration reader utility for loading and accessing properties.
 */
public class ConfigReader {
    
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static final String CONFIG_FILE = "config/config.properties";
    private static Properties properties;
    
    private ConfigReader() {
        // Private constructor
    }
    
    /**
     * Load configuration from properties file.
     */
    public static void loadConfig() {
        loadConfig(CONFIG_FILE);
    }
    
    /**
     * Load configuration from specified file.
     */
    public static void loadConfig(String filePath) {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
            logger.info("Configuration loaded from: {}", filePath);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", filePath);
            throw new RuntimeException("Failed to load configuration", e);
        }
    }
    
    /**
     * Get string property.
     */
    public static String getProperty(String key) {
        if (properties == null) {
            loadConfig();
        }
        
        // Check system property first, then config file
        String value = System.getProperty(key);
        if (value == null) {
            value = properties.getProperty(key);
        }
        
        if (value == null) {
            logger.warn("Property not found: {}", key);
        }
        return value;
    }
    
    /**
     * Get string property with default value.
     */
    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }
    
    /**
     * Get integer property.
     */
    public static int getIntProperty(String key) {
        String value = getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property not found: " + key);
        }
        return Integer.parseInt(value);
    }
    
    /**
     * Get integer property with default value.
     */
    public static int getIntProperty(String key, int defaultValue) {
        try {
            String value = getProperty(key);
            return value != null ? Integer.parseInt(value) : defaultValue;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    /**
     * Get boolean property.
     */
    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
    
    /**
     * Get boolean property with default value.
     */
    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    /**
     * Get long property.
     */
    public static long getLongProperty(String key, long defaultValue) {
        try {
            String value = getProperty(key);
            return value != null ? Long.parseLong(value) : defaultValue;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    /**
     * Get environment-specific property.
     */
    public static String getEnvProperty(String key) {
        String env = getProperty("env", "staging");
        return getProperty(key + "." + env);
    }
    
    /**
     * Get current environment.
     */
    public static String getEnvironment() {
        return getProperty("env", "staging");
    }
    
    /**
     * Get current platform.
     */
    public static String getPlatform() {
        return getProperty("platform", "android");
    }
}
