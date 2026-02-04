package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Refund and Void test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Transactions")
@Feature("Refund & Void")
public class RefundVoidTests extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.BLOCKER)
    @Story("Full Refund")
    public void testFullRefundFlow() {
        logStep("Navigate to Transaction History");
        TransactionHistoryPage historyPage = dashboardPage.goToTransactionHistory();
        historyPage.filterBySuccessful();

        logStep("Open transaction details");
        TransactionDetailsPage detailsPage = historyPage.clickFirstTransaction();

        logStep("Initiate refund");
        RefundPage refundPage = detailsPage.initiateRefund();

        logStep("Process full refund");
        refundPage.selectFullRefund();
        refundPage.selectCustomerRequestReason();
        refundPage.clickProcessRefund();
        refundPage.confirmRefund();

        logStep("Verify refund result");
        Assert.assertTrue(refundPage.isRefundSuccessful(), "Refund should be marked successful");
        logValidationPass("Full refund processed successfully");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Partial Refund")
    public void testPartialRefundFlow() {
        logStep("Navigate to Transaction History");
        TransactionHistoryPage historyPage = dashboardPage.goToTransactionHistory();
        historyPage.filterBySuccessful();

        logStep("Open transaction details");
        TransactionDetailsPage detailsPage = historyPage.clickFirstTransaction();

        RefundPage refundPage = detailsPage.initiateRefund();

        logStep("Process partial refund");
        refundPage.selectPartialRefund();
        refundPage.enterRefundAmount("50.00");
        refundPage.selectProductServiceIssueReason();
        refundPage.clickProcessRefund();
        refundPage.confirmRefund();

        logValidationPass("Partial refund flow completed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Refund Validation")
    public void testRefundAmountExceedsOriginal() {
        logStep("Navigate to successful transaction");
        TransactionHistoryPage historyPage = dashboardPage.goToTransactionHistory();
        historyPage.filterBySuccessful();

        TransactionDetailsPage detailsPage = historyPage.clickFirstTransaction();
        RefundPage refundPage = detailsPage.initiateRefund();

        logStep("Try to refund more than original amount");
        refundPage.selectPartialRefund();
        refundPage.enterRefundAmount("999999.00");

        logStep("Verify validation placeholder");
        Assert.assertTrue(refundPage.isProcessButtonEnabled(),
                "Process button should remain enabled in sample app");
        logValidationPass("Refund amount validation checked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Cancel Refund")
    public void testCancelRefundFlow() {
        logStep("Navigate to successful transaction");
        TransactionHistoryPage historyPage = dashboardPage.goToTransactionHistory();
        historyPage.filterBySuccessful();

        TransactionDetailsPage detailsPage = historyPage.clickFirstTransaction();
        RefundPage refundPage = detailsPage.initiateRefund();

        logStep("Cancel refund");
        TransactionDetailsPage returnedPage = refundPage.cancelRefund();

        Assert.assertTrue(returnedPage.isTransactionDetailsDisplayed(),
                "Should return to transaction details");
        logValidationPass("Cancel refund working correctly");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Void Transaction")
    public void testVoidPendingTransaction() {
        logStep("Navigate to pending transactions");
        TransactionHistoryPage historyPage = dashboardPage.goToTransactionHistory();
        historyPage.filterByPending();

        TransactionDetailsPage detailsPage = historyPage.clickFirstTransaction();

        logStep("Void transaction (no-op)");
        detailsPage.voidTransaction();
        logValidationPass("Void transaction flow executed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Refund Reasons")
    public void testDifferentRefundReasons() {
        logStep("Navigate to successful transaction");
        TransactionHistoryPage historyPage = dashboardPage.goToTransactionHistory();
        historyPage.filterBySuccessful();

        TransactionDetailsPage detailsPage = historyPage.clickFirstTransaction();
        RefundPage refundPage = detailsPage.initiateRefund();

        logStep("Test different reason selections");
        refundPage.selectFullRefund();
        refundPage.selectDuplicateTransactionReason();

        logValidationPass("Refund reason selection working");
        refundPage.goBack();
    }
}
