package com.automation.mobile;

import com.automation.base.BaseTest;
import com.automation.pages.MobileCalculatorPage;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Orchestrates the functional regression testing suite on the Android Mobile
 * platform.
 * Validates complex calculation sequences sequentially inside the official
 * Google Calculator app
 * and pipes the execution results directly into both the console and
 * ExtentReports.
 */
public class MobileCalcTest extends BaseTest {
    private MobileCalculatorPage calcPage;
    private List<String> reportLogs = new ArrayList<>();

    /**
     * Initializes the descriptive node branch for the Android execution suite
     * inside the report dashboard.
     */
    @BeforeClass
    public void setUp() {
        extentTest = extent.createTest("Android Mobile Automation Suite");
    }

    /**
     * Executes the series of sequential arithmetic calculations, asserts outputs,
     * and clears app memory state cache.
     */
    @Test
    public void executeMobileCalculationSuite() throws MalformedURLException {
        System.out.println("[INFO] Launching Android Mobile Automation Pipeline...");
        initializeAndroidDriver();
        calcPage = new MobileCalculatorPage(driver);

        // ===============================================
        // --- SCENARIO 1: (25 + 15) x 3 - 10 = 110 ---
        // ===============================================
        calcPage.pressDigit("2");
        calcPage.pressDigit("5");
        calcPage.pressOperation("add");
        calcPage.pressDigit("1");
        calcPage.pressDigit("5");
        calcPage.pressOperation("equals"); // Evaluates running subtotal expression logic to 40
        calcPage.pressOperation("mul");
        calcPage.pressDigit("3");
        calcPage.pressOperation("sub");
        calcPage.pressDigit("1");
        calcPage.pressDigit("0");
        calcPage.pressOperation("equals");

        String res1 = calcPage.getDisplayResult();
        Assert.assertEquals(res1, "110");
        logResult("(25 + 15) x 3 - 10", res1);
        calcPage.clearDisplay();

        // =======================================
        // --- SCENARIO 2: 125 ÷ 5 + 18 = 43 ---
        // =======================================
        calcPage.pressDigit("1");
        calcPage.pressDigit("2");
        calcPage.pressDigit("5");
        calcPage.pressOperation("div");
        calcPage.pressDigit("5");
        calcPage.pressOperation("add");
        calcPage.pressDigit("1");
        calcPage.pressDigit("8");
        calcPage.pressOperation("equals");

        String res2 = calcPage.getDisplayResult();
        Assert.assertEquals(res2, "43");
        logResult("125 ÷ 5 + 18", res2);
        calcPage.clearDisplay();

        // ======================================
        // --- SCENARIO 3: 99 x 2 - 45 = 153 ---
        // ======================================
        calcPage.pressDigit("9");
        calcPage.pressDigit("9");
        calcPage.pressOperation("mul");
        calcPage.pressDigit("2");
        calcPage.pressOperation("sub");
        calcPage.pressDigit("4");
        calcPage.pressDigit("5");
        calcPage.pressOperation("equals");

        String res3 = calcPage.getDisplayResult();
        Assert.assertEquals(res3, "153");
        logResult("99 x 2 - 45", res3);
        calcPage.clearDisplay();

        // Print final aggregate data blocks to console stream
        printExecutionSummaryReport();

        // Clean device application memory parameters to preserve clean state
        System.out.println("[INFO] Wiping emulator device calculator workspace history...");
        calcPage.clearFullHistory();
        extentTest.log(Status.INFO,
                "Cleared total verification cache history parameters from device memory successfully.");
    }

    /**
     * Formats individual task outputs and concurrently logs them to the console and
     * Extent Dashboard.
     * 
     * @param expression   The mathematical operation string sequence analyzed.
     * @param actualResult The actual computation text captured from the application
     *                     UI view layout.
     */
    public void logResult(String expression, String actualResult) {
        String logEntry = String.format("Expression: %-20s | Validated Result: %s", expression, actualResult);
        this.reportLogs.add(logEntry);
        System.out.println("[PASS] " + logEntry);
        extentTest.log(Status.PASS, "[Mobile] " + logEntry);
    }

    /**
     * Prints an organized execution data metrics summary table direct to the
     * standard console system out channel.
     */
    public void printExecutionSummaryReport() {
        System.out.println("\n=======================================================");
        System.out.println("         ANDROID AUTOMATION EXECUTION REPORT          ");
        System.out.println("=======================================================");
        for (String log : this.reportLogs) {
            System.out.println(log);
        }
        System.out.println("=======================================================");
    }
}