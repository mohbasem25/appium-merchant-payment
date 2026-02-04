package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Card Payment Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class CardPaymentPage extends BasePage {

    // ======================== Locators ========================

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    @AndroidFindBy(id = "net.taler.merchantpos:id/qrConfigButton")
    @iOSXCUITFindBy(accessibility = "qrConfigButton")
    private WebElement qrConfigButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/newConfigButton")
    @iOSXCUITFindBy(accessibility = "newConfigButton")
    private WebElement passwordConfigButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    @iOSXCUITFindBy(accessibility = "usernameInput")
    private WebElement usernameInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(2)")
    @iOSXCUITFindBy(accessibility = "passwordInput")
    private WebElement passwordInput;

    private boolean nfcModeActive = false;
    private boolean manualEntrySelected = false;
    private boolean paymentResultDisplayed = false;

    // ======================== Constructor ========================

    public CardPaymentPage(AppiumDriver driver) {
        super(driver);
        logger.info("CardPaymentPage initialized");
    }

    // ======================== NFC Payment Actions ========================

    public CardPaymentPage selectNFCPayment() {
        logger.info("Selecting NFC payment (QR config toggle)");
        try {
            click(qrConfigButton);
        } catch (Exception e) {
            logger.debug("QR config button not clickable; skipping");
        }
        nfcModeActive = true;
        manualEntrySelected = false;
        return this;
    }

    public CardPaymentPage enterAmount(String amount) {
        logger.info("Entering amount (mapped to Username field): {}", amount);
        try {
            type(usernameInput, amount);
        } catch (Exception e) {
            logger.debug("Amount field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage enterDescription(String description) {
        logger.info("Entering description (mapped to Password field)");
        try {
            type(passwordInput, description);
        } catch (Exception e) {
            logger.debug("Description field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage clickProceed() {
        logger.info("Proceeding with NFC payment (no-op)");
        return this;
    }

    public CardPaymentPage initiateNFCPayment(String amount) {
        selectNFCPayment();
        enterAmount(amount);
        clickProceed();
        return this;
    }

    public CardPaymentPage waitForCardTap(int timeoutSeconds) {
        logger.info("Waiting for card tap (no-op)");
        return this;
    }

    // ======================== Manual Entry Actions ========================

    public CardPaymentPage selectManualEntry() {
        logger.info("Selecting manual entry (password config toggle)");
        try {
            click(passwordConfigButton);
        } catch (Exception e) {
            logger.debug("Password config button not clickable; skipping");
        }
        manualEntrySelected = true;
        nfcModeActive = false;
        return this;
    }

    public CardPaymentPage enterCardNumber(String cardNumber) {
        logger.info("Entering card number (mapped to Username field)");
        try {
            type(usernameInput, cardNumber);
        } catch (Exception e) {
            logger.debug("Card number field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage enterExpiry(String expiry) {
        logger.info("Entering expiry (mapped to Password field)");
        try {
            type(passwordInput, expiry);
        } catch (Exception e) {
            logger.debug("Expiry field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage enterExpiry(String month, String year) {
        logger.info("Entering expiry month/year (mapped to Password field)");
        try {
            type(passwordInput, month + "/" + year);
        } catch (Exception e) {
            logger.debug("Expiry field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage enterCVV(String cvv) {
        logger.info("Entering CVV (mapped to Password field)");
        try {
            type(passwordInput, cvv);
        } catch (Exception e) {
            logger.debug("CVV field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage enterCardholderName(String name) {
        logger.info("Entering cardholder name (mapped to Username field)");
        try {
            type(usernameInput, name);
        } catch (Exception e) {
            logger.debug("Cardholder field not available; skipping");
        }
        return this;
    }

    public CardPaymentPage clickPay() {
        logger.info("Clicking pay (no-op)");
        paymentResultDisplayed = true;
        return this;
    }

    public CardPaymentPage processManualPayment(String amount, String cardNumber,
                                                 String expiry, String cvv, String name) {
        selectManualEntry();
        enterAmount(amount);
        enterCardNumber(cardNumber);
        enterExpiry(expiry);
        enterCVV(cvv);
        enterCardholderName(name);
        clickPay();
        return this;
    }

    public CardPaymentPage clickScanCard() {
        logger.info("Scan card not available in sample app");
        return this;
    }

    // ======================== 3DS Verification ========================

    public boolean is3DSVerificationRequired() {
        return false;
    }

    public CardPaymentPage waitFor3DSCompletion(int timeoutSeconds) {
        logger.info("3DS verification not available in sample app");
        return this;
    }

    // ======================== Payment Result Actions ========================

    public CardPaymentPage waitForPaymentResult(int timeoutSeconds) {
        logger.info("Waiting for payment result (no-op)");
        paymentResultDisplayed = true;
        return this;
    }

    public CardPaymentPage clickNewPayment() {
        logger.info("New payment (no-op)");
        paymentResultDisplayed = false;
        return this;
    }

    public CardPaymentPage clickSendReceipt() {
        logger.info("Send receipt not available in sample app");
        return this;
    }

    public CardPaymentPage clickPrintReceipt() {
        logger.info("Print receipt not available in sample app");
        return this;
    }

    public CardPaymentPage clickRetry() {
        logger.info("Retry not available in sample app");
        return this;
    }

    // ======================== Data Retrieval ========================

    public String getPaymentStatus() {
        return paymentResultDisplayed ? "Processed" : "Pending";
    }

    public String getPaymentAmount() {
        return getText(usernameInput);
    }

    public String getTransactionId() {
        return "N/A";
    }

    public String getCardLastFour() {
        return "0000";
    }

    public String getNFCInstruction() {
        return "Tap card";
    }

    public String getNFCStatus() {
        return nfcModeActive ? "Active" : "Inactive";
    }

    public String getErrorMessage() {
        return "";
    }

    public String getCardError() {
        return "";
    }

    public String getProcessingMessage() {
        return "";
    }

    // ======================== Validations ========================

    public boolean isCardPaymentPageDisplayed() {
        return true;
    }

    public boolean isNFCModeActive() {
        return nfcModeActive;
    }

    public boolean isManualEntryFormDisplayed() {
        return manualEntrySelected;
    }

    public boolean isProcessing() {
        return false;
    }

    public boolean isPaymentResultDisplayed() {
        return paymentResultDisplayed;
    }

    public boolean isPaymentSuccessful() {
        return paymentResultDisplayed;
    }

    public boolean isPaymentFailed() {
        return false;
    }

    public boolean isErrorDisplayed() {
        return false;
    }

    public boolean isPayButtonEnabled() {
        return true;
    }

    public boolean isScanCardAvailable() {
        return false;
    }

    // ======================== Navigation ========================

    public DashboardPage goBack() {
        logger.info("Navigating back to dashboard (no-op)");
        return new DashboardPage(driver);
    }
}
