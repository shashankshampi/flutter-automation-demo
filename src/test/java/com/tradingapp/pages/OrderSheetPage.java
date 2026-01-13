package com.tradingapp.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSheetPage {
  private final AppiumDriver driver;
  private final WebDriverWait wait;

  public OrderSheetPage(AppiumDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  public void assertVisible() {
    wait.until(ExpectedConditions.presenceOfElementLocated(
        AppiumBy.id("order_sheet")));
    System.out.println("Order sheet is visible");
  }

  public void assertClosed() {
    wait.until(ExpectedConditions.invisibilityOfElementLocated(
        AppiumBy.id("order_sheet")));
    System.out.println("Order sheet is closed");
  }

  public void placeBuyMarketOrder(int quantity) {
    // Select BUY
    WebElement buyButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("side_buy")));
    buyButton.click();
    System.out.println("Selected BUY");

    // Select MARKET
    WebElement marketButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("type_market")));
    marketButton.click();
    System.out.println("Selected MARKET");

    // Enter quantity
    WebElement qtyInput = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("input_qty")));
    qtyInput.click();
    qtyInput.clear();
    qtyInput.sendKeys(String.valueOf(quantity));
    System.out.println("Entered quantity: " + quantity);

    // Tap Place Order
    WebElement placeOrderButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("place_order_button")));
    placeOrderButton.click();
    System.out.println("Placed order");
  }
}