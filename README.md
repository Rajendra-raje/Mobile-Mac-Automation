# Cross-Platform Automation Testing Framework

A comprehensive, enterprise-grade automation testing framework for cross-platform testing across **macOS Desktop** and **Android Mobile** applications. Built with Java, Maven, Appium, and TestNG, providing robust test execution, detailed reporting, and maintainable test architecture using the Page Object Model (POM) design pattern.

---

## Table of Contents

1. [Overview](#overview)
2. [Features](#features)
3. [Technology Stack](#technology-stack)
4. [Prerequisites](#prerequisites)
5. [Project Structure](#project-structure)
6. [Installation & Setup](#installation--setup)
7. [Configuration](#configuration)
8. [Running Tests](#running-tests)
9. [Test Scenarios](#test-scenarios)
10. [Reports & Artifacts](#reports--artifacts)
11. [Troubleshooting](#troubleshooting)
12. [Best Practices](#best-practices)
13. [Contributing](#contributing)
14. [License](#license)
15. [Contact & Support](#contact--support)

---

## Overview

This automation framework enables seamless testing of applications across multiple platforms:

- **macOS Desktop Applications** – Native app automation via Appium Mac2Driver with system-level keyboard event simulation
- **Android Mobile Applications** – Mobile app testing on emulators via Appium UiAutomator2Driver

The framework consolidates test results from both platforms into a unified, interactive HTML report using ExtentReports, providing comprehensive visibility into test execution metrics.

---

## Features

✅ **Dual-Platform Support**
- macOS desktop app automation (Calculator, TextEdit, and custom apps)
- Android mobile app testing on emulators and physical devices

✅ **Robust Architecture**
- Page Object Model (POM) for maintainable and scalable test code
- Clear separation of test logic from UI element interactions
- Reusable base classes for test lifecycle management

✅ **Advanced Reporting**
- Unified ExtentReports dashboard consolidating desktop and mobile test results
- Screenshot capture on test failures
- Detailed test execution logs and timestamps
- HTML report generation with detailed metrics

✅ **Automation Features**
- Dynamic element locator mapping
- Explicit and implicit wait handling
- Programmatic workspace cleanup and device management
- Cross-platform test execution via Maven lifecycle integration
- Parallel test execution capability

✅ **Developer-Friendly**
- Simple test execution commands via Maven
- Comprehensive setup documentation
- Modular codebase for easy extension
- Clear naming conventions and code organization

---

## Technology Stack

| Component | Version | Purpose |
|-----------|---------|---------|
| **Java** | 26 | Core programming language and runtime |
| **Maven** | 3.9+ | Build automation and dependency management |
| **Appium** | 2.0+ | Cross-platform mobile and desktop automation server |
| **Appium Java Client** | 9.2.0+ | Java bindings for Appium protocol |
| **Selenium WebDriver** | 4.22.0+ | Browser and element interaction APIs |
| **TestNG** | 7.10.0+ | Test framework and test runner |
| **ExtentReports** | 5.1.1+ | HTML test reporting engine |
| **SLF4J** | 2.0+ | Logging framework |
| **Android SDK** | 35.0+ | Android emulator and tools |

---

## Prerequisites

### System Requirements
- **macOS** 12.0 or higher (for Mac desktop testing)
- **Java Development Kit (JDK)** 21 or higher
- **Maven** 3.8.0 or higher
- **Appium Server** 2.0 or higher
- **Node.js** 14.0+ (required for Appium)
- **Android SDK** 33+ (for mobile testing)
- **Android Emulator** or physical device

### Before You Start
Ensure the following are installed and accessible from your PATH:
```bash
java -version          # Verify JDK installation
mvn -version           # Verify Maven installation
node -v                # Verify Node.js installation
appium --version       # Verify Appium installation
```

---

## Project Structure

```
mac_mobile/
├── pom.xml                               # Maven project configuration and dependencies
├── README.md                             # This file
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── automation/
│   │               └── pages/
│   │                   ├── MacCalculatorPage.java      # macOS Calculator Page Object
│   │                   ├── MacTextEditPage.java        # macOS TextEdit Page Object
│   │                   └── MobileCalculatorPage.java   # Android Calculator Page Object
│   └── test/
│       └── java/
│           └── com/
│               └── automation/
│                   ├── base/
│                   │   └── BaseTest.java              # Base test class with setup/teardown
│                   ├── macDesktop/
│                   │   └── MacDesktopTest.java        # macOS test cases
│                   └── mobile/
│                       └── MobileCalcTest.java        # Android mobile test cases
├── test-reports/                        # Custom test reports and artifacts
│   └── (generated reports stored here)
├── target/                              # Build output directory
│   ├── classes/                         # Compiled main classes
│   ├── test-classes/                    # Compiled test classes
│   ├── ExtentReport.html                # Test execution report
│   ├── Unified_Automation_Report.html   # Merged report from all test runs
│   ├── generated-sources/               # Generated Java sources
│   ├── generated-test-sources/          # Generated test sources
│   ├── maven-status/                    # Maven build status info
│   └── surefire-reports/                # TestNG and Surefire test reports
├── Summary_*.txt                        # Test execution summary reports
└── .gitignore                           # Git ignore patterns
```

### Directory Details

| Directory | Description |
|-----------|-------------|
| `src/main/java` | Page Object classes and utility methods for UI interaction |
| `src/test/java` | Test class definitions and test scenarios |
| `test-reports/` | Custom test reports and archived test artifacts |
| `target/` | Build artifacts, compiled classes, and generated reports |
| `target/classes/` | Compiled main source code |
| `target/test-classes/` | Compiled test code |
| `target/surefire-reports/` | TestNG XML reports and HTML test output |
| `target/generated-sources/` | Auto-generated source files by Maven plugins |
| `target/generated-test-sources/` | Auto-generated test source files |

---

## Installation & Setup

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd mac_mobile
```

### Step 2: Install Dependencies

```bash
# Download and install all Maven dependencies
mvn clean install
```

This command will:
- Clean any previous build artifacts
- Download project dependencies from Maven Central Repository
- Compile source code
- Execute unit tests (if any)
- Package the project

### Step 3: Install Appium

```bash
# Install Appium globally via npm
npm install -g appium

# Install required drivers
appium driver install xcuitest    # For macOS testing
appium driver install uiautomator2 # For Android testing
```

### Step 4: Configure Android SDK (Mobile Testing Only)

```bash
# Set ANDROID_HOME environment variable
export ANDROID_HOME=$HOME/Library/Android/sdk

# Start an Android emulator
emulator -avd <emulator_name> &

# Verify emulator connection
adb devices
```

### Step 5: Start Appium Server

```bash
# Start Appium server (runs on default port 4723)
appium

# Or in background
appium > appium.log 2>&1 &
```

---

## Configuration

### Maven Configuration (pom.xml)

The `pom.xml` file contains:
- Java compiler version (target: Java 21)
- Project dependencies (Appium, Selenium, TestNG, ExtentReports)
- Build plugins (Maven Compiler, Surefire)
- Test execution configuration

### Test Capabilities

Tests are configured with specific Appium capabilities in the `BaseTest` class:

**macOS Desktop (Mac2Driver):**
```properties
platformName=macOS
automationName=Mac2
bundleId=com.apple.calculator
```

**Android Mobile (UiAutomator2Driver):**
```properties
platformName=Android
automationName=UiAutomator2
appPackage=com.android.calculator2
appActivity=com.android.calculator2.Calculator
```

---

## Running Tests

### Run All Tests

```bash
# Execute all test suites
mvn clean test
```

### Run Specific Test Class

```bash
# Run only macOS Desktop tests
mvn test -Dtest=MacDesktopTest

# Run only Mobile Calculator tests
mvn test -Dtest=MobileCalcTest
```

### Run Specific Test Method

```bash
# Run a specific test method
mvn test -Dtest=MacDesktopTest#testCalculatorAddition
```

### Run with Custom Configuration

```bash
# Run tests with custom properties
mvn test -Dplatform=mobile -Ddevice=emulator

# Run tests with debug logging
mvn test -X  # Verbose output

# Skip tests
mvn clean install -DskipTests
```

### Parallel Test Execution

```bash
# Run tests in parallel (if configured in TestNG XML)
mvn test -DthreadCount=3
```

---

## Test Scenarios

### macOS Desktop Tests (`MacDesktopTest.java`)

1. **Calculator Operations**
   - Addition, subtraction, multiplication, division
   - Clear button functionality
   - Memory operations

2. **TextEdit Operations**
   - File creation and opening
   - Text input and editing
   - Save and close operations
   - Keyboard shortcuts (Cmd+C, Cmd+V, Cmd+S)

### Android Mobile Tests (`MobileCalcTest.java`)

1. **Mobile Calculator Tests**
   - Basic arithmetic operations
   - Decimal number handling
   - Clear and delete functionality
   - Memory functions
   - Landscape/portrait orientation handling

---

## Reports & Artifacts

### Test Report Locations

| Report | Path | Description |
|--------|------|-------------|
| **Unified Report** | `target/Unified_Automation_Report.html` | Consolidated report from all test runs |
| **ExtentReport** | `target/ExtentReport.html` | Latest test execution report with screenshots |
| **Surefire Report** | `target/surefire-reports/index.html` | TestNG HTML report |
| **Surefire XML** | `target/surefire-reports/testng-results.xml` | TestNG XML results |
| **Summary Reports** | `Summary_*.txt` | Test execution summary text files |
| **Custom Reports** | `test-reports/` | Directory for custom test reports and artifacts |

### Viewing Reports

```bash
# Open the latest ExtentReport
open target/ExtentReport.html

# Open Unified Automation Report
open target/Unified_Automation_Report.html

# Open Surefire HTML report
open target/surefire-reports/index.html

# View summary reports
cat Summary_*.txt
```

### Report Contents

- **Test Summary** – Pass/fail counts, duration, success rate
- **Test Details** – Individual test results with timestamps
- **Screenshots** – Captured on failures for debugging
- **Execution Logs** – Detailed logs for each test step
- **Error Details** – Stack traces and error messages

---

## Troubleshooting

### Common Issues & Solutions

#### 1. **"Appium server not running"**
```bash
# Verify Appium is running
curl http://localhost:4723/wd/hub/status

# Restart Appium with increased verbosity
appium --log-level debug
```

#### 2. **"Android emulator not found"**
```bash
# List available emulators
emulator -list-avds

# Start specific emulator
emulator -avd Pixel_4_API_35 &

# Verify connection
adb devices
```

#### 3. **"Cannot find device" (macOS)**
```bash
# Verify Appium drivers are installed
appium driver list

# Reinstall Mac2Driver
appium driver install xcuitest
```

#### 4. **"Tests compile but don't run"**
```bash
# Clear Maven cache and rebuild
mvn clean install -U

# Check TestNG configuration
cat testng.xml  # Verify test class names match
```

#### 5. **"Port 4723 already in use"**
```bash
# Kill existing Appium process
pkill -f appium

# Or use different port
appium --port 4724
```

#### 6. **"Build fails with dependency error"**
```bash
# Update Maven dependencies
mvn dependency:resolve

# Clear local repository and reinstall
rm -rf ~/.m2/repository
mvn clean install
```

### Debugging Tips

1. **Enable Verbose Logging:**
   ```bash
   mvn test -X
   ```

2. **Run Single Test with Logs:**
   ```bash
   mvn test -Dtest=MacDesktopTest#testSpecificTest -e
   ```

3. **Inspect Element Locators:**
   - Use Appium Inspector to identify element locators
   - Verify XPath/ID locators before committing

4. **Check Appium Server Logs:**
   ```bash
   # Monitor Appium logs in real-time
   tail -f appium.log
   ```

---

## Best Practices

### Code Organization

✅ **DO:**
- Keep Page Objects focused on a single screen/page
- Use meaningful method names that describe actions
- Extract reusable waits and helper methods
- Document complex locator strategies

❌ **DON'T:**
- Mix test logic with element interactions in test classes
- Use hardcoded wait times
- Create large Page Objects handling multiple screens
- Duplicate locator definitions

### Element Locators

✅ **Use in order of preference:**
1. Stable IDs or resource IDs
2. Accessibility IDs
3. CSS selectors (web apps)
4. XPath (as last resort)

### Test Independence

✅ Each test should:
- Be independent and run in any order
- Set up required preconditions
- Clean up after execution
- Not depend on other tests

---

## Contributing

### How to Contribute

1. **Create a Feature Branch**
   ```bash
   git checkout -b feature/add-new-test-scenario
   ```

2. **Make Changes**
   - Add new test scenarios in appropriate test class
   - Update Page Objects with new element locators/methods
   - Follow existing code style and naming conventions

3. **Test Your Changes**
   ```bash
   mvn clean test
   ```

4. **Commit with Clear Messages**
   ```bash
   git commit -m "Add new test scenario for calculator advanced operations"
   ```

5. **Push and Create Pull Request**
   ```bash
   git push origin feature/add-new-test-scenario
   ```

### Code Review Checklist

- [ ] Tests follow Page Object Model pattern
- [ ] All tests pass locally
- [ ] Code follows existing style conventions
- [ ] Locators are stable and reliable
- [ ] New test scenarios are independent
- [ ] Documentation is updated

---

## License

This project is licensed under the **MIT License** – see the LICENSE file for details.

---

## Contact & Support

### Project Maintainers

| Name | Email | Role |
|------|-------|------|
| Test Automation Team | automation@company.com | Development & Maintenance |

### Getting Help

- **Issues & Bugs:** Create an issue in the project repository
- **Questions:** Contact the test automation team
- **Documentation:** See this README and inline code comments

### Related Resources

- [Appium Documentation](https://appium.io/docs)
- [TestNG Documentation](https://testng.org/doc/)
- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [ExtentReports](https://www.extent.report/)
- [Android SDK Documentation](https://developer.android.com/)

---

## Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0.0 | 2026-06-21 | Initial framework setup with macOS and Android support |

---

**Last Updated:** June 21, 2026  
**Framework Version:** 1.0.0
