package com.automation.macDesktop;

import com.automation.base.BaseTest;
import com.automation.pages.MacCalculatorPage;
import com.automation.pages.MacTextEditPage;
import io.appium.java_client.mac.Mac2Driver;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Orchestrates the end-to-end desktop automation workflow on macOS.
 * Executes calculation sequences, exports results into an external text asset
 * via TextEdit,
 * and performs deep validation structural checks against the written file.
 */
public class MacDesktopTest extends BaseTest {
        private MacCalculatorPage calculatorPage;
        private MacTextEditPage textEditPage;

        /**
         * Instantiates the descriptive logging nodes inside the shared report
         * dashboard.
         */
        @BeforeClass
        public void setUp() {
                extentTest = extent.createTest("macOS Desktop Automation Suite",
                                "Validating macOS Calculator and TextEdit Pipeline Integration");
        }

        /**
         * Executes the localized multi-app data extraction, serialization, and
         * verification workflow.
         */
        @Test
        public void testCalculatorToTextEditPipeline() throws IOException, InterruptedException {

                // ==========================================
                // --- STEP 1: CALCULATOR AUTOMATION PHASE ---
                // ==========================================
                driver = initializeMacDriverForApp("com.apple.calculator");
                calculatorPage = new MacCalculatorPage((Mac2Driver) driver);

                String[] expressions = { "150 + 250 =", "500 * 5 =", "1000 / 4 =" };
                List<String> expectedRecords = new ArrayList<>();

                System.out.println("[INFO] Step 1: Running calculations in Calculator...");
                extentTest.log(Status.INFO, "Launched native macOS Calculator application workspace.");

                for (String expr : expressions) {
                        calculatorPage.clearCanvas();
                        calculatorPage.enterExpression(expr);

                        String result = calculatorPage.getDisplayResult();
                        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

                        String record = String.format("Calculation: %s | Result: %s | Timestamp: %s",
                                        expr.replace("=", "").trim(), result, timestamp);
                        expectedRecords.add(record);

                        extentTest.log(Status.PASS, "Processed Task -> " + record);
                }
                quitSession();
                extentTest.log(Status.INFO, "Completed calculation operations loop phase. Closed Calculator context.");

                // =======================================
                // --- STEP 2: REPORT GENERATION PHASE ---
                // =======================================
                String fileTimestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                String fileName = "Summary_Desktop_" + fileTimestamp + ".txt";

                String fullPathDestination = System.getProperty("user.dir") + File.separator + "test-reports"
                                + File.separator + fileName;

                System.out.println("[INFO] Step 2: Saving formatted summary report via TextEdit to: " + fileName);
                extentTest.log(Status.INFO, "Initializing TextEdit workspace to write execution manifest file.");

                driver = initializeMacDriverForApp("com.apple.TextEdit");
                textEditPage = new MacTextEditPage((Mac2Driver) driver);

                textEditPage.writeSummaryReport(expectedRecords);
                textEditPage.saveAndCloseDocument(fullPathDestination);
                quitSession();
                extentTest.log(Status.PASS,
                                "Successfully flushed dataset logs out to file path destination: " + fileName);

                // ========================================================
                // --- STEP 3: NATIVE REOPEN AND VISUAL VALIDATION PHASE ---
                // ========================================================
                System.out.println("\n[INFO] Step 3: Physically reopening the saved txt file via TextEdit...");
                extentTest.log(Status.INFO,
                                "Triggering hard disk file reload validation phase via native OS process execution tool layer.");

                File generatedFile = new File(fullPathDestination);
                Assert.assertTrue(generatedFile.exists(), "CRITICAL FAILURE: The report file was not written to disk!");

                // Use the native system engine to launch TextEdit against the targeted path
                // location
                Runtime.getRuntime().exec(new String[] { "open", "-a", "TextEdit", fullPathDestination });
                Thread.sleep(2000);

                // Rebind driver context to the newly instantiated document process window
                driver = initializeMacDriverForApp("com.apple.TextEdit");
                textEditPage = new MacTextEditPage((Mac2Driver) driver);

                // Stream lines back from file system memory block for structural validation
                List<String> actualFileLines = Files.readAllLines(Paths.get(fullPathDestination));

                System.out.println("\n================ REOPENED FILE CONTENTS ================");
                for (String line : actualFileLines) {
                        System.out.println(line);
                }
                System.out.println("========================================================");

                // Run validation assertions against core baseline file patterns
                Assert.assertFalse(actualFileLines.isEmpty(), "Validation Error: The reopened report file is empty!");
                Assert.assertEquals(actualFileLines.get(0), "=== SYSTEM POM EXECUTION REPORT ===",
                                "Validation Error: Report header line is missing or corrupted!");

                int expectedLineCount = 1 + expectedRecords.size();
                Assert.assertEquals(actualFileLines.size(), expectedLineCount,
                                "Validation Error: Report structural line count does not match the expected format.");

                for (int i = 0; i < expectedRecords.size(); i++) {
                        String expectedData = expectedRecords.get(i);
                        String actualDataInFile = actualFileLines.get(i + 1);

                        Assert.assertEquals(actualDataInFile, expectedData,
                                        "Validation Error: Content mismatch detected for record index: " + i);
                }

                extentTest.log(Status.PASS,
                                "Reopened record structure matches output configuration bounds perfectly. Verification Complete!");
        }
}