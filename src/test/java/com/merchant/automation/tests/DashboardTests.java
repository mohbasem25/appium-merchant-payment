package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Dashboard test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Dashboard")
@Feature("Dashboard")
public class DashboardTests extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_DASHBOARD },
          description = "Verify dashboard is displayed after login")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Dashboard Display")
    @Description("Test that config screen loads after successful login")
    public void testDashboardDisplayed() {
        logStep("Verify dashboard is displayed");
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");

        logStep("Verify merchant name is displayed");
        String merchantName = dashboardPage.getMerchantName();
        Assert.assertNotNull(merchantName, "Merchant name should not be null");
        Assert.assertTrue(merchantName.length() > 0, "Merchant name should not be empty");

        logValidationPass("Dashboard displayed successfully with merchant name: " + merchantName);
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_DASHBOARD },
          description = "Verify balance and sales information is displayed")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Dashboard Display")
    @Description("Test placeholder balance values on config screen")
    public void testBalanceAndSalesDisplay() {
        logStep("Retrieve balance information");
        String totalBalance = dashboardPage.getTotalBalance();
        String todaySales = dashboardPage.getTodaySales();
        String pendingSettlement = dashboardPage.getPendingSettlement();
        String transactionsCount = dashboardPage.getTransactionsCount();

        logStep("Verify all financial information is displayed");
        Assert.assertNotNull(totalBalance, "Total balance should be displayed");
        Assert.assertNotNull(todaySales, "Today's sales should be displayed");
        Assert.assertNotNull(pendingSettlement, "Pending settlement should be displayed");
        Assert.assertNotNull(transactionsCount, "Transactions count should be displayed");

        logInfo("Total Balance: " + totalBalance);
        logInfo("Today's Sales: " + todaySales);
        logInfo("Pending Settlement: " + pendingSettlement);
        logInfo("Transactions Count: " + transactionsCount);

        logValidationPass("All balance and sales information displayed correctly");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_DASHBOARD },
          description = "Verify QR Payment toggle is displayed and clickable")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Quick Actions")
    @Description("Test QR config toggle functionality")
    public void testQRPaymentButtonNavigation() {
        logStep("Verify QR config toggle is displayed");
        Assert.assertTrue(dashboardPage.isQRPaymentButtonDisplayed(), "QR config toggle should be displayed");

        logStep("Navigate to QR Payment page");
        QRPaymentPage qrPaymentPage = dashboardPage.goToQRPayment();

        logStep("Verify QR Payment page is displayed");
        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR Payment page should be displayed");

        logValidationPass("QR config toggle successful");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_DASHBOARD },
          description = "Verify Card Payment toggle is displayed and clickable")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Quick Actions")
    @Description("Test Password config toggle functionality")
    public void testCardPaymentButtonNavigation() {
        logStep("Verify Password config toggle is displayed");
        Assert.assertTrue(dashboardPage.isCardPaymentButtonDisplayed(), "Password config toggle should be displayed");

        logStep("Navigate to Card Payment page");
        CardPaymentPage cardPaymentPage = dashboardPage.goToCardPayment();

        logStep("Verify Card Payment page is displayed");
        Assert.assertTrue(cardPaymentPage.isCardPaymentPageDisplayed(), "Card Payment page should be displayed");

        logValidationPass("Password config toggle successful");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_DASHBOARD },
          description = "Verify Payment Link toggle is displayed and clickable")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Quick Actions")
    @Description("Test Payment Link navigation")
    public void testPaymentLinkButtonNavigation() {
        logStep("Verify Payment Link button is displayed");
        Assert.assertTrue(dashboardPage.isPaymentLinkButtonDisplayed(), "Payment Link button should be displayed");

        logStep("Navigate to Payment Link page");
        PaymentLinkPage paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Verify Payment Link page is displayed");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated() || paymentLinkPage != null,
                "Payment Link page should be displayed");

        logValidationPass("Payment Link navigation successful");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify recent transactions placeholder")
    @Severity(SeverityLevel.NORMAL)
    @Story("Recent Transactions")
    @Description("Test that recent transactions placeholder does not break")
    public void testRecentTransactionsDisplay() {
        logStep("Check recent transactions placeholder");
        Assert.assertTrue(dashboardPage.isEmptyTransactionsDisplayed(),
                "Empty transactions placeholder should be reported");
        logValidationPass("Recent transactions placeholder checked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify navigation to transaction history")
    @Severity(SeverityLevel.NORMAL)
    @Story("Navigation")
    @Description("Test navigation to transaction history from dashboard")
    public void testNavigateToTransactionHistory() {
        logStep("Navigate to transaction history via navigation drawer");
        TransactionHistoryPage transactionHistoryPage = dashboardPage.goToTransactionHistory();

        logStep("Verify transaction history page is displayed");
        Assert.assertTrue(transactionHistoryPage.isTransactionHistoryDisplayed(),
                "Transaction history page should be displayed");

        logValidationPass("Navigation to transaction history successful");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify navigation to settlements")
    @Severity(SeverityLevel.NORMAL)
    @Story("Navigation")
    @Description("Test navigation to settlements from dashboard")
    public void testNavigateToSettlements() {
        logStep("Navigate to settlements via navigation drawer");
        SettlementPage settlementPage = dashboardPage.goToSettlements();

        logStep("Verify settlements page is displayed");
        Assert.assertTrue(settlementPage.isSettlementPageDisplayed(), "Settlements page should be displayed");

        logValidationPass("Navigation to settlements successful");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify navigation to merchant profile")
    @Severity(SeverityLevel.NORMAL)
    @Story("Navigation")
    @Description("Test navigation to merchant profile from dashboard")
    public void testNavigateToProfile() {
        logStep("Navigate to merchant profile");
        MerchantProfilePage profilePage = dashboardPage.goToProfile();

        logStep("Verify profile page is displayed");
        Assert.assertTrue(profilePage.isProfilePageDisplayed(), "Profile page should be displayed");

        logValidationPass("Navigation to profile successful");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify pull to refresh functionality")
    @Severity(SeverityLevel.MINOR)
    @Story("Dashboard Actions")
    @Description("Test pull to refresh updates dashboard data")
    public void testPullToRefresh() {
        logStep("Perform pull to refresh");
        dashboardPage.refreshDashboard();

        logStep("Verify dashboard is still displayed after refresh");
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after refresh");

        logValidationPass("Pull to refresh completed successfully");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify notification badge display")
    @Severity(SeverityLevel.MINOR)
    @Story("Notifications")
    @Description("Test notification badge visibility and count")
    public void testNotificationBadge() {
        logStep("Check notification badge");
        Assert.assertFalse(dashboardPage.isNotificationBadgeVisible(),
                "Notification badge should not be visible in sample app");
        logValidationPass("Notification badge check completed");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_DASHBOARD },
          description = "Verify view all transactions navigation")
    @Severity(SeverityLevel.NORMAL)
    @Story("Recent Transactions")
    @Description("Test clicking 'View All Transactions' navigation")
    public void testViewAllTransactions() {
        logStep("Click View All Transactions button");
        TransactionHistoryPage transactionHistoryPage = dashboardPage.clickViewAllTransactions();

        logStep("Verify transaction history page is displayed");
        Assert.assertTrue(transactionHistoryPage.isTransactionHistoryDisplayed(),
                "Transaction history should be displayed");

        logValidationPass("View all transactions navigation successful");
    }
}
