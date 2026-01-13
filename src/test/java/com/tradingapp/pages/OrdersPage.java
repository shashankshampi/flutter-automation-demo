package com.tradingapp.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class OrdersPage {
  private final AppiumDriver driver;
  private final WebDriverWait wait;

  public OrdersPage(AppiumDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  public void open() {
    // Navigate to Orders tab
    WebElement ordersTab = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("nav_orders")));
    ordersTab.click();

    // Wait for orders screen
    wait.until(ExpectedConditions.presenceOfElementLocated(
        AppiumBy.id("orders_screen")));
    System.out.println("Orders screen opened");
  }

  public void assertLatestOrder(String expectedSymbol, String expectedSide,
      String expectedType, String expectedQuantity) {
    // Wait for order to appear
    wait.until(ExpectedConditions.presenceOfElementLocated(
        AppiumBy.id("order_row_0")));

    // Get order details
    String symbol = driver.findElement(
        AppiumBy.id("order_symbol_0")).getText();
    String side = driver.findElement(
        AppiumBy.id("order_side_0")).getText();
    String type = driver.findElement(
        AppiumBy.id("order_type_0")).getText();
    String quantity = driver.findElement(
        AppiumBy.id("order_qty_0")).getText();
    String status = driver.findElement(
        AppiumBy.id("order_status_0")).getText();

    System.out.println("Latest order details:");
    System.out.println("  Symbol: " + symbol);
    System.out.println("  Side: " + side);
    System.out.println("  Type: " + type);
    System.out.println("  Quantity: " + quantity);
    System.out.println("  Status: " + status);

    // Assertions
    if (!expectedSymbol.isEmpty()) {
      Assert.assertEquals(symbol, expectedSymbol, "Symbol mismatch");
    }

    Assert.assertTrue(side.toUpperCase().contains(expectedSide.toUpperCase()),
        "Side should contain: " + expectedSide);
    Assert.assertTrue(type.toUpperCase().contains(expectedType.toUpperCase()),
        "Type should contain: " + expectedType);
    Assert.assertTrue(quantity.contains(expectedQuantity),
        "Quantity should contain: " + expectedQuantity);

    // Validate status is one of expected values
    String upperStatus = status.toUpperCase();
    Assert.assertTrue(upperStatus.contains("OPEN") ||
            upperStatus.contains("PENDING") ||
            upperStatus.contains("PLACED"),
        "Status should be OPEN/PENDING/PLACED, got: " + status);
  }

  public void tapModifyLatest() {
    WebElement modifyButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("order_modify_0")));
    modifyButton.click();
    System.out.println("Clicked modify on latest order");
  }
}