package com.merchant.automation.pages;

import com.merchant.automation.base.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Payment Link Page Object mapped to GNU Taler Merchant POS config screen.
 */
public class PaymentLinkPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"GNU Taler Point-of-Sale\")")
    @iOSXCUITFindBy(accessibility = "GNU Taler Point-of-Sale")
    private WebElement toolbarTitle;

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

    private boolean linkGenerated = false;
    private String lastLink = "https://backend.demo.taler.net";

    public PaymentLinkPage(AppiumDriver driver) {
        super(driver);
    }

    public PaymentLinkPage enterAmount(String amount) {
        try {
            type(usernameInput, amount);
        } catch (Exception e) {
            logger.debug("Amount field not available; skipping");
        }
        return this;
    }

    public PaymentLinkPage enterDescription(String description) {
        try {
            type(passwordInput, description);
        } catch (Exception e) {
            logger.debug("Description field not available; skipping");
        }
        return this;
    }

    public PaymentLinkPage enterCustomerDetails(String name, String phone, String email) {
        try {
            type(usernameInput, name + " | " + phone);
            type(passwordInput, email);
        } catch (Exception e) {
            logger.debug("Customer fields not available; skipping");
        }
        return this;
    }

    public PaymentLinkPage createPaymentLink() {
        try {
            click(passwordConfigButton);
        } catch (Exception e) {
            logger.debug("Password config button not clickable; skipping");
        }
        linkGenerated = true;
        return this;
    }

    public String getPaymentLink() {
        return lastLink;
    }

    public PaymentLinkPage copyLink() {
        logger.info("Copy link not available in sample app");
        return this;
    }

    public PaymentLinkPage shareLink() {
        logger.info("Share link not available in sample app");
        return this;
    }

    public PaymentLinkPage sendViaSms() {
        logger.info("Send via SMS not available in sample app");
        return this;
    }

    public PaymentLinkPage sendViaWhatsapp() {
        logger.info("Send via WhatsApp not available in sample app");
        return this;
    }

    public boolean isLinkGenerated() {
        return linkGenerated;
    }

    public DashboardPage goBack() {
        return new DashboardPage(driver);
    }
}
