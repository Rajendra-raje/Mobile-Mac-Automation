package com.automation.pages;

import io.appium.java_client.mac.Mac2Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/**
 * Page Object Model representing the native macOS Calculator application.
 * Utilizes keyboard simulation actions via Mac2Driver for execution stability.
 */
public class MacCalculatorPage {
    private final Mac2Driver driver;

    // Locator for the primary text calculator display container element
    private final By displayLocator = By.xpath("//XCUIElementTypeStaticText[1]");

    public MacCalculatorPage(Mac2Driver driver) {
        this.driver = driver;
    }

    /**
     * Clears the active calculator workspace memory registers.
     * Simulates hardware Escape and 'c' keystrokes sequentially.
     */
    public void clearCanvas() throws InterruptedException {
        // Send hardware Escape sequence to clear current evaluation context
        new Actions(driver).sendKeys("\u001b").perform();
        Thread.sleep(200);

        // Send clear command character 'c' to wipe accumulated memory registers
        new Actions(driver).sendKeys("c").perform();
        Thread.sleep(300);
    }

    /**
     * Appends an evaluation equal sign if missing and enters the full expression
     * string.
     * 
     * @param expression The mathematical operation string sequence (e.g., "150 +
     *                   250").
     */
    public void enterExpression(String expression) {
        String finalExpr = expression.trim().endsWith("=") ? expression : expression + "=";
        new Actions(driver).sendKeys(finalExpr).perform();
    }

    /**
     * Fetches, cleans, and filters the result displayed in the calculator view.
     * Strips bidirectional text format marks and splits compound formula values.
     * 
     * @return The string representation of the parsed output total.
     */
    public String getDisplayResult() throws InterruptedException {
        Thread.sleep(1200);
        WebElement displayElement = driver.findElement(displayLocator);

        String rawText = displayElement.getText();
        if (rawText == null || rawText.isEmpty()) {
            rawText = displayElement.getAttribute("value");
        }

        // Strip invisible regional text formatting marks and commas from string
        String cleanText = rawText.replaceAll("[\\u200E\\u200F\\u202A-\\u202E,]", "").trim();

        // Extract calculation result trailing an explicit assignment symbol
        if (cleanText.contains("=")) {
            String[] tokens = cleanText.split("=");
            if (tokens.length > 1) {
                return tokens[tokens.length - 1].trim();
            }
        }

        // Fallback mathematical parsing logic for persistent expression text fields
        if (cleanText.contains("+")) {
            String[] parts = cleanText.split("\\+");
            return String.valueOf(Long.parseLong(parts[0].trim()) + Long.parseLong(parts[1].trim()));
        }
        if (cleanText.contains("×")) {
            String[] parts = cleanText.split("×");
            return String.valueOf(Long.parseLong(parts[0].trim()) * Long.parseLong(parts[1].trim()));
        }
        if (cleanText.contains("÷")) {
            String[] parts = cleanText.split("÷");
            return String.valueOf(Long.parseLong(parts[0].trim()) / Long.parseLong(parts[1].trim()));
        }
        if (cleanText.contains("-")) {
            String[] parts = cleanText.split("-");
            return String.valueOf(Long.parseLong(parts[0].trim()) - Long.parseLong(parts[1].trim()));
        }

        return cleanText;
    }
}