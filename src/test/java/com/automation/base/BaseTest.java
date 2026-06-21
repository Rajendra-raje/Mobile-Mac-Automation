package com.automation.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.mac.Mac2Driver;
import io.appium.java_client.mac.options.Mac2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.ExtentTest;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Base automation configuration setup initializing the Appium driver sessions,
 * driver lifecycles, and cross-platform unified reporting configurations.
 */
public class BaseTest {

    protected AppiumDriver driver;
    protected List<String> reportLogs = new ArrayList<>();
    protected static ExtentReports extent;
    protected static ExtentTest extentTest;
    private String reportFileName;

    /**
     * Set up the global reporting engine instance before any test suites execute.
     */
    @BeforeSuite
    public void globalSetup() {
        // Generate a clean runtime timestamp string (e.g., 20260621_183050)
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        reportFileName = "Automation_Report_" + timestamp + ".html";

        // Target the dedicated test-reports path root directory folder
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-reports/" + reportFileName);
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        System.out.println("[INFO] Unified Extent Reporting Engine Initialized.");
    }

    /**
     * Initializes a native macOS Appium session for the specified application
     * bundle identifier.
     * * @param bundleId The unique package or bundle signature of the target
     * desktop application.
     * 
     * @return An active instance of Mac2Driver.
     */
    public Mac2Driver initializeMacDriverForApp(String bundleId) throws MalformedURLException {
        Mac2Options options = new Mac2Options();
        options.setBundleId(bundleId);
        options.setAutomationName("Mac2");
        options.setCapability("appium:newCommandTimeout", 10);
        options.setCapability("appium:terminateApp", true);

        URL url = URI.create("http://127.0.0.1:4723/").toURL();
        driver = new Mac2Driver(url, options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return (Mac2Driver) driver;
    }

    /**
     * Initializes a native Android Appium driver session targeting the Google
     * Calculator application.
     * * @return An active instance of AndroidDriver.
     */
    public AndroidDriver initializeAndroidDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");

        // Target capabilities for the verified Google Calculator installation
        options.setAppPackage("com.google.android.calculator");
        options.setAppActivity("com.android.calculator2.Calculator");

        // Maintain runtime cache states and prevent background app uninstalls
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(30));

        String sdkHome = System.getProperty("user.home") + "/Library/Android/sdk";
        options.setCapability("appium:androidHome", sdkHome);

        URL url = URI.create("http://127.0.0.1:4723/").toURL();
        driver = new AndroidDriver(url, options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return (AndroidDriver) driver;
    }

    /**
     * Standard teardown hook to clean up and close active app driver context loops
     * after each test method.
     */
    @AfterMethod
    public void quitSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Global runner teardown processing the aggregated report metrics into the
     * final HTML presentation asset.
     */
    @AfterSuite
    public void globalTeardown() {
        if (extent != null) {
            extent.flush();
            System.out.println("[INFO] Unified Extent Report generated at: test-reports/" + reportFileName);
        }
    }
}