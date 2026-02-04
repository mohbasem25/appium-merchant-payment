# Merchant Payment Automation Framework

A comprehensive Appium test automation framework for testing digital payment merchant applications on Android and iOS platforms.

## Features

- **Page Object Model (POM)** - Clean separation of test logic and page interactions
- **Cross-Platform Support** - Single codebase for Android and iOS testing
- **Parallel Execution** - Thread-safe design for concurrent test runs
- **Rich Reporting** - ExtentReports and Allure integration
- **Test Data Management** - JSON-based test data with easy access utilities
- **Retry Mechanism** - Automatic retry for flaky tests
- **Screenshot Capture** - Automatic screenshots on test failure

## Project Structure

```
merchant-payment-automation/
├── pom.xml                          # Maven configuration
├── testng.xml                       # TestNG suite configuration
├── config/
│   ├── config.properties            # Environment configuration
│   └── appium-capabilities.json     # Appium capabilities
├── src/
│   ├── main/java/com/merchant/automation/
│   │   ├── base/
│   │   │   ├── AppiumDriverManager.java
│   │   │   ├── BaseTest.java
│   │   │   └── BasePage.java
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   ├── DashboardPage.java
│   │   │   ├── QRPaymentPage.java
│   │   │   ├── CardPaymentPage.java
│   │   │   ├── TransactionHistoryPage.java
│   │   │   ├── TransactionDetailsPage.java
│   │   │   ├── RefundPage.java
│   │   │   ├── SettlementPage.java
│   │   │   ├── MerchantProfilePage.java
│   │   │   └── PaymentLinkPage.java
│   │   ├── utils/
│   │   │   ├── ConfigReader.java
│   │   │   ├── ReportManager.java
│   │   │   ├── ScreenshotUtils.java
│   │   │   ├── TestDataUtils.java
│   │   │   └── WaitUtils.java
│   │   ├── constants/
│   │   │   └── AppConstants.java
│   │   └── listeners/
│   │       ├── TestListener.java
│   │       ├── RetryAnalyzer.java
│   │       └── RetryListener.java
│   └── test/java/com/merchant/automation/tests/
│       ├── AuthenticationTests.java
│       ├── QRPaymentTests.java
│       ├── CardPaymentTests.java
│       ├── TransactionHistoryTests.java
│       ├── RefundVoidTests.java
│       ├── SettlementTests.java
│       └── MerchantProfileTests.java
├── test-data/
│   └── merchants.json               # Test data
├── reports/                         # Test reports
└── logs/                            # Log files
```

## Prerequisites

- **Java 11+** - JDK installed and JAVA_HOME configured
- **Maven 3.6+** - For dependency management
- **Node.js 14+** - Required for Appium
- **Appium 2.x** - Mobile automation server
- **Android SDK** - For Android testing
- **Xcode** - For iOS testing (macOS only)

## Setup

### 1. Install Appium

```bash
npm install -g appium
appium driver install uiautomator2
appium driver install xcuitest
```

### 2. Clone and Configure

```bash
cd merchant-payment-automation
```

Edit `config/config.properties`:
- Update `appium.server.url` with your Appium server URL
- Set `platform.name` to `Android` or `iOS`
- Update device and app details in `appium-capabilities.json`

### 3. Install Dependencies

```bash
mvn clean install -DskipTests
```

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Suite
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Run by Platform
```bash
# Android tests
mvn clean test -Pandroid

# iOS tests
mvn clean test -Pios
```

### Run by Group
```bash
# Smoke tests only
mvn clean test -Psmoke

# Regression tests
mvn clean test -Pregression
```

### Run Specific Test Class
```bash
mvn clean test -Dtest=AuthenticationTests
```

## Test Reports

After test execution:

- **ExtentReport**: `reports/extent-report.html`
- **Allure Report**: Run `mvn allure:serve` to view

## Configuration

### config.properties

| Property | Description |
|----------|-------------|
| `appium.server.url` | Appium server URL |
| `platform.name` | Android or iOS |
| `implicit.wait` | Default implicit wait in seconds |
| `explicit.wait` | Default explicit wait in seconds |

### appium-capabilities.json

Contains device capabilities for:
- Android real devices
- Android emulators
- iOS real devices
- iOS simulators
- BrowserStack cloud testing

## Writing New Tests

1. **Create Page Object** in `src/main/java/.../pages/`
2. **Create Test Class** in `src/test/java/.../tests/`
3. **Add Test Data** in `test-data/merchants.json`
4. **Update testng.xml** if needed

## Best Practices

- Use Page Object methods, not direct element access
- Keep tests independent and idempotent
- Use meaningful test names and descriptions
- Add Allure annotations for better reporting
- Follow the existing code style

## Key Test Scenarios

### Authentication
- Valid/Invalid login
- OTP verification
- Biometric login
- Password reset

### QR Payments
- Static/Dynamic QR generation
- Amount validation
- QR sharing and saving

### Card Payments
- NFC tap payments
- Manual card entry
- 3DS verification
- Declined card handling

### Transactions
- View transaction history
- Filter by status/date
- Transaction details
- Refund processing

### Settlements
- View pending/processed settlements
- Settlement details
- Bank account management

## License

This project is for testing purposes.
