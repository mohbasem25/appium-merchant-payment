package com.merchant.automation.tests;

import com.merchant.automation.base.BaseTest;
import com.merchant.automation.constants.AppConstants;
import com.merchant.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Merchant Profile test cases mapped to GNU Taler Merchant POS config screen.
 */
@Epic("Merchant Profile")
@Feature("Profile Management")
public class MerchantProfileTests extends BaseTest {

    private DashboardPage dashboardPage;
    private MerchantProfilePage profilePage;

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("demo-user", "demo-password");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_PROFILE })
    @Severity(SeverityLevel.NORMAL)
    @Story("View Profile")
    public void testViewMerchantProfile() {
        logStep("Navigate to Profile");
        profilePage = dashboardPage.goToProfile();

        Assert.assertTrue(profilePage.isProfilePageDisplayed(),
                "Profile page should be displayed");
        logValidationPass("Profile page displayed");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PROFILE })
    @Severity(SeverityLevel.NORMAL)
    @Story("Profile Information")
    public void testMerchantInformationDisplay() {
        logStep("Navigate to Profile");
        profilePage = dashboardPage.goToProfile();

        logStep("Verify merchant information");
        String merchantName = profilePage.getMerchantName();
        String merchantId = profilePage.getMerchantId();
        String businessType = profilePage.getBusinessType();

        Assert.assertNotNull(merchantName, "Merchant name should be displayed");
        Assert.assertNotNull(merchantId, "Merchant ID should be displayed");
        Assert.assertNotNull(businessType, "Business type should be displayed");

        logInfo("Merchant: " + merchantName + " (ID: " + merchantId + ", Type: " + businessType + ")");
        logValidationPass("Merchant information displayed correctly");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PROFILE })
    @Severity(SeverityLevel.NORMAL)
    @Story("Edit Profile")
    public void testEditProfileNavigation() {
        logStep("Navigate to Profile");
        profilePage = dashboardPage.goToProfile();

        logStep("Click Edit Profile");
        profilePage.clickEditProfile();
        logValidationPass("Edit profile action invoked");
    }

    @Test(groups = { AppConstants.GROUP_REGRESSION, AppConstants.GROUP_PROFILE })
    @Severity(SeverityLevel.NORMAL)
    @Story("Security Settings")
    public void testSecuritySettingsNavigation() {
        logStep("Navigate to Profile");
        profilePage = dashboardPage.goToProfile();

        logStep("Click Security");
        profilePage.clickSecurity();
        logValidationPass("Security settings action invoked");
    }

    @Test(groups = { AppConstants.GROUP_SMOKE, AppConstants.GROUP_AUTHENTICATION })
    @Severity(SeverityLevel.CRITICAL)
    @Story("Logout")
    public void testLogoutFlow() {
        logStep("Navigate to Profile");
        profilePage = dashboardPage.goToProfile();

        logStep("Click Logout");
        LoginPage loginPage = profilePage.logout();

        logStep("Verify returned to login page");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Should return to login page after logout");
        logValidationPass("Logout flow verified");
    }
}
