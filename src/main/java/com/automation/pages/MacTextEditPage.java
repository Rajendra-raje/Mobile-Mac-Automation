package com.automation.pages;

import io.appium.java_client.mac.Mac2Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.List;

/**
 * Page Object Model representing the native macOS TextEdit application.
 * Controls file instantiation, format mutation, and native document save flows.
 */
public class MacTextEditPage {
    private final Mac2Driver driver;

    // Locator targeting the core multi-line text input canvas view component
    private final By documentAreaLocator = By.className("XCUIElementTypeTextView");

    public MacTextEditPage(Mac2Driver driver) {
        this.driver = driver;
    }

    /**
     * Instantiates a new workspace, toggles plain text formatting, and populates
     * the data manifest.
     * 
     * @param records List of strings containing calculated operations and run data.
     */
    public void writeSummaryReport(List<String> records) throws InterruptedException {
        // Open a new document window (Command + N)
        new Actions(driver).keyDown("\uE03D").sendKeys("n").keyUp("\uE03D").perform();
        Thread.sleep(800);

        // Convert file type configuration to Plain Text mode from Rich Text (Command +
        // Shift + T)
        new Actions(driver)
                .keyDown("\uE03D").keyDown("\uE008").sendKeys("t")
                .keyUp("\uE03D").keyUp("\uE008")
                .perform();
        Thread.sleep(500);

        WebElement docArea = driver.findElement(documentAreaLocator);
        docArea.click();

        StringBuilder reportBuilder = new StringBuilder();
        reportBuilder.append("=== SYSTEM POM EXECUTION REPORT ===\n");
        for (String record : records) {
            reportBuilder.append(record).append("\n");
        }

        new Actions(driver).sendKeys(reportBuilder.toString()).perform();
    }

    /**
     * Invokes the system save sheet context, passes the absolute file path, and
     * serializes data to disk.
     * 
     * @param fullPath The target destination path including file name extension
     *                 boundaries.
     */
    public void saveAndCloseDocument(String fullPath) throws InterruptedException {
        // Trigger the standard OS Save dialog sequence (Command + S)
        new Actions(driver).keyDown("\uE03D").sendKeys("s").keyUp("\uE03D").perform();
        Thread.sleep(1200);

        // Launch the direct path routing modal panel overlay (Command + Shift + G)
        new Actions(driver)
                .keyDown("\uE03D").keyDown("\uE008").sendKeys("g")
                .keyUp("\uE03D").keyUp("\uE008")
                .perform();
        Thread.sleep(1000);

        // Type the full file system destination target path string
        new Actions(driver).sendKeys(fullPath).perform();
        Thread.sleep(800);

        // Confirm the directory folder resolution within the save navigation interface
        new Actions(driver).sendKeys("\n").perform();
        Thread.sleep(800);

        // Finalize the save operation to commit data blocks onto the persistent storage
        // layer
        new Actions(driver).sendKeys("\n").perform();
        Thread.sleep(2000);
    }
}