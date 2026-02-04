package com.merchant.automation.listeners;

import com.merchant.automation.base.AppiumDriverManager;
import com.merchant.automation.utils.ReportManager;
import com.merchant.automation.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

/**
 * TestNG listener for test execution events and reporting integration.
 */
public class TestListener implements ITestListener, ISuiteListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ISuite suite) {
        logger.info("====== Starting Test Suite: {} ======", suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        logger.info("====== Finished Test Suite: {} ======", suite.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Starting Test: {}", getTestMethodName(result));
        ReportManager.createTest(getTestMethodName(result), result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("PASSED: {}", getTestMethodName(result));
        ReportManager.logPass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("FAILED: {}", getTestMethodName(result));
        logger.error("Failure Reason: ", result.getThrowable());

        // Capture screenshot on failure
        try {
            if (AppiumDriverManager.getDriver() != null) {
                String screenshotPath = ScreenshotUtils.captureScreenshotToFile(
                        AppiumDriverManager.getDriver(),
                        "screenshots/" + getTestMethodName(result) + "_failed");
                ReportManager.logScreenshot(screenshotPath, "Failure Screenshot");
            }
        } catch (Exception e) {
            logger.warn("Failed to capture screenshot: {}", e.getMessage());
        }

        ReportManager.logFail("Test failed: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("SKIPPED: {}", getTestMethodName(result));
        ReportManager.logSkip("Test skipped: " +
                (result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown reason"));
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        logger.warn("PARTIAL PASS: {}", getTestMethodName(result));
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("Starting Test Context: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Finished Test Context: {}", context.getName());
        logger.info("Passed: {}, Failed: {}, Skipped: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    private String getTestMethodName(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
    }
}
