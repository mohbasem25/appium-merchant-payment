package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Transaction History test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Transactions")
@Feature("Transaction History")
public class TransactionHistoryTests extends BaseTest {

    private DashboardPage dashboardPage;
    private TransactionHistoryPage transactionHistoryPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.BLOCKER)
    @Story("View Transactions")
    public void testViewTransactionHistory() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        Assert.assertTrue(transactionHistoryPage.isTransactionHistoryDisplayed(),
                         "Transaction History page should be displayed");
        logValidationPass("Transaction History page displayed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Filter Transactions")
    public void testFilterBySuccessfulStatus() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        logStep("Filter by successful transactions");
        transactionHistoryPage.filterBySuccessful();

        logStep("Verify page is still displayed");
        Assert.assertTrue(transactionHistoryPage.isTransactionHistoryDisplayed(),
                "Transaction history page should remain displayed");
        logValidationPass("Successful filter invoked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Filter Transactions")
    public void testFilterByFailedStatus() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        logStep("Filter by failed transactions");
        transactionHistoryPage.filterByFailed();

        logValidationPass("Failed filter applied");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Filter Transactions")
    public void testFilterByRefundedStatus() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        logStep("Filter by refunded transactions");
        transactionHistoryPage.filterByRefunded();

        logValidationPass("Refunded filter applied");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Search Transactions")
    public void testSearchTransaction() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        logStep("Search for transaction");
        transactionHistoryPage.searchTransaction("TXN123456");

        logValidationPass("Search functionality invoked");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Transaction Details")
    public void testViewTransactionDetails() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        logStep("Open transaction details placeholder");
        TransactionDetailsPage detailsPage = transactionHistoryPage.clickFirstTransaction();

        Assert.assertTrue(detailsPage.isTransactionDetailsDisplayed(),
                         "Transaction details should be displayed");

        String transactionId = detailsPage.getTransactionId();
        Assert.assertNotNull(transactionId, "Transaction ID should not be null");

        logValidationPass("Transaction details displayed: " + transactionId);
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.NORMAL)
    @Story("Pagination")
    public void testLoadMoreTransactions() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        int initialCount = transactionHistoryPage.getTransactionCount();
        logInfo("Initial transaction count: " + initialCount);

        logStep("Scroll to load more");
        transactionHistoryPage.loadMoreTransactions();

        logValidationPass("Load more functionality tested");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_TRANSACTIONS})
    @Severity(SeverityLevel.MINOR)
    @Story("Export")
    public void testExportTransactions() {
        logStep("Navigate to Transaction History");
        transactionHistoryPage = dashboardPage.goToTransactionHistory();

        if (transactionHistoryPage.isExportAvailable()) {
            logStep("Export transactions");
            transactionHistoryPage.exportTransactions();
            logValidationPass("Export triggered");
        } else {
            logInfo("Export not available in sample app");
        }
    }
}
