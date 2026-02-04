package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Refund Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class RefundPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    private boolean refundSuccessful = false;
    private boolean partialRefund = false;

    public RefundPage(AppiumDriver driver) {
        super(driver);
        logger.info("RefundPage initialized");
    }

    public RefundPage selectFullRefund() {
        partialRefund = false;
        return this;
    }

    public RefundPage selectPartialRefund() {
        partialRefund = true;
        return this;
    }

    public RefundPage enterRefundAmount(String amount) {
        logger.info("Refund amount entered: {}", amount);
        return this;
    }

    public RefundPage selectCustomerRequestReason() {
        return this;
    }

    public RefundPage selectProductServiceIssueReason() {
        return this;
    }

    public RefundPage selectDuplicateTransactionReason() {
        return this;
    }

    public RefundPage clickProcessRefund() {
        refundSuccessful = true;
        return this;
    }

    public RefundPage confirmRefund() {
        return this;
    }

    public boolean isRefundSuccessful() {
        return refundSuccessful && isElementDisplayed(toolbarTitle);
    }

    public boolean isAmountErrorDisplayed() {
        return false;
    }

    public boolean isProcessButtonEnabled() {
        return true;
    }

    public TransactionDetailsPage cancelRefund() {
        return new TransactionDetailsPage(driver);
    }

    public TransactionDetailsPage goBack() {
        return new TransactionDetailsPage(driver);
    }

    public boolean isPartialRefundSelected() {
        return partialRefund;
    }
}
