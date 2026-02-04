package com.merchant.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Report manager for ExtentReports integration.
 */
public class ReportManager {
    
    private static final Logger logger = LogManager.getLogger(ReportManager.class);
    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>();
    private static String reportPath;
    
    private ReportManager() {
        // Private constructor
    }
    
    /**
     * Initialize ExtentReports.
     */
    public static void initializeReport(String suiteName) {
        if (extentReports == null) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String reportDir = ConfigReader.getProperty("report.path", "./reports");
            
            // Create report directory if not exists
            File dir = new File(reportDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            reportPath = reportDir + "/TestReport_" + timestamp + ".html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("Merchant Payment Automation Report");
            sparkReporter.config().setReportName(suiteName);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            sparkReporter.config().setEncoding("UTF-8");
            
            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            
            // Add system/environment info
            extentReports.setSystemInfo("Platform", ConfigReader.getPlatform());
            extentReports.setSystemInfo("Environment", ConfigReader.getEnvironment());
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("User", System.getProperty("user.name"));
            
            logger.info("ExtentReports initialized. Report will be saved to: {}", reportPath);
        }
    }
    
    /**
     * Create a new test in the report.
     */
    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = extentReports.createTest(testName, description);
        extentTestThreadLocal.set(test);
        return test;
    }
    
    /**
     * Create a new test with just name.
     */
    public static ExtentTest createTest(String testName) {
        return createTest(testName, "");
    }
    
    /**
     * Get current thread's ExtentTest.
     */
    public static ExtentTest getTest() {
        return extentTestThreadLocal.get();
    }
    
    /**
     * Create a node (child test) under current test.
     */
    public static ExtentTest createNode(String nodeName) {
        ExtentTest parentTest = extentTestThreadLocal.get();
        if (parentTest != null) {
            return parentTest.createNode(nodeName);
        }
        return createTest(nodeName);
    }
    
    /**
     * Flush the report (write to file).
     */
    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
            logger.info("Report flushed to: {}", reportPath);
        }
    }
    
    /**
     * Get report path.
     */
    public static String getReportPath() {
        return reportPath;
    }
    
    /**
     * Remove thread local test.
     */
    public static void removeTest() {
        extentTestThreadLocal.remove();
    }
    
    /**
     * Log pass status.
     */
    public static void logPass(String message) {
        ExtentTest test = getTest();
        if (test != null) {
            test.pass(message);
        }
    }
    
    /**
     * Log fail status.
     */
    public static void logFail(String message) {
        ExtentTest test = getTest();
        if (test != null) {
            test.fail(message);
        }
    }
    
    /**
     * Log skip status.
     */
    public static void logSkip(String message) {
        ExtentTest test = getTest();
        if (test != null) {
            test.skip(message);
        }
    }
    
    /**
     * Log screenshot.
     */
    public static void logScreenshot(String screenshotPath, String title) {
        ExtentTest test = getTest();
        if (test != null && screenshotPath != null) {
            try {
                test.addScreenCaptureFromPath(screenshotPath, title);
            } catch (Exception e) {
                logger.warn("Failed to add screenshot to report: {}", e.getMessage());
            }
        }
    }
}
