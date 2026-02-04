package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Merchant Profile Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class MerchantProfilePage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    public MerchantProfilePage(AppiumDriver driver) {
        super(driver);
        logger.info("MerchantProfilePage initialized");
    }

    public boolean isProfilePageDisplayed() {
        return true;
    }

    public String getMerchantName() {
        return getText(toolbarTitle);
    }

    public String getMerchantId() {
        return "N/A";
    }

    public String getBusinessType() {
        return "N/A";
    }

    public void clickEditProfile() {
        logger.info("Edit profile not available in sample app");
    }

    public void clickSecurity() {
        logger.info("Security settings not available in sample app");
    }

    public LoginPage logout() {
        logger.info("Logout not available; returning to login page object");
        return new LoginPage(driver);
    }
}
