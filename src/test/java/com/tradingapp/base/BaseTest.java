package com.tradingapp.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
  protected AppiumDriver driver;

  @BeforeClass
  public void setUp() throws Exception {

    DesiredCapabilities caps = new DesiredCapabilities();

    caps.setCapability("platformName", "Android");
    caps.setCapability("appium:automationName", "Flutter");
    caps.setCapability("appium:disableIdLocatorAutocompletion", true);
    caps.setCapability("appium:automationName", "UiAutomator2");
    caps.setCapability("appium:deviceName", "Android Emulator");
    caps.setCapability("appium:newCommandTimeout", 300);
    caps.setCapability("appium:disableIdLocatorAutocompletion", true);

    String userDir = System.getProperty("user.dir");
    String apkPath = userDir + "/app-debug.apk";
    System.out.println("APK Path: " + apkPath);

    caps.setCapability("appium:app", apkPath);
    caps.setCapability("appium:appActivity", ".MainActivity");

    driver = new AndroidDriver(
        new URL("http://127.0.0.1:4723"),
        caps
    );

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }
  @AfterClass
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }

  protected void logAppState() {
    try {
      String pageSource = driver.getPageSource();
      // Simple log of page source length
      System.out.println("Page source length: " + pageSource.length() + " characters");

      // Check for watchlist patterns
      if (pageSource.contains("watchlist")) {
        System.out.println("Found 'watchlist' in page source");
      }
    } catch (Exception e) {
      System.out.println("Error logging app state: " + e.getMessage());
    }
  }
}