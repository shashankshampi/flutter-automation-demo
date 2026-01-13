package com.tradingapp.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ModifyOrderPage {
  private final AppiumDriver driver;
  private final WebDriverWait wait;

  public ModifyOrderPage(AppiumDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  public void changeQty(int newQuantity) {
    // Wait for modify sheet
    wait.until(ExpectedConditions.presenceOfElementLocated(
        AppiumBy.accessibilityId("modify_sheet")));

    // Enter new quantity
    WebElement qtyInput = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.accessibilityId("modify_qty_input")));
    qtyInput.click();
    qtyInput.clear();
    qtyInput.sendKeys(String.valueOf(newQuantity));
    System.out.println("Changed quantity to: " + newQuantity);

    // Save changes
    WebElement saveButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.accessibilityId("modify_save_button")));
    saveButton.click();
    System.out.println("Saved modifications");
  }
}