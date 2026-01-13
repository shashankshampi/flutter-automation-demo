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
    <a href="#quick-start">Quick Start</a>
    ·
    <a href="#test-coverage">Test Coverage</a>
    ·
    <a href="#troubleshooting">Troubleshooting</a>
  </p>
</div>

<div align="center">

⚠️ **IMPORTANT FIRST STEP** ⚠️

**Before running any tests, you MUST place your APK file in the project root!**

  ```bash
  # Copy your APK to the project directory
  cp /path/to/app-debug.apk .
  
  # OR download the provided APK
  wget https://drive.google.com/file/d/1oOdbLcCfIENo8RBtoKjO0qc7GaZXl1Uj/view?usp=sharing -O app-debug.apk
  ```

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
      <a href="#quick-start">Quick Start</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#setup-instructions">Setup Instructions</a></li>
        <li><a href="#project-structure">Project Structure</a></li>
      </ul>
    </li>
    <li><a href="#test-execution">Test Execution</a></li>
    <li><a href="#test-coverage">Test Coverage</a></li>
    <li><a href="#locator-strategy">Locator Strategy</a></li>
    <li><a href="#best-practices">Best Practices</a></li>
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
## Quick Start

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

### Setup Instructions

#### 🔴 **CRITICAL FIRST STEP: Add APK to Project Root**

**Before running any tests, you MUST place the APK file in the project root directory.**

Download the APK from the provided link and place it in your project:

```bash
# Navigate to your project directory
cd flutter-automation-demo

# IMPORTANT: Place the APK file in the project root
# Option 1: Copy from your downloads
cp ~/Downloads/app-debug.apk .

# Option 2: Download directly (if available)
# wget https://drive.google.com/file/d/1oOdbLcCfIENo8RBtoKjO0qc7GaZXl1Uj/view?usp=sharing -O app-debug.apk

# Verify the APK exists
ls -la app-debug.apk
```

**Expected file structure after adding APK:**
```
flutter-automation-demo/
├── app-debug.apk          # ⚠️ YOU MUST ADD THIS FILE ⚠️
├── src/
├── pom.xml
├── testng.xml
└── README.md
```

#### 1. Clone and Setup Project

```bash
# Clone the repository
git clone https://github.com/yourusername/flutter-trading-automation.git
cd flutter-trading-automation

# ⚠️ IMPORTANT: Add APK to project root (see step above)

# Install dependencies
mvn clean compile
```

#### 2. Alternative APK Location Options

If you can't place the APK in the root, use these alternatives:

**Option A: Set environment variable**
```bash
export APK_PATH="/full/path/to/your/app-debug.apk"
mvn clean test
```

**Option B: Create symlink**
```bash
ln -s /full/path/to/your/app-debug.apk app-debug.apk
```

**Option C: Update pom.xml**
```xml
<!-- In pom.xml, add system property -->
<systemPropertyVariables>
    <apk.path>/full/path/to/your/app-debug.apk</apk.path>
</systemPropertyVariables>
```

#### 3. Verify APK Setup

Run this command to verify your APK is correctly placed:
```bash
# Check if APK exists
if [ -f "app-debug.apk" ]; then
    echo "✅ APK found: $(pwd)/app-debug.apk"
    echo "✅ File size: $(du -h app-debug.apk | cut -f1)"
else
    echo "❌ ERROR: app-debug.apk not found in $(pwd)"
    echo "   Please copy your APK to this directory"
    exit 1
fi
```

### Project Structure

**After adding APK, your project should look like this:**
```
flutter-automation-demo/
├── app-debug.apk                  # ⚠️ REQUIRED: Flutter app APK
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
└── README.md                      # This file
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- USAGE EXAMPLES -->
## Test Execution

### Before Running Tests

**IMPORTANT**: Ensure you have completed these steps:

1. ✅ **APK placed** in project root (`app-debug.apk`)
2. ✅ **Appium server** is running
3. ✅ **Android emulator/device** is connected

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

### Run Specific Tests
```bash
# Run debug test only (checks APK and setup)
mvn test -Dtest=TradingFlowTest#debugWatchlistTest

# Run full trading flow
mvn test -Dtest=TradingFlowTest#fullTradingFlow

# Run with verbose logging
mvn test -Dsurefire.printSummary=true -Dtest=TradingFlowTest
```

### Test Execution Flow
```
1. APK Validation
   ✓ Check app-debug.apk exists in project root
   ✓ Verify APK is valid and accessible

2. Watchlist Validation
   ✓ Load watchlist screen
   ✓ Verify ≥ 8 instruments (with scrolling)
   ✓ Tap first instrument

3. Order Placement
   ✓ Open order sheet
   ✓ Select BUY side
   ✓ Select MARKET type
   ✓ Enter quantity
   ✓ Place order
   ✓ Verify success feedback

4. Order Validation
   ✓ Navigate to Orders tab
   ✓ Verify order exists
   ✓ Validate order details (symbol, side, type, quantity, status)

5. Order Modification
   ✓ Tap Modify on latest order
   ✓ Change quantity
   ✓ Save changes
   ✓ Verify quantity updates
