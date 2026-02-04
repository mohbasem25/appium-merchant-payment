package com.merchant.automation.constants;

/**
 * Application-wide constants for the merchant payment automation framework.
 */
public final class AppConstants {

    private AppConstants() {
        // Private constructor to prevent instantiation
    }

    // ======================== Timeout Constants ========================

    public static final int SHORT_WAIT = 5;
    public static final int MEDIUM_WAIT = 10;
    public static final int LONG_WAIT = 20;
    public static final int EXTRA_LONG_WAIT = 60;

    // ======================== Payment Constants ========================

    public static final String CURRENCY_EGP = "EGP";
    public static final String CURRENCY_USD = "USD";
    public static final String CURRENCY_AED = "AED";

    public static final double MIN_PAYMENT_AMOUNT = 1.00;
    public static final double MAX_PAYMENT_AMOUNT = 100000.00;

    // ======================== Transaction Status ========================

    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_SUCCESSFUL = "Successful";
    public static final String STATUS_FAILED = "Failed";
    public static final String STATUS_REFUNDED = "Refunded";
    public static final String STATUS_VOIDED = "Voided";
    public static final String STATUS_PARTIALLY_REFUNDED = "Partially Refunded";

    // ======================== Payment Methods ========================

    public static final String PAYMENT_QR = "QR";
    public static final String PAYMENT_CARD = "Card";
    public static final String PAYMENT_NFC = "NFC";
    public static final String PAYMENT_LINK = "Payment Link";
    public static final String PAYMENT_WALLET = "E-Wallet";

    // ======================== Card Types ========================

    public static final String CARD_VISA = "Visa";
    public static final String CARD_MASTERCARD = "Mastercard";
    public static final String CARD_MEEZA = "Meeza";
    public static final String CARD_AMEX = "American Express";

    // ======================== Merchant Types ========================

    public static final String MERCHANT_RETAIL = "Retail";
    public static final String MERCHANT_RESTAURANT = "Restaurant";
    public static final String MERCHANT_ONLINE = "Online";
    public static final String MERCHANT_SERVICE = "Service";

    // ======================== QR Code Types ========================

    public static final String QR_STATIC = "Static";
    public static final String QR_DYNAMIC = "Dynamic";

    // ======================== Settlement Status ========================

    public static final String SETTLEMENT_PENDING = "Pending";
    public static final String SETTLEMENT_PROCESSED = "Processed";
    public static final String SETTLEMENT_FAILED = "Failed";

    // ======================== Error Messages ========================

    public static final String ERROR_INVALID_CREDENTIALS = "Invalid credentials";
    public static final String ERROR_SESSION_EXPIRED = "Session expired";
    public static final String ERROR_INSUFFICIENT_BALANCE = "Insufficient balance";
    public static final String ERROR_TRANSACTION_FAILED = "Transaction failed";
    public static final String ERROR_NETWORK = "Network error";
    public static final String ERROR_CARD_DECLINED = "Card declined";

    // ======================== Success Messages ========================

    public static final String SUCCESS_LOGIN = "Login successful";
    public static final String SUCCESS_PAYMENT = "Payment successful";
    public static final String SUCCESS_REFUND = "Refund processed";
    public static final String SUCCESS_QR_GENERATED = "QR code generated";

    // ======================== Test Groups ========================

    public static final String GROUP_SMOKE = "smoke";
    public static final String GROUP_REGRESSION = "regression";
    public static final String GROUP_AUTHENTICATION = "authentication";
    public static final String GROUP_PAYMENT = "payment";
    public static final String GROUP_DASHBOARD = "dashboard";
    public static final String GROUP_TRANSACTIONS = "transactions";
    public static final String GROUP_SETTLEMENT = "settlement";
    public static final String GROUP_PROFILE = "profile";

    // ======================== Date Formats ========================

    public static final String DATE_FORMAT_DISPLAY = "dd MMM yyyy";
    public static final String DATE_FORMAT_API = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT = "dd MMM yyyy HH:mm:ss";

    // ======================== Locator Strategies ========================

    public static final String ANDROID_UIAUTOMATOR = "android uiautomator";
    public static final String IOS_PREDICATE = "ios predicate string";
    public static final String IOS_CLASS_CHAIN = "ios class chain";

    // ======================== API Endpoints (if needed for validation)
    // ========================

    public static final String API_LOGIN = "/api/v1/auth/login";
    public static final String API_TRANSACTIONS = "/api/v1/transactions";
    public static final String API_SETTLEMENTS = "/api/v1/settlements";
    public static final String API_REFUND = "/api/v1/refund";
}
