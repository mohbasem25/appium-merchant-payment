package com.merchant.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Utility class for managing test data from JSON files.
 */
public class TestDataUtils {
    
    private static final Logger logger = LogManager.getLogger(TestDataUtils.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final String TEST_DATA_PATH = "test-data/";
    
    private TestDataUtils() {
        // Private constructor
    }
    
    /**
     * Load test data from JSON file.
     * @param fileName Name of the JSON file
     * @return JsonNode representing the data
     */
    public static JsonNode loadTestData(String fileName) {
        try {
            String filePath = TEST_DATA_PATH + fileName;
            return objectMapper.readTree(new File(filePath));
        } catch (IOException e) {
            logger.error("Failed to load test data from: {}", fileName);
            throw new RuntimeException("Failed to load test data", e);
        }
    }
    
    /**
     * Get specific data object by key.
     */
    public static JsonNode getTestData(String fileName, String key) {
        JsonNode data = loadTestData(fileName);
        return data.get(key);
    }
    
    /**
     * Get test data as specific class type.
     */
    public static <T> T getTestDataAs(String fileName, String key, Class<T> clazz) {
        try {
            JsonNode data = getTestData(fileName, key);
            return objectMapper.treeToValue(data, clazz);
        } catch (Exception e) {
            logger.error("Failed to convert test data to class: {}", clazz.getName());
            throw new RuntimeException("Failed to convert test data", e);
        }
    }
    
    /**
     * Get list of test data items.
     */
    public static <T> List<T> getTestDataList(String fileName, String key, Class<T> clazz) {
        try {
            JsonNode data = getTestData(fileName, key);
            List<T> list = new ArrayList<>();
            if (data.isArray()) {
                for (JsonNode node : data) {
                    list.add(objectMapper.treeToValue(node, clazz));
                }
            }
            return list;
        } catch (Exception e) {
            logger.error("Failed to get test data list");
            throw new RuntimeException("Failed to get test data list", e);
        }
    }
    
    /**
     * Get merchant credentials.
     */
    public static JsonNode getMerchantCredentials(String merchantType) {
        return getTestData("merchants.json", merchantType);
    }
    
    /**
     * Get test card data.
     */
    public static JsonNode getTestCard(String cardType) {
        return getTestData("test-cards.json", cardType);
    }
    
    /**
     * Get transaction data.
     */
    public static JsonNode getTransactionData(String transactionType) {
        return getTestData("transactions.json", transactionType);
    }
    
    /**
     * Get string value from test data.
     */
    public static String getString(JsonNode node, String field) {
        JsonNode fieldNode = node.get(field);
        return fieldNode != null ? fieldNode.asText() : null;
    }
    
    /**
     * Get int value from test data.
     */
    public static int getInt(JsonNode node, String field) {
        JsonNode fieldNode = node.get(field);
        return fieldNode != null ? fieldNode.asInt() : 0;
    }
    
    /**
     * Get double value from test data.
     */
    public static double getDouble(JsonNode node, String field) {
        JsonNode fieldNode = node.get(field);
        return fieldNode != null ? fieldNode.asDouble() : 0.0;
    }
    
    /**
     * Get boolean value from test data.
     */
    public static boolean getBoolean(JsonNode node, String field) {
        JsonNode fieldNode = node.get(field);
        return fieldNode != null && fieldNode.asBoolean();
    }
    
    /**
     * Get all keys from a JSON node.
     */
    public static List<String> getKeys(JsonNode node) {
        List<String> keys = new ArrayList<>();
        Iterator<String> fieldNames = node.fieldNames();
        while (fieldNames.hasNext()) {
            keys.add(fieldNames.next());
        }
        return keys;
    }
}
