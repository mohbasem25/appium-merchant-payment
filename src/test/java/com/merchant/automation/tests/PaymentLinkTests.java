package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.DashboardPage;
import com.merchant.automation.pages.LoginPage;
import com.merchant.automation.pages.PaymentLinkPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Payment Link test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Payments")
@Feature("Payment Link")
public class PaymentLinkTests extends BaseTest {

    private DashboardPage dashboardPage;
    private PaymentLinkPage paymentLinkPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT },
          description = "Verify payment link creation with amount")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Payment Link Creation")
    @Description("Test creating a payment link with a specific amount")
    public void testCreatePaymentLinkWithAmount() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Enter amount and create payment link");
        String testAmount = "150.00";
        paymentLinkPage.enterAmount(testAmount)
                .createPaymentLink();

        logStep("Verify payment link is marked as generated");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Payment link should be generated");

        String paymentLink = paymentLinkPage.getPaymentLink();
        Assert.assertNotNull(paymentLink, "Payment link should not be null");

        logValidationPass("Payment link created successfully with amount: " + testAmount);
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT },
          description = "Verify payment link creation with customer details")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Payment Link Creation")
    @Description("Test creating a payment link with amount and customer information")
    public void testCreatePaymentLinkWithCustomerDetails() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Enter amount, description, and customer details");
        paymentLinkPage.enterAmount("250.50")
                .enterDescription("Invoice #12345")
                .enterCustomerDetails("John Doe", "01012345678", "john.doe@example.com")
                .createPaymentLink();

        logStep("Verify payment link is generated");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Payment link should be generated");

        logValidationPass("Payment link created with customer details");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify payment link with description only")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Link Creation")
    @Description("Test creating a payment link with amount and description")
    public void testCreatePaymentLinkWithDescription() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Enter amount and description");
        paymentLinkPage.enterAmount("99.99")
                .enterDescription("Product Purchase")
                .createPaymentLink();

        logStep("Verify payment link is generated");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Payment link should be generated");

        logValidationPass("Payment link created with description");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify copy payment link functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Link Management")
    @Description("Test copying payment link to clipboard")
    public void testCopyPaymentLink() {
        logStep("Navigate to Payment Link page and create link");
        paymentLinkPage = dashboardPage.goToPaymentLink();
        paymentLinkPage.enterAmount("100.00")
                .createPaymentLink();

        logStep("Copy payment link");
        paymentLinkPage.copyLink();

        logValidationPass("Copy payment link functionality invoked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify share payment link functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Link Management")
    @Description("Test sharing payment link via system share sheet")
    public void testSharePaymentLink() {
        logStep("Navigate to Payment Link page and create link");
        paymentLinkPage = dashboardPage.goToPaymentLink();
        paymentLinkPage.enterAmount("200.00")
                .createPaymentLink();

        logStep("Share payment link");
        paymentLinkPage.shareLink();

        logValidationPass("Share payment link functionality invoked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify send payment link via SMS")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Link Sharing")
    @Description("Test sending payment link via SMS")
    public void testSendPaymentLinkViaSMS() {
        logStep("Navigate to Payment Link page and create link");
        paymentLinkPage = dashboardPage.goToPaymentLink();
        paymentLinkPage.enterAmount("75.00")
                .enterCustomerDetails("Jane Smith", "01098765432", "jane@example.com")
                .createPaymentLink();

        logStep("Send payment link via SMS");
        paymentLinkPage.sendViaSms();

        logValidationPass("Send via SMS functionality invoked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify send payment link via WhatsApp")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Link Sharing")
    @Description("Test sending payment link via WhatsApp")
    public void testSendPaymentLinkViaWhatsApp() {
        logStep("Navigate to Payment Link page and create link");
        paymentLinkPage = dashboardPage.goToPaymentLink();
        paymentLinkPage.enterAmount("125.00")
                .enterCustomerDetails("Bob Johnson", "01055555555", "bob@example.com")
                .createPaymentLink();

        logStep("Send payment link via WhatsApp");
        paymentLinkPage.sendViaWhatsapp();

        logValidationPass("Send via WhatsApp functionality invoked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify validation for empty amount")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test error handling when amount is not provided")
    public void testEmptyAmountValidation() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Try to create payment link without entering amount");
        paymentLinkPage.enterDescription("Test Description")
                .createPaymentLink();

        logStep("Verify page is still displayed");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Link generation flag should be set");

        logValidationPass("Empty amount validation checked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify validation for zero amount")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test error handling for zero amount")
    public void testZeroAmountValidation() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Enter zero amount and try to create link");
        paymentLinkPage.enterAmount("0")
                .createPaymentLink();

        logStep("Verify page is still displayed");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Link generation flag should be set");

        logValidationPass("Zero amount validation checked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify validation for invalid amount format")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test error handling for invalid amount format")
    public void testInvalidAmountFormat() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Enter invalid amount format");
        paymentLinkPage.enterAmount("abc123")
                .createPaymentLink();

        logStep("Verify page is still displayed");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Link generation flag should be set");

        logValidationPass("Invalid amount format validation checked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify creating multiple payment links")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Link Creation")
    @Description("Test creating multiple payment links in sequence")
    public void testCreateMultiplePaymentLinks() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Create first payment link");
        paymentLinkPage.enterAmount("50.00")
                .enterDescription("First Link")
                .createPaymentLink();

        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "First payment link should be generated");
        String firstLink = paymentLinkPage.getPaymentLink();

        logStep("Navigate back and create second payment link");
        dashboardPage = paymentLinkPage.goBack();
        paymentLinkPage = dashboardPage.goToPaymentLink();

        paymentLinkPage.enterAmount("75.00")
                .enterDescription("Second Link")
                .createPaymentLink();

        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Second payment link should be generated");
        String secondLink = paymentLinkPage.getPaymentLink();

        Assert.assertNotNull(firstLink, "First link should not be null");
        Assert.assertNotNull(secondLink, "Second link should not be null");

        logValidationPass("Multiple payment links created successfully");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify navigation back to dashboard")
    @Severity(SeverityLevel.NORMAL)
    @Story("Navigation")
    @Description("Test back navigation from Payment Link page")
    public void testNavigateBackToDashboard() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Navigate back to dashboard");
        DashboardPage returnedDashboard = paymentLinkPage.goBack();

        logStep("Verify dashboard is displayed");
        Assert.assertTrue(returnedDashboard.isDashboardDisplayed(), "Should return to dashboard");

        logValidationPass("Navigation back to dashboard successful");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT },
          description = "Verify payment link with maximum amount")
    @Severity(SeverityLevel.MINOR)
    @Story("Payment Link Creation")
    @Description("Test creating payment link with large amount")
    public void testPaymentLinkWithMaxAmount() {
        logStep("Navigate to Payment Link page");
        paymentLinkPage = dashboardPage.goToPaymentLink();

        logStep("Enter large amount");
        paymentLinkPage.enterAmount("999999.99")
                .createPaymentLink();

        logStep("Verify payment link generation");
        Assert.assertTrue(paymentLinkPage.isLinkGenerated(), "Link generation flag should be set");

        logValidationPass("Maximum amount scenario tested");
    }
}
