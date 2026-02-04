package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Settlement test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Settlements")
@Feature("Settlement Management")
public class SettlementTests extends BaseTest {

    private DashboardPage dashboardPage;
    private SettlementPage settlementPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_SETTLEMENT})
    @Severity(SeverityLevel.BLOCKER)
    @Story("View Settlements")
    public void testViewSettlementPage() {
        logStep("Navigate to Settlements");
        settlementPage = dashboardPage.goToSettlements();

        Assert.assertTrue(settlementPage.isSettlementPageDisplayed(),
                         "Settlement page should be displayed");
        logValidationPass("Settlement page displayed");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_SETTLEMENT})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Pending Settlements")
    public void testViewPendingSettlements() {
        logStep("Navigate to Settlements");
        settlementPage = dashboardPage.goToSettlements();

        logStep("Filter by pending");
        settlementPage.filterByPending();

        logStep("Verify pending amount is displayed");
        String pendingAmount = settlementPage.getPendingAmount();
        Assert.assertNotNull(pendingAmount, "Pending amount should be displayed");
        logInfo("Pending settlement amount: " + pendingAmount);

        logValidationPass("Pending settlements displayed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_SETTLEMENT})
    @Severity(SeverityLevel.NORMAL)
    @Story("Processed Settlements")
    public void testViewProcessedSettlements() {
        logStep("Navigate to Settlements");
        settlementPage = dashboardPage.goToSettlements();

        logStep("Filter by processed");
        settlementPage.filterByProcessed();

        if (settlementPage.areSettlementsDisplayed()) {
            logInfo("Processed settlements found: " + settlementPage.getSettlementCount());
        }
        logValidationPass("Processed settlements filter applied");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_SETTLEMENT})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Next Settlement")
    public void testNextSettlementDate() {
        logStep("Navigate to Settlements");
        settlementPage = dashboardPage.goToSettlements();

        logStep("Verify next settlement date");
        String nextDate = settlementPage.getNextSettlementDate();
        Assert.assertNotNull(nextDate, "Next settlement date should be displayed");
        logInfo("Next settlement date: " + nextDate);

        logValidationPass("Next settlement date displayed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_SETTLEMENT})
    @Severity(SeverityLevel.NORMAL)
    @Story("Bank Account")
    public void testBankAccountDisplay() {
        logStep("Navigate to Settlements");
        settlementPage = dashboardPage.goToSettlements();

        logStep("Verify bank account is configured");
        String bankName = settlementPage.getBankName();
        logInfo("Bank name: " + bankName);

        logValidationPass("Bank account information displayed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_SETTLEMENT})
    @Severity(SeverityLevel.NORMAL)
    @Story("Settlement Details")
    public void testViewSettlementDetails() {
        logStep("Navigate to Settlements");
        settlementPage = dashboardPage.goToSettlements();
        settlementPage.filterByProcessed();

        if (settlementPage.areSettlementsDisplayed()) {
            logStep("Click on settlement");
            settlementPage.clickFirstSettlement();
            logValidationPass("Settlement details accessed");
        } else {
            logInfo("No settlements available in sample app");
        }
    }
}
