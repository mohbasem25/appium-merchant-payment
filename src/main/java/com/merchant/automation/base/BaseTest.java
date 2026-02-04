package com.merchant.automation.base;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.merchant.automation.utils.ConfigReader;
import com.merchant.automation.utils.ReportManager;
import com.merchant.automation.utils.ScreenshotUtils;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * Base test class providing common setup and teardown functionality.
 * All test classes should extend this class.
 */
public abstract class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected AppiumDriver driver;
    protected ExtentTest extentTest;

    protected String platform;
    protected String environment;

    /**
     * Suite-level setup - runs once before all tests in the suite.
     */
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite(ITestContext context) {
        logger.info("=== Starting Test Suite: {} ===", context.getSuite().getName());

        ConfigReader.loadConfig();
        ReportManager.initializeReport(context.getSuite().getName());

        logger.info("Configuration loaded. Environment: {}",
                ConfigReader.getProperty("env"));
    }

    /**
     * Class-level setup - initializes driver once per test class.
     */
    @BeforeClass(alwaysRun = true)
    @Parameters({"platform", "environment"})
    public void beforeClass(@Optional("android") String platform,
                            @Optional("staging") String environment) {
        this.platform = platform;
        this.environment = environment;

        if (!AppiumDriverManager.isDriverActive()) {
            logger.info("Initializing driver for class on platform: {}", platform);
            AppiumDriverManager.initializeDriver(platform);
        }
        driver = AppiumDriverManager.getDriver();
    }

    /**
     * Test-level setup - runs before each test method.
     */
    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        extentTest = ReportManager.createTest(testName, testDescription);
        extentTest.assignCategory(getClass().getSimpleName());
        extentTest.assignDevice(platform);

        logger.info("Starting test: {} on platform: {}", testName, platform);

        if (!AppiumDriverManager.isDriverActive()) {
            AppiumDriverManager.initializeDriver(platform);
        }
        driver = AppiumDriverManager.getDriver();
        extentTest.log(Status.INFO, "Driver ready for platform: " + platform);
    }

    /**
     * Test-level teardown - runs after each test method.
     */
    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                extentTest.log(Status.PASS, "Test PASSED: " + testName);
                logger.info("Test PASSED: {}", testName);
                break;

            case ITestResult.FAILURE:
                extentTest.log(Status.FAIL, "Test FAILED: " + testName);
                extentTest.log(Status.FAIL, result.getThrowable());

                if (ConfigReader.getBooleanProperty("test.screenshot.on.failure", true)) {
                    captureScreenshotOnFailure(testName);
                }
                logger.error("Test FAILED: {} - {}", testName, result.getThrowable().getMessage());
                break;

            case ITestResult.SKIP:
                extentTest.log(Status.SKIP, "Test SKIPPED: " + testName);
                logger.warn("Test SKIPPED: {}", testName);
                break;
        }
    }

    /**
     * Class-level teardown - quits driver after all tests in the class.
     */
    @AfterClass(alwaysRun = true)
    public void afterClass() {
        AppiumDriverManager.quitDriver();
        logger.info("Driver quit for class: {}", getClass().getSimpleName());
    }

    /**
     * Suite-level teardown - runs once after all tests in the suite.
     */
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        ReportManager.flushReport();
        logger.info("=== Test Suite Completed ===");
    }

    /**
     * Capture screenshot on test failure.
     */
    private void captureScreenshotOnFailure(String testName) {
        try {
            String screenshotPath = ScreenshotUtils.captureScreenshot(driver, testName);
            extentTest.addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
            logger.info("Screenshot captured for failed test: {}", testName);
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: {}", e.getMessage());
        }
    }

    protected void logInfo(String message) {
        logger.info(message);
        if (extentTest != null) {
            extentTest.log(Status.INFO, message);
        }
    }

    protected void logStep(String stepDescription) {
        logger.info("STEP: {}", stepDescription);
        if (extentTest != null) {
            extentTest.log(Status.INFO, "<b>Step:</b> " + stepDescription);
        }
    }

    protected void logValidationPass(String validationDescription) {
        logger.info("VALIDATION PASSED: {}", validationDescription);
        if (extentTest != null) {
            extentTest.log(Status.PASS, "<b>Validation:</b> " + validationDescription);
        }
    }

    protected void logValidationFail(String validationDescription) {
        logger.error("VALIDATION FAILED: {}", validationDescription);
        if (extentTest != null) {
            extentTest.log(Status.FAIL, "<b>Validation:</b> " + validationDescription);
        }
    }

    protected String getPlatform() {
        return platform;
    }

    protected boolean isAndroid() {
        return "android".equalsIgnoreCase(platform);
    }

    protected boolean isIOS() {
        return "ios".equalsIgnoreCase(platform);
    }
}
