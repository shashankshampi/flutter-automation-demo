# Flutter Trading App Automation Suite

<a name="readme-top"></a>

<!-- PROJECT LOGO -->
<br />
<div align="center">
  <h3 align="center">Flutter Trading App Automation</h3>

  <p align="center">
    Comprehensive Appium test suite for Flutter-based trading applications using Accessibility ID locators
    <br />
    <br />
    <a href="#getting-started">Getting Started</a>
    ·
    <a href="#test-coverage">Test Coverage</a>
    ·
    <a href="#contributing">Contributing</a>
  </p>
</div>

<!-- TABLE OF CONTENTS -->
<details open>
  <summary>Table of Contents</summary>
  <br>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#key-features">Key Features</a></li>
        <li><a href="#built-with">Built With</a></li>
      </ul>
    </li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation">Installation</a></li>
        <li><a href="#project-structure">Project Structure</a></li>
      </ul>
    </li>
    <li><a href="#test-execution">Test Execution</a></li>
    <li><a href="#test-coverage">Test Coverage</a></li>
    <li><a href="#locator-strategy">Locator Strategy</a></li>
    <li><a href="#best-practices">Best Practices</a></li>
    <li><a href="#ci-cd">CI/CD Integration</a></li>
    <li><a href="#troubleshooting">Troubleshooting</a></li>
    <li><a href="#contributing">Contributing</a></li>
    <li><a href="#contact">Contact</a></li>
  </ol>
</details>

<!-- ABOUT THE PROJECT -->
## About The Project

This project provides a robust Appium automation test suite for Flutter-based mobile trading applications. The framework validates end-to-end trading flows from watchlist management to order lifecycle using only Accessibility ID locators for maximum stability and minimal flakiness.

### Key Features

- **✅ Complete Trading Flow Coverage**: Watchlist → Order Placement → Order Modification → Order Cancellation
- **✅ Accessibility ID Only**: No XPath - all interactions use stable Semantics labels
- **✅ Deterministic Behavior**: Intelligent waits, no hard sleeps, retry mechanisms
- **✅ Page Object Model**: Clean, maintainable, and reusable test structure
- **✅ Cross-Platform Ready**: Android/iOS support with Flutter automation capabilities
- **✅ Production Ready**: Comprehensive logging, screenshot capture, error handling
- **✅ Modular Design**: Easy to extend with new test cases and pages

<p align="right">(<a href="#readme-top">back to top</a>)</p>

### Built With

