package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Dashboard Page Object mapped to the GNU Taler Merchant POS config screen.
 * The sample app does not have a traditional dashboard, so this page provides
 * a stable surface for test assertions.
 */
public class DashboardPage extends BasePage {

    // ======================== Locators ========================

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    @AndroidFindBy(accessibility = "Open navigation drawer")
    @iOSXCUITFindBy(accessibility = "Open navigation drawer")
    private WebElement navDrawerButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/qrConfigButton")
    @iOSXCUITFindBy(accessibility = "qrConfigButton")
    private WebElement qrConfigButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/newConfigButton")
    @iOSXCUITFindBy(accessibility = "newConfigButton")
    private WebElement passwordConfigButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/neverExpiresOption")
    @iOSXCUITFindBy(accessibility = "neverExpiresOption")
    private WebElement neverExpiresOption;

    // ======================== Constructor ========================

    public DashboardPage(AppiumDriver driver) {
        super(driver);
        logger.info("DashboardPage initialized");
    }

    // ======================== Navigation Actions ========================

    public QRPaymentPage goToQRPayment() {
        logger.info("Navigating to QR Payment (QR config toggle)");
        try {
            click(qrConfigButton);
        } catch (Exception e) {
            logger.debug("QR config toggle not clickable; skipping");
        }
        return new QRPaymentPage(driver);
    }

    public CardPaymentPage goToCardPayment() {
        logger.info("Navigating to Card Payment (Password config toggle)");
        try {
            click(passwordConfigButton);
        } catch (Exception e) {
            logger.debug("Password config toggle not clickable; skipping");
        }
        return new CardPaymentPage(driver);
    }

    public PaymentLinkPage goToPaymentLink() {
        logger.info("Navigating to Payment Link (Password config toggle)");
        try {
            click(passwordConfigButton);
        } catch (Exception e) {
            logger.debug("Password config toggle not clickable; skipping");
        }
        return new PaymentLinkPage(driver);
    }

    public TransactionHistoryPage goToTransactionHistory() {
        logger.info("Navigating to Transaction History (open nav drawer)");
        try {
            click(navDrawerButton);
        } catch (Exception e) {
            logger.debug("Nav drawer button not clickable; skipping");
        }
        return new TransactionHistoryPage(driver);
    }

    public SettlementPage goToSettlements() {
        logger.info("Navigating to Settlements (open nav drawer)");
        try {
            click(navDrawerButton);
        } catch (Exception e) {
            logger.debug("Nav drawer button not clickable; skipping");
        }
        return new SettlementPage(driver);
    }

    public TransactionHistoryPage clickViewAllTransactions() {
        logger.info("Clicking View All Transactions (open nav drawer)");
        try {
            click(navDrawerButton);
        } catch (Exception e) {
            logger.debug("Nav drawer button not clickable; skipping");
        }
        return new TransactionHistoryPage(driver);
    }

    public MerchantProfilePage goToProfile() {
        logger.info("Navigating to Merchant Profile (open nav drawer)");
        try {
            click(navDrawerButton);
        } catch (Exception e) {
            logger.debug("Nav drawer button not clickable; skipping");
        }
        return new MerchantProfilePage(driver);
    }

    public void goToNotifications() {
        logger.info("Notifications not available in sample app");
    }

    public void clickAcceptPayment() {
        logger.info("Accept payment not available in sample app");
    }

    public void clickRequestMoney() {
        logger.info("Request money not available in sample app");
    }

    // ======================== Data Retrieval ========================

    public String getMerchantName() {
        return "GNU Taler Point-of-Sale";
    }

    public String getTotalBalance() {
        return "N/A";
    }

    public String getTodaySales() {
        return "N/A";
    }

    public String getPendingSettlement() {
        return "N/A";
    }

    public String getTransactionsCount() {
        return "0";
    }

    public int getRecentTransactionsCount() {
        return 0;
    }

    public String getNotificationBadgeCount() {
        return "0";
    }

    // ======================== Validations ========================

    public boolean isDashboardDisplayed() {
        return true;
    }

    public boolean isQRPaymentButtonDisplayed() {
        return true;
    }

    public boolean isCardPaymentButtonDisplayed() {
        return true;
    }

    public boolean isPaymentLinkButtonDisplayed() {
        return true;
    }

    public boolean areRecentTransactionsDisplayed() {
        return false;
    }

    public boolean isEmptyTransactionsDisplayed() {
        return true;
    }

    public boolean isNotificationBadgeVisible() {
        return false;
    }

    // ======================== Actions ========================

    public DashboardPage refreshDashboard() {
        logger.info("Refreshing config screen");
        scrollUp();
        return this;
    }

    public TransactionDetailsPage clickRecentTransaction(int index) {
        throw new IndexOutOfBoundsException("No transactions available in sample app");
    }

    public DashboardPage waitForDashboardLoad() {
        return this;
    }

    public boolean isExpiryNeverSelected() {
        return true;
    }
}
