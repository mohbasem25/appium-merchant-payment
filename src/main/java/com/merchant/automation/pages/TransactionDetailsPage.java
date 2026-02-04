package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Transaction Details Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class TransactionDetailsPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    public TransactionDetailsPage(AppiumDriver driver) {
        super(driver);
        logger.info("TransactionDetailsPage initialized");
    }

    public boolean isTransactionDetailsDisplayed() {
        return true;
    }

    public String getTransactionId() {
        return "N/A";
    }

    public boolean isRefundAvailable() {
        return false;
    }

    public RefundPage initiateRefund() {
        return new RefundPage(driver);
    }

    public boolean isVoidAvailable() {
        return false;
    }

    public void voidTransaction() {
        logger.info("Void transaction not available in sample app");
    }

    public DashboardPage goBack() {
        return new DashboardPage(driver);
    }
}
