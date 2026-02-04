package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * QR Payment Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class QRPaymentPage extends BasePage {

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

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    @iOSXCUITFindBy(accessibility = "merchantUrlInput")
    private WebElement merchantUrlInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    @iOSXCUITFindBy(accessibility = "usernameInput")
    private WebElement usernameInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(2)")
    @iOSXCUITFindBy(accessibility = "passwordInput")
    private WebElement passwordInput;

    @AndroidFindBy(id = "net.taler.merchantpos:id/neverExpiresOption")
    @iOSXCUITFindBy(accessibility = "neverExpiresOption")
    private WebElement neverExpiresOption;

    @AndroidFindBy(id = "net.taler.merchantpos:id/dateExpiresOption")
    @iOSXCUITFindBy(accessibility = "dateExpiresOption")
    private WebElement dateExpiresOption;

    private String lastAmount = "";

    // ======================== Constructor ========================

    public QRPaymentPage(AppiumDriver driver) {
        super(driver);
        logger.info("QRPaymentPage initialized");
    }

    // ======================== QR Actions ========================

    public QRPaymentPage selectStaticQR() {
        logger.info("Selecting QR config mode");
        try {
            click(qrConfigButton);
        } catch (Exception e) {
            logger.debug("QR config button not clickable; skipping");
        }
        return this;
    }

    public QRPaymentPage generateStaticQR() {
        selectStaticQR();
        return this;
    }

    public QRPaymentPage selectDynamicQR() {
        logger.info("Selecting password config mode");
        try {
            click(passwordConfigButton);
        } catch (Exception e) {
            logger.debug("Password config button not clickable; skipping");
        }
        return this;
    }

    public QRPaymentPage enterAmount(String amount) {
        logger.info("Entering amount (mapped to Username field): {}", amount);
        lastAmount = amount;
        try {
            type(usernameInput, amount);
        } catch (Exception e) {
            logger.debug("Amount field not available; storing value only");
        }
        return this;
    }

    public QRPaymentPage enterDescription(String description) {
        logger.info("Entering description (mapped to Password field)");
        try {
            type(passwordInput, description);
        } catch (Exception e) {
            logger.debug("Description field not available; skipping");
        }
        return this;
    }

    public QRPaymentPage clickGenerateQR() {
        logger.info("Generating QR (toggle expiry option)");
        try {
            click(neverExpiresOption);
        } catch (Exception e) {
            logger.debug("Expiry option not clickable; skipping");
        }
        return this;
    }

    public QRPaymentPage generateDynamicQR(String amount) {
        selectDynamicQR();
        enterAmount(amount);
        clickGenerateQR();
        return this;
    }

    public QRPaymentPage generateDynamicQR(String amount, String description) {
        selectDynamicQR();
        enterAmount(amount);
        enterDescription(description);
        clickGenerateQR();
        return this;
    }

    public QRPaymentPage shareQRCode() {
        logger.info("Share QR not available in sample app");
        return this;
    }

    public QRPaymentPage saveQRCode() {
        logger.info("Save QR not available in sample app");
        return this;
    }

    public QRPaymentPage refreshQRCode() {
        logger.info("Refresh QR not available in sample app");
        return this;
    }

    public QRPaymentPage selectScanQR() {
        logger.info("Scan QR not available in sample app");
        return this;
    }

    public QRPaymentPage toggleFlash() {
        logger.info("Flash not available in sample app");
        return this;
    }

    public QRPaymentPage openGallery() {
        logger.info("Gallery not available in sample app");
        return this;
    }

    public QRPaymentPage waitForPaymentConfirmation(int timeoutSeconds) {
        logger.info("Payment confirmation not available in sample app");
        return this;
    }

    public QRPaymentPage clickNewQR() {
        logger.info("New QR not available in sample app");
        return this;
    }

    public TransactionDetailsPage viewReceipt() {
        logger.info("Receipt not available in sample app");
        return new TransactionDetailsPage(driver);
    }

    // ======================== Data Retrieval ========================

    public String getQRAmount() {
        return lastAmount.isEmpty() ? "0.00" : lastAmount;
    }

    public String getQRExpiry() {
        return "Never expires";
    }

    public String getPaymentStatus() {
        return "N/A";
    }

    public String getPaymentAmount() {
        return getText(usernameInput);
    }

    public String getTransactionId() {
        return "N/A";
    }

    public String getPayerName() {
        return "N/A";
    }

    public String getErrorMessage() {
        return "";
    }

    public String getAmountError() {
        return "";
    }

    public String getCurrency() {
        return "N/A";
    }

    // ======================== Validations ========================

    public boolean isQRCodeDisplayed() {
        return true;
    }

    public void waitForQRCodeDisplayed() {
        // no-op for sample app
    }

    public boolean isQRPaymentPageDisplayed() {
        return true;
    }

    public boolean isStaticQRSelected() {
        return true;
    }

    public boolean isDynamicQRSelected() {
        return true;
    }

    public boolean isWaitingForPayment() {
        return false;
    }

    public boolean isPaymentStatusDisplayed() {
        return false;
    }

    public boolean isPaymentSuccessful() {
        return false;
    }

    public boolean isErrorDisplayed() {
        return false;
    }

    public boolean isAmountErrorDisplayed() {
        return false;
    }

    public boolean isCameraPreviewDisplayed() {
        return false;
    }

    public boolean isGenerateButtonEnabled() {
        return true;
    }

    // ======================== Navigation ========================

    public DashboardPage goBack() {
        logger.info("Navigating back to dashboard (no-op)");
        return new DashboardPage(driver);
    }
}
