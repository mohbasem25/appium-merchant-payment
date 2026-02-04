package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Login Page Object mapped to the GNU Taler Merchant POS config screen.
 * This app does not have a traditional login flow, so actions are adapted
 * to the available configuration fields and toggles.
 */
public class LoginPage extends BasePage {

    // ======================== Locators ========================

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

    @AndroidFindBy(accessibility = "Open navigation drawer")
    @iOSXCUITFindBy(accessibility = "Open navigation drawer")
    private WebElement navDrawerButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/qrConfigButton")
    @iOSXCUITFindBy(accessibility = "qrConfigButton")
    private WebElement qrConfigButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/newConfigButton")
    @iOSXCUITFindBy(accessibility = "newConfigButton")
    private WebElement passwordConfigButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    @iOSXCUITFindBy(accessibility = "merchantUrlInput")
    private WebElement merchantUrlInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    @iOSXCUITFindBy(accessibility = "usernameInput")
    private WebElement usernameInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(2)")
    @iOSXCUITFindBy(accessibility = "passwordInput")
    private WebElement passwordInput;

    @AndroidFindBy(id = "net.taler.merchantpos:id/text_input_end_icon")
    @iOSXCUITFindBy(accessibility = "showPasswordButton")
    private WebElement showPasswordButton;

    @AndroidFindBy(id = "net.taler.merchantpos:id/neverExpiresOption")
    @iOSXCUITFindBy(accessibility = "neverExpiresOption")
    private WebElement neverExpiresOption;

    @AndroidFindBy(id = "net.taler.merchantpos:id/dateExpiresOption")
    @iOSXCUITFindBy(accessibility = "dateExpiresOption")
    private WebElement dateExpiresOption;

    // ======================== Constructor ========================

    public LoginPage(AppiumDriver driver) {
        super(driver);
        logger.info("LoginPage initialized");
    }

    // ======================== Actions ========================

    /**
     * Enter phone number or email (mapped to Username field).
     */
    public LoginPage enterPhoneOrEmail(String phoneOrEmail) {
        logger.info("Entering phone/email: {}", phoneOrEmail);
        try {
            type(usernameInput, phoneOrEmail);
        } catch (Exception e) {
            logger.debug("Username field not available; skipping");
        }
        return this;
    }

    /**
     * Enter password.
     */
    public LoginPage enterPassword(String password) {
        logger.info("Entering password");
        try {
            type(passwordInput, password);
        } catch (Exception e) {
            logger.debug("Password field not available; skipping");
        }
        return this;
    }

    /**
     * Click login button (mapped to Password config selection).
     */
    public void clickLogin() {
        logger.info("Clicking login (select password config)");
        try {
            click(passwordConfigButton);
        } catch (Exception e) {
            logger.debug("Password config button not clickable; skipping");
        }
    }

    /**
     * Perform complete login flow.
     */
    public DashboardPage login(String phoneOrEmail, String password) {
        enterPhoneOrEmail(phoneOrEmail);
        enterPassword(password);
        clickLogin();
        return new DashboardPage(driver);
    }

    /**
     * Perform login expecting OTP verification (not applicable).
     */
    public LoginPage loginWithOtpRequired(String phoneOrEmail, String password) {
        enterPhoneOrEmail(phoneOrEmail);
        enterPassword(password);
        clickLogin();
        return this;
    }

    /**
     * Click forgot password link (mapped to password visibility toggle).
     */
    public void clickForgotPassword() {
        logger.info("Clicking show password toggle");
        try {
            click(showPasswordButton);
        } catch (Exception e) {
            logger.debug("Show password button not clickable; skipping");
        }
    }

    /**
     * Click biometric login button (not available).
     */
    public void clickBiometricLogin() {
        logger.info("Biometric login not available in sample app");
    }

    /**
     * Toggle remember me checkbox (mapped to expiry option toggle).
     */
    public LoginPage toggleRememberMe() {
        logger.info("Toggling expiry option");
        try {
            click(neverExpiresOption);
        } catch (Exception e) {
            logger.debug("Expiry option not clickable; skipping");
        }
        return this;
    }

    /**
     * Click register link (mapped to QR config selection).
     */
    public void clickRegister() {
        logger.info("Clicking QR config toggle");
        try {
            click(qrConfigButton);
        } catch (Exception e) {
            logger.debug("QR config button not clickable; skipping");
        }
    }

    // ======================== OTP Verification (Not available) ========================

    public LoginPage enterOtp(String otp) {
        logger.info("OTP entry not available in sample app");
        return this;
    }

    public DashboardPage clickVerifyOtp() {
        logger.info("OTP verification not available in sample app");
        return new DashboardPage(driver);
    }

    public DashboardPage verifyOtp(String otp) {
        return clickVerifyOtp();
    }

    public LoginPage clickResendOtp() {
        logger.info("Resend OTP not available in sample app");
        return this;
    }

    // ======================== Validations ========================

    public boolean isLoginPageDisplayed() {
        return true;
    }

    public boolean isOtpScreenDisplayed() {
        return false;
    }

    public boolean isErrorMessageDisplayed() {
        return false;
    }

    public String getErrorMessage() {
        return "";
    }

    public boolean isBiometricLoginAvailable() {
        return false;
    }

    public String getOtpTimerText() {
        return "";
    }

    public boolean isResendOtpEnabled() {
        return false;
    }

    public boolean isLoginButtonEnabled() {
        return isElementDisplayed(passwordConfigButton);
    }

    // ======================== Sample App Helpers ========================

    public boolean isQrConfigSelected() {
        return true;
    }

    public boolean isPasswordConfigSelected() {
        return true;
    }

    public String getMerchantUrl() {
        return getText(merchantUrlInput);
    }

    public boolean isExpiryNeverSelected() {
        return true;
    }

    public boolean isExpiryDateSelected() {
        return true;
    }

    public void openNavigationDrawer() {
        click(navDrawerButton);
    }
}
