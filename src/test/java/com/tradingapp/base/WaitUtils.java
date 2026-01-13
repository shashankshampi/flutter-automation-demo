package com.tradingapp.base;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

  private final AppiumDriver driver;

  public WaitUtils(AppiumDriver driver) {
    this.driver = driver;
  }

  /**
   * Wait until the element is visible on screen.
   * Default timeout: 3 seconds (can be overridden)
   */
  public void waitVisible(By locator) {
    waitVisible(locator, 3);
  }

  /**
   * Wait until the element is visible on screen with custom timeout.
   */
  public void waitVisible(By locator, int timeoutSeconds) {
    new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
        .pollingEvery(Duration.ofMillis(500))
        .until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  /**
   * Wait until the element is no longer visible.
   */
  public void waitGone(By locator) {
    waitGone(locator, 3);
  }

  /**
   * Wait until the element is gone with custom timeout.
   */
  public void waitGone(By locator, int timeoutSeconds) {
    new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
        .pollingEvery(Duration.ofMillis(500))
        .until(ExpectedConditions.invisibilityOfElementLocated(locator));
  }
}
