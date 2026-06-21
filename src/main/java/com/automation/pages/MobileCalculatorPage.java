package com.automation.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MobileCalculatorPage {
    private AppiumDriver driver;
    private WebDriverWait wait;
    private final String packageId = "com.google.android.calculator:id/";

    public MobileCalculatorPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(packageId + "result_preview")));
    }

    public void pressDigit(String digit) {
        driver.findElement(By.id(packageId + "digit_" + digit)).click();
    }

    public void pressOperation(String op) {
        String elementId = "";
        switch (op.toLowerCase()) {
            case "add":
            case "+":
                elementId = "op_add";
                break;
            case "sub":
            case "-":
                elementId = "op_sub";
                break;
            case "mul":
            case "*":
            case "x":
                elementId = "op_mul";
                break;
            case "div":
            case "/":
            case "÷":
                elementId = "op_div";
                break;
            case "equals":
                elementId = "eq";
                break;
        }
        driver.findElement(By.id(packageId + elementId)).click();
    }

    public String getDisplayResult() {
        WebElement resultField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.TextView[@resource-id='" + packageId + "result_final']")));
        return resultField.getText().trim();
    }

    public void clearDisplay() {
        try {
            driver.findElement(By.id(packageId + "clr")).click();
        } catch (Exception e) {
            driver.findElement(By.id(packageId + "del")).click();
        }
    }

    /**
     * Taps the top right overflow option menu and wipes the device's calculations
     * cache.
     */
    public void clearFullHistory() {
        // Click More Options (Three Vertical Dots Menu Element)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.ImageView[@content-desc='More options']"))).click();

        // Select 'History' item from list layer view
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.TextView[@text='Clear history']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(
                        "//android.widget.Button[@resource-id='android:id/button1' or @text='Clear' or contains(@text,'CLEAR')]")))
                .click();

        // Confirm clearing alert pop-up window focus matrix if present
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("android:id/button1"))).click(); // Clicks "Clear" confirmation dialog button
        } catch (Exception ignored) {
            // Context fallthrough handled if confirmation alert bypasses natively
        }
    }
}