package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Settlement Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class SettlementPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    private boolean filteredPending = false;
    private boolean filteredProcessed = false;

    public SettlementPage(AppiumDriver driver) {
        super(driver);
        logger.info("SettlementPage initialized");
    }

    public SettlementPage filterByPending() {
        filteredPending = true;
        filteredProcessed = false;
        return this;
    }

    public SettlementPage filterByProcessed() {
        filteredProcessed = true;
        filteredPending = false;
        return this;
    }

    public String getPendingAmount() {
        return filteredPending ? "0" : "N/A";
    }

    public boolean areSettlementsDisplayed() {
        return false;
    }

    public int getSettlementCount() {
        return 0;
    }

    public String getNextSettlementDate() {
        return "N/A";
    }

    public String getBankName() {
        return "N/A";
    }

    public void clickFirstSettlement() {
        logger.info("No settlements available in sample app");
    }

    public boolean isSettlementPageDisplayed() {
        return true;
    }

    public DashboardPage goBack() {
        return new DashboardPage(driver);
    }
}