* [![Appium](https://img.shields.io/badge/Appium-2.0%2B-blue)][appium-url]
* [![Java](https://img.shields.io/badge/Java-11%2B-orange)][java-url]
* [![TestNG](https://img.shields.io/badge/TestNG-7.8%2B-green)][testng-url]
* [![Maven](https://img.shields.io/badge/Maven-3.8%2B-red)][maven-url]
* [![Flutter](https://img.shields.io/badge/Flutter-3.0%2B-blue)][flutter-url]

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- GETTING STARTED -->
## Getting Started

### Prerequisites

1. **Java Development Kit (JDK) 11+**
   ```bash
   java -version
   ```

2. **Appium Server 2.0+**
   ```bash
   npm install -g appium@next
   appium --version
   ```

3. **Android SDK (for Android testing)**
    - Android Studio with SDK Platform Tools
    - Set `ANDROID_HOME` environment variable

4. **Maven 3.8+**
   ```bash
   mvn --version
   ```

5. **Flutter App APK/IPA**
    - APK for Android testing
    - IPA for iOS testing (requires Apple Developer account)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/flutter-trading-automation.git
   cd flutter-trading-automation
   ```

2. **Place your APK in the project root**
   ```bash
   cp /path/to/your/app-debug.apk .
   ```

3. **Update APK path in configuration** (if needed)
    - Option 1: Set environment variable
      ```bash
      export APK_PATH="/absolute/path/to/app-debug.apk"
      ```
    - Option 2: Place APK in project root as `app-debug.apk`

4. **Install dependencies**
   ```bash
   mvn clean compile
   ```

### Project Structure

```
flutter-trading-automation/
├── src/test/java/com/tradingapp/
│   ├── base/
│   │   └── BaseTest.java          # Base test setup and teardown
│   ├── pages/                     # Page Object Model
│   │   ├── WatchlistPage.java     # Watchlist screen interactions
│   │   ├── OrderSheetPage.java    # Order placement sheet
│   │   ├── OrdersPage.java        # Orders screen
│   │   └── ModifyOrderPage.java   # Order modification
│   └── tests/
│       └── TradingFlowTest.java   # Main test suite
├── pom.xml                        # Maven dependencies
├── testng.xml                     # TestNG configuration
├── app-debug.apk                  # Flutter app APK
└── README.md                      # This file
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- USAGE EXAMPLES -->
## Test Execution

### Start Appium Server
```bash
# Terminal 1: Start Appium server
appium --log-level debug --log-timestamp --local-timezone
```

### Run All Tests
```bash
# Terminal 2: Run test suite
mvn clean test
```

### Run Specific Test
```bash
# Run debug test only
mvn test -Dtest=TradingFlowTest#debugWatchlistTest

# Run full trading flow
mvn test -Dtest=TradingFlowTest#fullTradingFlow
```

### Run with Verbose Logging
```bash
mvn test -Dsurefire.printSummary=true -Dtest=TradingFlowTest
```

### Test Execution Flow
```
1. Watchlist Validation
   ✓ Load watchlist screen
   ✓ Verify ≥ 8 instruments (with scrolling)
   ✓ Tap first instrument

2. Order Placement
   ✓ Open order sheet
   ✓ Select BUY side
   ✓ Select MARKET type
   ✓ Enter quantity
   ✓ Place order
   ✓ Verify success feedback

3. Order Validation
   ✓ Navigate to Orders tab
   ✓ Verify order exists
   ✓ Validate order details (symbol, side, type, quantity, status)

4. Order Modification
   ✓ Tap Modify on latest order
   ✓ Change quantity
   ✓ Save changes
   ✓ Verify quantity updates
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## Test Coverage

### Core Trading Flows

| Test Case | Description | Severity |
|-----------|-------------|----------|
| **Watchlist Validation** | Verify watchlist loads with minimum instruments | High |
| **Order Sheet Opening** | Tap instrument opens order placement sheet | High |
| **BUY MARKET Order** | Place market buy order with quantity validation | Critical |
| **Order History Validation** | Verify order appears in orders screen with correct details | High |
| **Order Modification** | Modify existing order quantity | Medium |
| **Order Cancellation** | Cancel open order | Medium |

### Validation Points

1. **Watchlist Screen**
    - Screen loads successfully
    - Minimum 8 instruments present
    - Instrument symbols and prices display correctly
    - Scrolling works for additional instruments

2. **Order Placement**
    - Order sheet opens with correct instrument
    - BUY/SELL selection works
    - MARKET/LIMIT type selection
    - Quantity input validation
    - Order placement success feedback

3. **Order Management**
    - Order appears in orders list
    - Correct symbol, side, type, quantity
    - Status validation (OPEN/PENDING/PLACED)
    - Modify functionality works
    - Cancel confirmation dialog

### Accessibility ID Locators

All tests use Flutter Semantics labels mapped to Accessibility IDs:

```java
// Watchlist locators
find.byValueKey("watchlist_screen")
find.byValueKey("watchlist_item_0")
find.byValueKey("watchlist_symbol_0")

// Order sheet locators  
find.byValueKey("order_sheet")
find.byValueKey("side_buy")
find.byValueKey("type_market")
find.byValueKey("input_qty")
find.byValueKey("place_order_button")

// Orders screen locators
find.byValueKey("orders_screen")
find.byValueKey("order_row_0")
find.byValueKey("order_symbol_0")
find.byValueKey("order_modify_0")
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## Locator Strategy

### Why Accessibility IDs Only?
- **Stability**: Accessibility IDs are tied to Flutter Semantics tree, which is stable across app updates
- **Performance**: Faster lookup compared to XPath
- **Readability**: Clear, descriptive identifiers
- **Cross-Platform**: Works consistently on Android and iOS

### Flutter Semantics Configuration
For the app under test, ensure proper Semantics labels:

```dart
// Flutter widget with Semantics
Semantics(
  label: 'Buy Button',
  value: 'Tap to buy',
  child: ElevatedButton(
    onPressed: () => placeOrder(),
    child: Text('BUY'),
  ),
)
```

### Available Locators in Trading App

| Screen | Key Pattern | Example | Purpose |
|--------|------------|---------|---------|
| **Watchlist** | `watchlist_item_{index}` | `watchlist_item_0` | Instrument row |
| **Watchlist** | `watchlist_symbol_{index}` | `watchlist_symbol_0` | Instrument symbol |
| **Order Sheet** | `side_{buy/sell}` | `side_buy` | Order side selection |
| **Order Sheet** | `type_{market/limit}` | `type_market` | Order type selection |
| **Orders** | `order_row_{index}` | `order_row_0` | Order in list |
| **Orders** | `order_modify_{index}` | `order_modify_0` | Modify button |
| **Navigation** | `nav_{watchlist/orders}` | `nav_orders` | Bottom navigation |

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## Best Practices

### 1. Deterministic Waits
```java
// ✅ Use explicit waits
wait.until(ExpectedConditions.presenceOfElementLocated(
    AppiumBy.accessibilityId("watchlist_screen")));

// ❌ Avoid hard sleeps
Thread.sleep(5000);
```

### 2. Page Object Model
- Each screen has its own Page class
- Locators centralized in page classes
- Business logic separated from test steps

### 3. Reusable Helpers
```java
public class TradingHelpers {
    public void placeBuyMarketOrder(String symbol, String quantity) {
        // Reusable order placement logic
    }
    
    public Map<String, String> getOrderDetails(int index) {
        // Reusable order data extraction
    }
}
```

### 4. Comprehensive Logging
```java
System.out.println("✅ Order placed successfully");
System.out.println("⚠️  Only " + count + " instruments found");
System.out.println("❌ Element not found: " + locator);
```

### 5. Screenshot on Failure
```java
@AfterMethod
public void captureScreenshotOnFailure(ITestResult result) {
    if (result.getStatus() == ITestResult.FAILURE) {
        // Capture screenshot logic
    }
}
```

### 6. Retry Mechanism
```java
public boolean waitForElementWithRetry(String accessibilityId, int maxRetries) {
    for (int i = 0; i < maxRetries; i++) {
        try {
            WebElement element = driver.findElement(
                AppiumBy.accessibilityId(accessibilityId));
            return element.isDisplayed();
        } catch (Exception e) {
            Thread.sleep(1000);
        }
    }
    return false;
}
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## CI/CD Integration

### GitHub Actions Workflow
```yaml
name: Trading App Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up JDK 11
      uses: actions/setup-java@v3
      with:
        java-version: '11'
        distribution: 'temurin'
    
    - name: Start Appium Server
      run: |
        npm install -g appium@next
        appium --log-level info &
        sleep 10
    
    - name: Run Tests
      run: mvn clean test
    
    - name: Upload Test Reports
      uses: actions/upload-artifact@v3
      if: always()
      with:
        name: test-reports
        path: target/surefire-reports/
```

### Docker Configuration
```dockerfile
FROM openjdk:11-jdk-slim

# Install dependencies
RUN apt-get update && apt-get install -y \
    nodejs \
    npm \
    android-sdk \
    && npm install -g appium@next

# Copy project files
COPY . /app
WORKDIR /app

# Run tests
CMD ["mvn", "clean", "test"]
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## Troubleshooting

### Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| **APK not found** | Place APK in project root or set `APK_PATH` environment variable |
| **Appium connection failed** | Ensure Appium server is running on `http://127.0.0.1:4723` |
| **Element not found** | Check Accessibility IDs match Flutter Semantics labels |
| **Insufficient instruments** | Test handles scrolling; adjust assertion if app has fewer than 8 instruments |
| **Non-tradable instruments** | Skip NIFTY/BANKNIFTY; use RELIANCE/TCS instead |
| **Flaky tests** | Increase wait timeouts, add retry logic, verify app state |

### Debug Commands
```bash
# Check Appium server
curl http://127.0.0.1:4723/status

# List connected devices
adb devices

# Check app package
adb shell pm list packages | grep trading

# View app logs
adb logcat | grep -i flutter
```

### Test Debug Mode
```java
@Test
public void debugEnvironment() {
    System.out.println("Java Version: " + System.getProperty("java.version"));
    System.out.println("Current Dir: " + System.getProperty("user.dir"));
    System.out.println("APK Path: " + System.getenv("APK_PATH"));
    
    // Dump page source for debugging
    String pageSource = driver.getPageSource();
    System.out.println("Page source length: " + pageSource.length());
}
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- CONTRIBUTING -->
## Contributing

Contributions are what make the open source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Development Guidelines
- Follow Page Object Model pattern
- Use only Accessibility ID locators (no XPath)
- Add comprehensive logging
- Include error handling and retry logic
- Write meaningful test assertions
- Update documentation accordingly

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- CONTACT -->
## Contact

Shashank Sanket - [shashank.sanket1995@gmail.com](mailto:shashank.sanket1995@gmail.com)

Project Link: [https://github.com/shashankshampi/flutter-trading-automation](https://github.com/shashankshampi/flutter-trading-automation)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- MARKDOWN LINKS & IMAGES -->
[appium-url]: https://appium.io/
[java-url]: https://www.java.com/
[testng-url]: https://testng.org/
[maven-url]: https://maven.apache.org/
[flutter-url]: https://flutter.dev/