```

### Common Test Commands

| Command | Purpose |
|---------|---------|
| `mvn clean test` | Run all tests |
| `mvn test -Dtest=TradingFlowTest` | Run specific test class |
| `mvn test -Dtest=TradingFlowTest#debugWatchlistTest` | Run single test method |
| `mvn test -Dapk.path=/custom/path/app-debug.apk` | Use custom APK path |

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## Test Coverage

### Core Trading Flows

| Test Case | Description | Severity |
|-----------|-------------|----------|
| **APK Setup Validation** | Verify APK exists and is accessible | Critical |
| **Watchlist Validation** | Verify watchlist loads with minimum instruments | High |
| **Order Sheet Opening** | Tap instrument opens order placement sheet | High |
| **BUY MARKET Order** | Place market buy order with quantity validation | Critical |
| **Order History Validation** | Verify order appears in orders screen with correct details | High |
| **Order Modification** | Modify existing order quantity | Medium |

### Validation Points

1. **APK Setup**
   - `app-debug.apk` exists in project root
   - APK is readable and valid Android package
   - Appium can install and launch the app

2. **Watchlist Screen**
   - Screen loads successfully
   - Minimum 8 instruments present
   - Instrument symbols and prices display correctly
   - Scrolling works for additional instruments

3. **Order Placement**
   - Order sheet opens with correct instrument
   - BUY/SELL selection works
   - MARKET/LIMIT type selection
   - Quantity input validation
   - Order placement success feedback

4. **Order Management**
   - Order appears in orders list
   - Correct symbol, side, type, quantity
   - Status validation (OPEN/PENDING/PLACED)
   - Modify functionality works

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

### 1. APK Management
```bash
# Always verify APK before running tests
if [ ! -f "app-debug.apk" ]; then
    echo "❌ ERROR: app-debug.apk not found in $(pwd)"
    echo "   Please copy the APK to this directory first"
    exit 1
fi
```

### 2. Deterministic Waits
```java
// ✅ Use explicit waits
wait.until(ExpectedConditions.presenceOfElementLocated(
    AppiumBy.accessibilityId("watchlist_screen")));

// ❌ Avoid hard sleeps
Thread.sleep(5000);
```

### 3. Page Object Model
- Each screen has its own Page class
- Locators centralized in page classes
- Business logic separated from test steps

### 4. Comprehensive Logging
```java
System.out.println("✅ APK loaded successfully");
System.out.println("✅ Watchlist screen loaded");
System.out.println("⚠️  Found " + count + " instruments (expected ≥ 8)");
System.out.println("❌ Element not found: " + locator);
```

### 5. Error Handling for APK Issues
```java
try {
    // Test execution
} catch (Exception e) {
    if (e.getMessage().contains("app") || e.getMessage().contains("APK")) {
        System.err.println("❌ APK-related error: " + e.getMessage());
        System.err.println("💡 Solution: Ensure app-debug.apk is in project root");
    }
    throw e;
}
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

## Troubleshooting

### Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| **❌ APK not found** | **CRITICAL**: Place `app-debug.apk` in project root directory |
| **❌ "app-debug.apk does not exist"** | Run: `cp /path/to/app-debug.apk .` in project root |
| **❌ Appium connection failed** | Ensure Appium server is running on `http://127.0.0.1:4723` |
| **❌ Element not found** | Check Accessibility IDs match Flutter Semantics labels |
| **⚠️ Insufficient instruments** | Test handles scrolling; adjust assertion if app has fewer than 8 instruments |
| **⚠️ Non-tradable instruments** | Skip NIFTY/BANKNIFTY; use RELIANCE/TCS instead |
| **⚠️ Flaky tests** | Increase wait timeouts, add retry logic, verify app state |

Run it with:
```bash
chmod +x verify_setup.sh
./verify_setup.sh
```

### Debug Commands
```bash
# 1. Verify APK location
ls -la app-debug.apk

# 2. Check Appium server
curl http://127.0.0.1:4723/status

# 3. List connected devices
adb devices

# 4. Check app package
adb shell pm list packages | grep -i trading

# 5. View app logs for debugging
adb logcat | grep -i flutter

# 6. Run with debug output
mvn test -Dtest=TradingFlowTest#debugWatchlistTest -X
```

### APK Location Solutions

If you're having APK location issues:

**Solution 1: Use absolute path**
```bash
export APK_PATH="/Users/yourname/Downloads/app-debug.apk"
mvn clean test
```

**Solution 2: Create setup script**
```bash
#!/bin/bash
# setup.sh
APK_SOURCE="/path/to/your/app-debug.apk"
PROJECT_ROOT="$(pwd)"

if [ ! -f "$PROJECT_ROOT/app-debug.apk" ]; then
    echo "Copying APK from $APK_SOURCE to project root..."
    cp "$APK_SOURCE" "$PROJECT_ROOT/"
fi

echo "Starting tests..."
mvn clean test
```

**Solution 3: Update BaseTest.java** (temporary fix)
```java
// Change the APK path in BaseTest.java
String apkPath = "/absolute/path/to/your/app-debug.apk";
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

<p align="right">(<a href="#readme-top">back to top</a>)</p>

<!-- MARKDOWN LINKS & IMAGES -->
[appium-url]: https://appium.io/
[java-url]: https://www.java.com/
[testng-url]: https://testng.org/
[maven-url]: https://maven.apache.org/
[flutter-url]: https://flutter.dev/

</div>