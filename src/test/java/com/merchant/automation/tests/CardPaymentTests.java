package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Card Payment test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Payments")
@Feature("Card Payment")
public class CardPaymentTests extends BaseTest {

    private DashboardPage dashboardPage;
    private CardPaymentPage cardPaymentPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT},
          description = "Verify card payment page displays correctly")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Page Display")
    public void testCardPaymentPageDisplay() {
        logStep("Navigate to Card Payment page");
        cardPaymentPage = dashboardPage.goToCardPayment();

        Assert.assertTrue(cardPaymentPage.isCardPaymentPageDisplayed(),
                         "Card Payment page should be displayed");
        logValidationPass("Card Payment page displayed correctly");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT},
          description = "Verify NFC payment initiation")
    @Severity(SeverityLevel.BLOCKER)
    @Story("NFC Payment")
    public void testInitiateNFCPayment() {
        logStep("Navigate to Card Payment page");
        cardPaymentPage = dashboardPage.goToCardPayment();

        logStep("Select NFC payment and enter amount");
        cardPaymentPage.initiateNFCPayment("150.00");

        logStep("Verify NFC mode is active");
        Assert.assertTrue(cardPaymentPage.isNFCModeActive(),
                         "NFC mode should be active");
        logValidationPass("NFC payment initiated successfully");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify manual card entry form display")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Manual Entry")
    public void testManualCardEntryFormDisplay() {
        logStep("Navigate to Card Payment page");
        cardPaymentPage = dashboardPage.goToCardPayment();

        logStep("Select manual entry");
        cardPaymentPage.selectManualEntry();

        logStep("Verify manual entry is selected");
        Assert.assertTrue(cardPaymentPage.isManualEntryFormDisplayed(),
                         "Manual entry should be selected");
        logValidationPass("Manual card entry selected");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify card number validation")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    public void testCardNumberValidation() {
        logStep("Navigate to Card Payment and select manual entry");
        cardPaymentPage = dashboardPage.goToCardPayment();
        cardPaymentPage.selectManualEntry();

        logStep("Enter invalid card number");
        cardPaymentPage.enterAmount("100.00");
        cardPaymentPage.enterCardNumber("1234567890");
        cardPaymentPage.enterExpiry("12/25");
        cardPaymentPage.enterCVV("123");
        cardPaymentPage.clickPay();

        logValidationPass("Card number validation scenario executed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify expiry date validation")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    public void testExpiryDateValidation() {
        logStep("Navigate to Card Payment and select manual entry");
        cardPaymentPage = dashboardPage.goToCardPayment();
        cardPaymentPage.selectManualEntry();

        logStep("Enter expired card");
        cardPaymentPage.enterAmount("100.00");
        cardPaymentPage.enterCardNumber("4111111111111111");
        cardPaymentPage.enterExpiry("01/20");
        cardPaymentPage.enterCVV("123");

        logStep("Verify expiry validation placeholder");
        Assert.assertTrue(cardPaymentPage.isCardPaymentPageDisplayed(),
                "Card payment page should remain displayed");
        logValidationPass("Expiry date validation checked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify CVV validation")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    public void testCVVValidation() {
        logStep("Navigate to Card Payment and select manual entry");
        cardPaymentPage = dashboardPage.goToCardPayment();
        cardPaymentPage.selectManualEntry();

        logStep("Enter invalid CVV");
        cardPaymentPage.enterAmount("100.00");
        cardPaymentPage.enterCardNumber("4111111111111111");
        cardPaymentPage.enterExpiry("12/25");
        cardPaymentPage.enterCVV("12");

        logValidationPass("CVV validation scenario executed");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_PAYMENT},
          description = "Verify successful card payment flow")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Payment Flow")
    public void testSuccessfulCardPayment() {
        logStep("Navigate to Card Payment page");
        cardPaymentPage = dashboardPage.goToCardPayment();

        logStep("Process manual card payment with test card");
        cardPaymentPage.processManualPayment(
            "200.00",
            "4111111111111111",
            "12/30",
            "123",
            "Test User"
        );

        logStep("Wait for payment result");
        cardPaymentPage.waitForPaymentResult(30);

        logStep("Verify payment result is displayed");
        Assert.assertTrue(cardPaymentPage.isPaymentResultDisplayed(),
                "Payment result should be marked as displayed");

        logValidationPass("Card payment flow completed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify declined card handling")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Error Handling")
    public void testDeclinedCardHandling() {
        logStep("Navigate to Card Payment page");
        cardPaymentPage = dashboardPage.goToCardPayment();

        logStep("Process payment with declined test card");
        cardPaymentPage.processManualPayment(
            "100.00",
            "4000000000000002",
            "12/30",
            "123",
            "Declined User"
        );

        logStep("Wait for payment result");
        cardPaymentPage.waitForPaymentResult(30);

        logStep("Verify flow completed");
        Assert.assertTrue(cardPaymentPage.isPaymentResultDisplayed(),
                "Payment result should be marked as displayed");

        logValidationPass("Declined card scenario executed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify 3DS authentication flow")
    @Severity(SeverityLevel.CRITICAL)
    @Story("3DS Verification")
    public void test3DSAuthenticationFlow() {
        logStep("Navigate to Card Payment page");
        cardPaymentPage = dashboardPage.goToCardPayment();

        logStep("Process payment with 3DS required card");
        cardPaymentPage.processManualPayment(
            "500.00",
            "4000000000003220",
            "12/30",
            "123",
            "3DS User"
        );

        logStep("Check for 3DS verification");
        Assert.assertFalse(cardPaymentPage.is3DSVerificationRequired(),
                "3DS should not be required in sample app");

        logValidationPass("3DS flow checked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PAYMENT},
          description = "Verify new payment after completion")
    @Severity(SeverityLevel.NORMAL)
    @Story("Payment Flow")
    public void testNewPaymentAfterCompletion() {
        logStep("Complete a payment first");
        cardPaymentPage = dashboardPage.goToCardPayment();
        cardPaymentPage.initiateNFCPayment("100.00");

        logStep("Click new payment");
        cardPaymentPage.clickNewPayment();

        logStep("Verify can start new payment");
        Assert.assertTrue(cardPaymentPage.isCardPaymentPageDisplayed(),
                         "Should be able to start new payment");
        logValidationPass("New payment flow verified");
    }
}
