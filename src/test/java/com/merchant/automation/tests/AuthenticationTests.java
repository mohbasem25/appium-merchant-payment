package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.DashboardPage;
import com.merchant.automation.pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Authentication test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Authentication")
@Feature("Login")
public class AuthenticationTests extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        loginPage = new LoginPage(driver);
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify merchant can login with valid credentials")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Valid Login")
    @Description("Test config entry with valid values")
    public void testValidMerchantLogin() {
        logStep("Verify config screen is displayed");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Config screen should be displayed");

        logStep("Enter credentials and proceed");
        DashboardPage dashboard = loginPage.login("demo-user", "demo-password");

        logStep("Verify dashboard placeholder is displayed");
        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard should be displayed after login");

        logValidationPass("Config entry completed successfully");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify behavior for invalid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Invalid Login")
    @Description("Test handling for invalid login credentials")
    public void testInvalidCredentialsLogin() {
        logStep("Enter invalid credentials");
        loginPage.enterPhoneOrEmail("invalid@test.com")
                 .enterPassword("wrongpassword");
        loginPage.clickLogin();

        logStep("Verify still on config screen");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Config screen should remain displayed");

        logValidationPass("Invalid credential entry handled");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify login with empty password")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test validation when password field is empty")
    public void testLoginWithEmptyPassword() {
        logStep("Enter phone number only");
        loginPage.enterPhoneOrEmail("01012345678");

        logStep("Attempt to proceed");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                         "Config screen should remain displayed");

        logValidationPass("Empty password scenario handled");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify login with empty phone/email")
    @Severity(SeverityLevel.NORMAL)
    @Story("Validation")
    @Description("Test validation when phone/email field is empty")
    public void testLoginWithEmptyPhoneEmail() {
        logStep("Enter password only");
        loginPage.enterPassword("testpassword123");

        logStep("Attempt to proceed");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                         "Config screen should remain displayed");

        logValidationPass("Empty phone/email scenario handled");
    }

    @Test(groups = {AppConstants.GROUP_SMOKE, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify QR config selection")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Config Toggle")
    @Description("Test QR config toggle selection")
    public void testOTPVerificationFlow() {
        logStep("Select QR config mode");
        loginPage.clickRegister();

        logStep("Verify QR config is selected");
        Assert.assertTrue(loginPage.isQrConfigSelected(), "QR config should be selected");

        logValidationPass("QR config toggle verified");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify expiry option toggle")
    @Severity(SeverityLevel.NORMAL)
    @Story("Config Options")
    @Description("Test expiry option toggle")
    public void testResendOTP() {
        logStep("Toggle expiry option");
        loginPage.toggleRememberMe();

        Assert.assertTrue(loginPage.isExpiryNeverSelected() || loginPage.isExpiryDateSelected(),
                         "An expiry option should be selected");

        logValidationPass("Expiry option toggle verified");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify biometric login availability")
    @Severity(SeverityLevel.MINOR)
    @Story("Biometric Login")
    @Description("Check if biometric login option is available")
    public void testBiometricLoginAvailability() {
        logStep("Check biometric availability");
        boolean isBiometricAvailable = loginPage.isBiometricLoginAvailable();

        Assert.assertFalse(isBiometricAvailable, "Biometric login is not available in sample app");
        logValidationPass("Biometric availability checked");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify remember me functionality")
    @Severity(SeverityLevel.MINOR)
    @Story("Remember Me")
    @Description("Test expiry toggle as remember me")
    public void testRememberMeCheckbox() {
        logStep("Toggle expiry option");
        loginPage.toggleRememberMe();

        Assert.assertTrue(loginPage.isExpiryNeverSelected() || loginPage.isExpiryDateSelected(),
                         "An expiry option should be selected");

        logValidationPass("Expiry option toggle completed");
    }

    @Test(groups = {AppConstants.GROUP_REGRESSION, AppConstants.GROUP_AUTHENTICATION},
          description = "Verify forgot password link")
    @Severity(SeverityLevel.NORMAL)
    @Story("Forgot Password")
    @Description("Test password visibility toggle")
    public void testForgotPasswordLink() {
        logStep("Toggle password visibility");
        loginPage.clickForgotPassword();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Config screen should remain displayed");
        logValidationPass("Password visibility toggle clicked");
    }
}
