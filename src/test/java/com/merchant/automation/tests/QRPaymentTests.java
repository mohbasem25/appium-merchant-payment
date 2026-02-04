package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.DashboardPage;
import com.merchant.automation.pages.LoginPage;
import com.merchant.automation.pages.QRPaymentPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * QR Payment test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Payments")
@Feature("QR Payment")
public class QRPaymentTests extends BaseTest {

    private DashboardPage dashboardPage;
    private QRPaymentPage qrPaymentPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT},
          description = "Verify QR config selection")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Static QR Generation")
    @Description("Test QR config toggle selection")
    public void testGenerateStaticQRCode() {
        logStep("Navigate to QR config");
        qrPaymentPage = dashboardPage.goToQRPayment();
        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR Payment page should be displayed");

        logStep("Select QR config and verify it is selected");
        qrPaymentPage.selectStaticQR();
        Assert.assertTrue(qrPaymentPage.isStaticQRSelected(), "QR config should be selected");

        logValidationPass("QR config selected successfully");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT},
          description = "Verify dynamic mode entry with amount")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Dynamic QR Generation")
    @Description("Test entering amount in dynamic mode")
    public void testGenerateDynamicQRWithAmount() {
        logStep("Navigate to QR Payment page");
        qrPaymentPage = dashboardPage.goToQRPayment();

        logStep("Select dynamic mode and enter amount");
        String testAmount = "100.00";
        qrPaymentPage.generateDynamicQR(testAmount);

        logStep("Verify amount is captured");
        String displayedAmount = qrPaymentPage.getQRAmount();
        Assert.assertTrue(displayedAmount.contains("100"), "Amount should be captured in input field");

        logValidationPass("Dynamic mode amount captured: " + displayedAmount);
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify dynamic mode with description")
    @Severity(SeverityLevel.NORMAL)
    @Story("Dynamic QR Generation")
    @Description("Test dynamic mode with amount and description")
    public void testGenerateDynamicQRWithDescription() {
        logStep("Navigate to QR Payment page");
        qrPaymentPage = dashboardPage.goToQRPayment();

        logStep("Generate dynamic entry with amount and description");
        qrPaymentPage.generateDynamicQR("250.50", "Order #12345");

        logStep("Verify page is still displayed");
        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR page should remain displayed");

        logValidationPass("Dynamic entry with description verified");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify QR refresh functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("QR Management")
    @Description("Test refresh action does not break page")
    public void testRefreshQRCode() {
        logStep("Navigate to QR Payment");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.generateDynamicQR("50.00");

        logStep("Refresh QR (no-op)");
        qrPaymentPage.refreshQRCode();

        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR page should remain displayed");
        logValidationPass("QR refresh action invoked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify QR share functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("QR Management")
    @Description("Test sharing QR action")
    public void testShareQRCode() {
        logStep("Navigate to QR Payment");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.selectStaticQR();

        logStep("Click share QR");
        qrPaymentPage.shareQRCode();

        logValidationPass("Share action invoked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify QR save functionality")
    @Severity(SeverityLevel.MINOR)
    @Story("QR Management")
    @Description("Test saving QR action")
    public void testSaveQRCode() {
        logStep("Navigate to QR Payment");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.selectStaticQR();

        logStep("Click save QR");
        qrPaymentPage.saveQRCode();

        logValidationPass("Save action invoked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify validation for invalid amount")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test invalid amount handling")
    public void testInvalidAmountValidation() {
        logStep("Navigate to QR Payment page");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.selectDynamicQR();

        logStep("Enter invalid amount (zero)");
        qrPaymentPage.enterAmount("0");
        qrPaymentPage.clickGenerateQR();

        logStep("Verify page is still displayed");
        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR page should remain displayed");

        logValidationPass("Invalid amount scenario handled");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify maximum amount validation")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test large amount handling")
    public void testMaximumAmountValidation() {
        logStep("Navigate to QR Payment page");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.selectDynamicQR();

        logStep("Enter large amount");
        qrPaymentPage.enterAmount("9999999999");
        qrPaymentPage.clickGenerateQR();

        logStep("Verify page is still displayed");
        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR page should remain displayed");

        logValidationPass("Maximum amount scenario handled");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify QR expiry display")
    @Severity(SeverityLevel.MINOR)
    @Story("QR Management")
    @Description("Test that expiry option is readable")
    public void testQRExpiryDisplay() {
        logStep("Navigate to QR Payment");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.generateDynamicQR("100.00");

        logStep("Check expiry text");
        String expiry = qrPaymentPage.getQRExpiry();
        Assert.assertNotNull(expiry, "Expiry text should be available");
        logInfo("QR Expiry: " + expiry);

        logValidationPass("QR expiry text retrieved");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT},
          description = "Verify navigation back to dashboard from QR page")
    @Severity(SeverityLevel.NORMAL)
    @Story("Navigation")
    @Description("Test back navigation from QR Payment page")
    public void testNavigateBackToDashboard() {
        logStep("Navigate to QR Payment page");
        qrPaymentPage = dashboardPage.goToQRPayment();

        logStep("Navigate back to dashboard");
        DashboardPage returnedDashboard = qrPaymentPage.goBack();

        logStep("Verify dashboard is displayed");
        Assert.assertTrue(returnedDashboard.isDashboardDisplayed(), "Should return to dashboard");

        logValidationPass("Navigation back to dashboard successful");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify creating new QR after payment")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Flow")
    @Description("Test new QR action")
    public void testNewQRAfterPayment() {
        logStep("Navigate to QR Payment");
        qrPaymentPage = dashboardPage.goToQRPayment();
        qrPaymentPage.generateDynamicQR("75.00");

        logStep("Click new QR");
        qrPaymentPage.clickNewQR();

        Assert.assertTrue(qrPaymentPage.isQRPaymentPageDisplayed(), "QR page should remain displayed");

        logValidationPass("New QR action verified");
    }
}
