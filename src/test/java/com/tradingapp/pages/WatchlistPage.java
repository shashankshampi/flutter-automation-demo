package com.tradingapp.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WatchlistPage {
  private final AppiumDriver driver;
  private final WebDriverWait wait;

  public WatchlistPage(AppiumDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  public void assertLoaded() {
    wait.until(ExpectedConditions.presenceOfElementLocated(
        AppiumBy.id("watchlist_screen")));
    System.out.println("Watchlist screen loaded successfully");
  }

  public int getInstrumentCount() {
    try {
      // Wait for list to be present
      wait.until(ExpectedConditions.presenceOfElementLocated(
          AppiumBy.id("watchlist_list")));

      // First, try to get count without scrolling
      Set<String> foundIndices = new HashSet<>();

      // Look for visible items
      for (int i = 0; i < 10; i++) {
        try {
          WebElement item = driver.findElement(
              AppiumBy.id("watchlist_item_" + i));
          if (item.isDisplayed()) {
            foundIndices.add(String.valueOf(i));
          }
        } catch (Exception e) {
          break; // No more items at this index
        }
      }

      System.out.println("Initially found " + foundIndices.size() + " visible instruments");

      // If we have less than 8, try scrolling to find more
      if (foundIndices.size() < 8) {
        System.out.println("Scrolling to find more instruments...");

        // Scroll down and check again
        scrollDown();

        // Wait a bit for new items to load
        Thread.sleep(1000);

        // Check for more items after scroll
        for (int i = 0; i < 10; i++) {
          try {
            if (!foundIndices.contains(String.valueOf(i))) {
              WebElement item = driver.findElement(
                  AppiumBy.id("watchlist_item_" + i));
              if (item.isDisplayed()) {
                foundIndices.add(String.valueOf(i));
              }
            }
          } catch (Exception e) {
            // Continue checking other indices
          }
        }

        System.out.println("After scrolling, found " + foundIndices.size() + " total instruments");
      }

      // Alternative method: Count using pattern matching
      try {
        List<WebElement> patternItems = driver.findElements(
            AppiumBy.xpath("//*[starts-with(@content-desc, 'watchlist_item_')]"));
        System.out.println("Pattern matching found " + patternItems.size() + " instruments");

        // Return the larger count
        return Math.max(foundIndices.size(), patternItems.size());
      } catch (Exception e) {
        return foundIndices.size();
      }

    } catch (Exception e) {
      System.out.println("Error counting instruments: " + e.getMessage());
      return 0;
    }
  }

  // Scroll method for Android
  private void scrollDown() {
    try {
      Dimension size = driver.manage().window().getSize();
      int startX = size.width / 2;
      int startY = (int) (size.height * 0.7);
      int endY = (int) (size.height * 0.3);

      PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
      Sequence scroll = new Sequence(finger, 0);

      scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
      scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
      scroll.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
      scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

      driver.perform(Arrays.asList(scroll));

    } catch (Exception e) {
      System.out.println("Scroll failed: " + e.getMessage());
    }
  }

  // Method to scroll until an instrument is found
  public void scrollToInstrument(int targetIndex) {
    int maxScrolls = 2;

    for (int attempt = 0; attempt < maxScrolls; attempt++) {
      try {
        WebElement element = driver.findElement(
            AppiumBy.id("watchlist_item_" + targetIndex));
        if (element.isDisplayed()) {
          System.out.println("Instrument at index " + targetIndex + " is visible");
          return;
        }
      } catch (Exception e) {
        // Element not found or not visible
      }

      // Scroll down
      scrollDown();
      System.out.println("Scrolled (attempt " + (attempt + 1) + ")");

      // Small delay for content to load
      try {
        Thread.sleep(500);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }

    throw new RuntimeException("Could not find instrument at index " + targetIndex + " after scrolling");
  }

  public String tapFirstInstrument() {
    // Make sure first instrument is visible
    try {
      WebElement firstInstrument = driver.findElement(
          AppiumBy.id("watchlist_item_0"));
      if (!firstInstrument.isDisplayed()) {
        scrollToInstrument(0);
      }
    } catch (Exception e) {
      scrollToInstrument(0);
    }

    // Tap the first instrument
    WebElement firstInstrument = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("watchlist_item_0")));

    // Get symbol before tapping
    String symbol = "";
    try {
      WebElement symbolElement = driver.findElement(
          AppiumBy.id("watchlist_symbol_0"));
      symbol = symbolElement.getText();
      System.out.println("First instrument symbol: " + symbol);
    } catch (Exception e) {
      System.out.println("Could not get symbol, continuing anyway");
    }

    firstInstrument.click();
    System.out.println("Tapped first instrument");
    return symbol;
  }

  // Tap instrument by specific index (e.g., index 7 for the 8th instrument)
  public String tapInstrumentByIndex(int index) {
    // Scroll to make sure the instrument is visible
    scrollToInstrument(index);

    // Tap the instrument
    WebElement instrument = wait.until(
        ExpectedConditions.elementToBeClickable(
            AppiumBy.id("watchlist_item_" + index)));

    // Get symbol
    String symbol = "";
    try {
      WebElement symbolElement = driver.findElement(
          AppiumBy.id("watchlist_symbol_" + index));
      symbol = symbolElement.getText();
      System.out.println("Instrument at index " + index + " symbol: " + symbol);
    } catch (Exception e) {
      System.out.println("Could not get symbol for index " + index);
    }

    instrument.click();
    System.out.println("Tapped instrument at index " + index);
    return symbol;
  }

  // Debug method
  public void debugWatchlist() {
    System.out.println("=== DEBUG WATCHLIST ===");

    try {
      // Get all accessibility IDs
      List<WebElement> allElements = driver.findElements(
          AppiumBy.xpath("//*[@content-desc]"));

      System.out.println("Total elements with content-desc: " + allElements.size());

      // Filter for watchlist items
      Set<String> watchlistIds = new HashSet<>();
      for (WebElement element : allElements) {
        String desc = element.getAttribute("content-desc");
        if (desc != null && desc.contains("watchlist")) {
          watchlistIds.add(desc);
        }
      }

      System.out.println("Found " + watchlistIds.size() + " watchlist-related accessibility IDs:");
      for (String id : watchlistIds) {
        System.out.println("  - " + id);
      }

      // Check specific indices
      System.out.println("\nChecking specific indices 0-9:");
      for (int i = 0; i < 10; i++) {
        try {
          WebElement item = driver.findElement(
              AppiumBy.id("watchlist_item_" + i));
          System.out.println("  watchlist_item_" + i + ": " +
              (item.isDisplayed() ? "VISIBLE" : "NOT VISIBLE"));

          // Try to get symbol
          try {
            WebElement symbol = driver.findElement(
                AppiumBy.id("watchlist_symbol_" + i));
            System.out.println("    Symbol: " + symbol.getText());
          } catch (Exception e) {
            System.out.println("    Symbol: NOT FOUND");
          }
        } catch (Exception e) {
          System.out.println("  watchlist_item_" + i + ": NOT FOUND");
        }
      }

    } catch (Exception e) {
      System.out.println("Error in debug: " + e.getMessage());
    }
  }

  public String getSymbolAt(int index) {
    try {
      // Try to find without scrolling first
      WebElement symbolElement = driver.findElement(
          AppiumBy.id("watchlist_symbol_" + index));
      return symbolElement.getText();
    } catch (Exception e) {
      try {
        // If not found, scroll to it and try again
        scrollToInstrument(index);
        WebElement symbolElement = driver.findElement(
            AppiumBy.id("watchlist_symbol_" + index));
        return symbolElement.getText();
      } catch (Exception e2) {
        return "N/A";
      }
    }
  }

  public boolean validateAtLeast8Instruments() {
    int maxChecks = 10; // Check indices 0-9
    int foundCount = 0;

    for (int i = 0; i < maxChecks; i++) {
      try {
        WebElement item = driver.findElement(
            AppiumBy.id("watchlist_item_" + i));
        foundCount++;
        System.out.println("Found instrument at index " + i);

        if (foundCount >= 8) {
          return true;
        }
      } catch (Exception e) {
        // Item not found at this index
      }
    }

    System.out.println("Only found " + foundCount + " instruments in indices 0-" + (maxChecks-1));

    // Try one scroll and check again
    if (foundCount < 8) {
      System.out.println("Scrolling to find more...");
      scrollDown();

      // Wait and check again
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }

      // Re-check indices
      for (int i = 0; i < maxChecks; i++) {
        try {
          WebElement item = driver.findElement(
              AppiumBy.id("watchlist_item_" + i));
          if (!item.isDisplayed()) {
            continue;
          }

          // Check if we already counted this one
          boolean alreadyCounted = false;
          for (int j = 0; j < i; j++) {
            try {
              WebElement prevItem = driver.findElement(
                  AppiumBy.id("watchlist_item_" + j));
              if (prevItem.equals(item)) {
                alreadyCounted = true;
                break;
              }
            } catch (Exception e) {
              // Continue checking
            }
          }

          if (!alreadyCounted) {
            foundCount++;
            System.out.println("Found additional instrument at index " + i + " after scroll");
          }

          if (foundCount >= 8) {
            return true;
          }
        } catch (Exception e) {
          // Continue
        }
      }
    }

    return foundCount >= 8;
  }
}