# 🧪 Phoenix Framework - Testing Guide

## Table of Contents
1. [Test Structure](#test-structure)
2. [Writing Test Cases](#writing-test-cases)
3. [CucumberBDD Tests](#cucumber-bdd-tests)
4. [Running Tests](#running-tests)
5. [Test Reports](#test-reports)
6. [Debugging Tests](#debugging-tests)
7. [Test Maintenance](#test-maintenance)
8. [Performance Testing](#performance-testing)
9. [Troubleshooting](#troubleshooting)

---

## Test Structure

### Directory Structure for Tests

```
Phoenix/src/test/
├── java/
│   ├── core/                          # Core framework
│   │   ├── BaseTest.java
│   │   ├── ConfigReader.java
│   │   ├── DriverManager.java
│   │   ├── Listeners.java
│   │   ├── DataManager.java
│   │   └── retry/
│   │
│   ├── pages/                         # Page Objects
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   └── DashboardPage.java
│   │
│   ├── models/                        # Data Models
│   │   └── LoginData.java
│   │
│   ├── testNGScripts/                # TestNG Tests
│   │   ├── LoginApplicationTest.java
│   │   └── DashboardTest.java
│   │
│   ├── tests/
│   │   └── stepDefinitions/          # Cucumber Steps
│   │       └── LoginSteps.java
│   │
│   ├── test/
│   │   └── hooks/                    # Cucumber Hooks
│   │       └── Hooks.java
│   │
│   ├── features/                     # Feature Files
│   │   ├── login.feature
│   │   └── dashboard.feature
│   │
│   ├── utils/                        # Utilities
│   │   ├── ElementActions.java
│   │   ├── WaitsUtil.java
│   │   └── ...
│   │
│   └── core/
│       └── context/                  # Test Context
│
└── resources/
    ├── config/
    │   ├── config-qa.properties
    │   ├── config-staging.properties
    │   └── config-prod.properties
    ├── testdata/
    │   ├── login.json
    │   └── user.json
    └── logback.xml
```

### Test Naming Convention

```
Class Naming:    [FunctionName]Test.java
                 LoginApplicationTest.java
                 DashboardTest.java

Method Naming:   test[ActionExpected]()
                 testUserCanLoginWithValidCredentials()
                 testErrorMessageOnInvalidLogin()

Feature Files:   [Feature].feature
                 login.feature
                 dashboard.feature
```

---

## Writing Test Cases

### Basic TestNG Test Template

```java
package testNGScripts;

import core.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;

/**
 * LoginApplicationTest
 * Tests related to user login functionality
 */
public class LoginApplicationTest extends BaseTest {
    
    /**
     * Test: User can login with valid credentials
     * Precondition: User is on login page
     * Steps:
     *   1. Enter username
     *   2. Enter password
     *   3. Click login button
     * Expected: User is redirected to dashboard
     */
    @Test(description = "User can login with valid credentials")
    public void testValidLogin() {
        // Arrange
        String username = "admin";
        String password = "password123";
        
        // Act
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin(username, password);
        
        // Assert
        DashboardPage dashboard = new DashboardPage();
        assert dashboard.isUserNameDisplayed() : "User name not displayed";
        assert dashboard.getUserName().equals("Admin") : "Wrong username displayed";
    }
    
    /**
     * Test: Error message on invalid credentials
     */
    @Test(description = "Error message displays for invalid credentials")
    public void testInvalidLogin() {
        // Arrange
        String username = "invalid";
        String password = "wrong";
        
        // Act
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin(username, password);
        
        // Assert
        assert loginPage.isErrorMessageDisplayed() : "Error message not shown";
        assert loginPage.getErrorMessage().contains("Invalid credentials");
    }
}
```

### Test Organization: AAA Pattern

```java
@Test
public void testExample() {
    // ARRANGE - Setup test data
    String username = "testuser";
    String password = "password";
    
    // ACT - Perform the action
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin(username, password);
    
    // ASSERT - Verify the result
    DashboardPage dashboard = new DashboardPage();
    assert dashboard.isUserLoggedIn();
}
```

### Data-Driven Testing

```java
@DataProvider(name = "loginCredentials")
public Object[][] getLoginData() {
    return new Object[][] {
        {"admin", "password123", true},
        {"user", "userpass", true},
        {"invalid", "wrong", false},
        {"", "password", false},
        {"admin", "", false}
    };
}

@Test(dataProvider = "loginCredentials")
public void testLoginWithMultipleCredentials(String username, String password, boolean shouldSucceed) {
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin(username, password);
    
    if (shouldSucceed) {
        DashboardPage dashboard = new DashboardPage();
        assert dashboard.isUserLoggedIn() : "Login should succeed";
    } else {
        assert loginPage.isErrorMessageDisplayed() : "Error should display";
    }
}
```

### Grouped Testing

```java
@Test(groups = "smoke")
public void testCriticalFeature() {
    // Critical path test
}

@Test(groups = "regression")
public void testGeneralFeature() {
    // Normal functional test
}

@Test(groups = "optional")
public void testFutureFeature() {
    // Nice-to-have test
}

@Test(groups = {"smoke", "critical"})
public void testVeryImportant() {
    // Very important test
}
```

---

## Cucumber BDD Tests

### Feature File Example

```gherkin
# src/test/java/features/login.feature

Feature: User Login Functionality
  As a user
  I want to login to the application
  So that I can access my account

  Background:
    Given user navigates to login page

  Scenario: Successful login with valid credentials
    When user enters username "admin"
    And user enters password "password123"
    And user clicks login button
    Then user should see dashboard
    And user messages should display "Welcome Admin"

  Scenario: Login fails with invalid credentials
    When user enters username "invalid"
    And user enters password "wrong"
    And user clicks login button
    Then error message should display
    And error message should be "Invalid credentials"

  Scenario Outline: Multiple login attempts
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks login button
    Then login result should be "<result>"

    Examples:
      | username | password    | result  |
      | admin    | password123 | success |
      | user1    | user1pass   | success |
      | invalid  | wrong       | failure |
```

### Step Definition Implementation

```java
package tests.stepDefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.DashboardPage;
import static utils.ReportManager.*;

public class LoginSteps {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private String lastErrorMessage;
    
    @Given("user navigates to login page")
    public void userNavigatesToLoginPage() {
        loginPage = new LoginPage();
        getTest().info("User navigated to login page");
    }
    
    @When("user enters username {string}")
    public void userEntersUsername(String username) {
        loginPage.enterUsername(username);
        getTest().info("Entered username: " + username);
    }
    
    @When("user enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.enterPassword(password);
        getTest().info("Entered password");
    }
    
    @When("user clicks login button")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
        getTest().info("Clicked login button");
    }
    
    @Then("user should see dashboard")
    public void userShouldSeeDashboard() {
        dashboardPage = new DashboardPage();
        assert dashboardPage.isDashboardDisplayed() : "Dashboard not displayed";
        getTest().pass("Dashboard is displayed");
    }
    
    @Then("error message should display")
    public void errorMessageShouldDisplay() {
        assert loginPage.isErrorMessageDisplayed() : "Error message not displayed";
        getTest().pass("Error message is displayed");
    }
    
    @Then("error message should be {string}")
    public void errorMessageShouldBe(String expectedMessage) {
        lastErrorMessage = loginPage.getErrorMessage();
        assert lastErrorMessage.equals(expectedMessage) : 
            "Expected: " + expectedMessage + ", Got: " + lastErrorMessage;
        getTest().pass("Error message verified: " + expectedMessage);
    }
}
```

### Cucumber Hooks

```java
package test.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Status;
import core.DriverManager;
import core.ConfigReader;
import utils.ReportManager;
import utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private WebDriver driver;
    
    @Before
    public void setUp(Scenario scenario) {
        System.out.println("\n=== Starting Scenario: " + scenario.getName() + " ===");
        
        // Initialize WebDriver
        String browser = ConfigReader.getProperty("browser");
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        
        // Setup reporting
        ReportManager.createTest(scenario.getName());
        ReportManager.getTest().info("Scenario started");
    }
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("Scenario FAILED: " + scenario.getName());
            
            // Take screenshot on failure
            String screenshotPath = ScreenshotUtil.capture(scenario.getName());
            ReportManager.getTest()
                .fail("Scenario failed")
                .addScreenCaptureFromPath(screenshotPath);
        } else {
            System.out.println("Scenario PASSED: " + scenario.getName());
            ReportManager.getTest().pass("Scenario completed successfully");
        }
        
        // Cleanup
        DriverManager.quitDriver();
        ReportManager.unload();
    }
}
```

---

## Running Tests

### Command Line Execution

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginApplicationTest

# Run specific test method
mvn test -Dtest=LoginApplicationTest#testValidLogin

# Run with specific browser
mvn test -Dbrowser=firefox

# Run with specific environment
mvn test -Denv=staging

# Run specific groups
mvn test -Dgroups=smoke

# Run with multiple parameters
mvn test -Denv=qa -Dbrowser=chrome -Dgroups=smoke
```

### IDE Execution

**IntelliJ IDEA:**
```
1. Right-click test class/method
2. Select "Run [TestName]"
3. Or: Ctrl+Shift+F10 (Win/Linux), Cmd+Shift+R (Mac)
```

**Eclipse:**
```
1. Right-click test class
2. Run As → TestNG Test
3. Or: Alt+Shift+X → T
```

**VS Code:**
```
1. Install "Test Explorer UI" extension
2. Click on test name
3. Click "Run" button
```

---

## Test Reports

### Extent Report Location

```
target/report.html
```

### Accessing Reports

**Local Access:**
```
File → Open File → C:\Users\...\Phoenix\target\report.html
```

**Browser Access:**
```bash
# Navigate to report after test execution
open target/report.html  # Mac
start target/report.html # Windows
xdg-open target/report.html # Linux
```

### Report Contents

1. **Dashboard**
   - Total tests run
   - Pass count
   - Fail count
   - Skip count
   - Pass percentage

2. **Test Details**
   - Test name
   - Status (Pass/Fail/Skip)
   - Duration
   - Steps executed
   - Screenshots

3. **Logs**
   - Info logs
   - Pass/Fail messages
   - Error details
   - Stack traces

4. **System Info**
   - OS
   - Java version
   - Browser
   - Execution date/time

---

## Debugging Tests

### Enable Debug Mode

```bash
# Run with debug logging
mvn test -X

# Verbose output
mvn test -e
```

### Debug in IDE

**IntelliJ IDEA:**
```
1. Set breakpoint (click line number)
2. Right-click test
3. Select "Debug [TestName]"
4. Use Debug toolbar:
   - Step Over: F8
   - Step Into: F7
   - Resume: F9
   - Evaluate: Alt+F9
```

### Add Logging

```java
import static utils.LoggerUtil.getLogger;
import org.slf4j.Logger;

public class MyTest extends BaseTest {
    private static final Logger log = getLogger(MyTest.class);
    
    @Test
    public void testExample() {
        log.debug("Test started");
        log.info("Current URL: " + driver.getCurrentUrl());
        
        try {
            // Test code
            log.info("Action executed");
        } catch (Exception e) {
            log.error("Error occurred", e);
        }
    }
}
```

### Check Logs

```bash
# View test logs
tail -f logs/test.log

# View application logs
tail -f logs/application.log
```

### Add Screenshots for Debugging

```java
@Test
public void testWithDebugScreenshots() {
    LoginPage loginPage = new LoginPage();
    
    // Screenshot before login
    String path1 = ScreenshotUtil.capture("before_login");
    log.info("Screenshot 1: " + path1);
    
    loginPage.userLogin("admin", "password");
    
    // Screenshot after login
    String path2 = ScreenshotUtil.capture("after_login");
    log.info("Screenshot 2: " + path2);
}
```

---

## Test Maintenance

### Regular Maintenance Tasks

1. **Update Locators**
   ```
   When UI changes, update page object locators
   ```

2. **Review Waits**
   ```
   Adjust timeouts based on performance
   ```

3. **Clean Test Data**
   ```
   Remove outdated test data
   Clear test results
   ```

4. **Update Dependencies**
   ```
   Review new versions
   Update pom.xml
   ```

### Handling Flaky Tests

**Identify:**
```
Tests that pass sometimes, fail other times
```

**Common Causes:**
- Timing issues
- Stale elements
- Network delays
- Synchronization problems

**Solutions:**
```java
// Increase wait time
Duration longerTimeout = Duration.ofSeconds(20);
element = waitsUtil.waitForClickability(locator, longerTimeout);

// Add retry logic
@Test(retryAnalyzer = RetryAnalyzer.class)
public void flakyTest() {
    // Test that will retry on failure
}

// Add explicit waits
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.elementToBeClickable(element));
```

### Test Reviews

```
Monthly:
- Review test execution trends
- Identify slow tests
- Fix failing tests
- Update documentation

Quarterly:
- Refactor code
- Remove redundant tests
- Add new test coverage
- Performance analysis
```

---

## Performance Testing

### Measure Test Execution Time

```java
@Test
public void testExecutionSpeed() {
    long startTime = System.currentTimeMillis();
    
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin("admin", "password");
    
    long endTime = System.currentTimeMillis();
    long duration = endTime - startTime;
    
    System.out.println("Test execution time: " + duration + "ms");
    assert duration < 5000 : "Test took too long";
}
```

### Parallel Execution Performance

```bash
# Sequential execution (baseline)
mvn test                           # 4 tests × 10s each = 40s

# Parallel execution (2 threads)
mvn test -DthreadCount=2           # 40s ÷ 2 = 20s expected

# Parallel execution (4 threads)
mvn test -DthreadCount=4           # 40s ÷ 4 = 10s expected
```

### Performance Tuning

1. **Optimize Waits**
   ```
   Use appropriate timeout values
   Poll less frequently if needed
   ```

2. **Parallel Execution**
   ```
   Increase thread count
   Run independent tests together
   ```

3. **Caching**
   ```
   Cache test data
   Reuse page objects
   ```

4. **Browser Optimization**
   ```
   Use headless mode
   Minimize network requests
   ```

---

## Troubleshooting

### Common Issues

**Issue: NoSuchElementException**
```
Cause: Element not found
Solution: 
  1. Check locator is correct
  2. Increase wait timeout
  3. Wait for element visibility
  4. Check for iframe/shadow DOM
```

**Issue: StaleElementReferenceException**
```
Cause: DOM has changed
Solution:
  1. Re-fetch element
  2. Increase wait polling
  3. Add retry logic
```

**Issue: TimeoutException**
```
Cause: Element didn't appear in time
Solution:
  1. Increase timeout
  2. Check app is responding
  3. Add wait for parent element first
  4. Check network connectivity
```

**Issue: Tests fail intermittently**
```
Cause: Race condition or timing
Solution:
  1. Add explicit waits
  2. Retry failed tests
  3. Check for dynamic content
```

### Validation Questions

```
Before reporting test issue:
□ Does test pass locally?
□ Is environment accessible?
□ Are dependencies installed?
□ Is config file correct?
□ Are credentials valid?
□ Are browsers installed?
□ Check recent code changes?
□ Check system resources?
```

---

## Best Practices

1. **Write Clear Test Cases**
   - One assertion per test (or related assertions)
   - Use descriptive names
   - Add comments for complex logic

2. **Maintain Test Independence**
   - Tests should not depend on each other
   - Clean up after each test
   - Use unique test data

3. **Use Page Objects**
   - Encapsulate UI details
   - Make tests maintainable
   - Reuse common actions

4. **Proper Error Handling**
   - Log errors with context
   - Take screenshots on failure
   - Add meaningful assertions

5. **Regular Maintenance**
   - Review failing tests
   - Update locators as needed
   - Refactor duplicate code

---

**Last Updated:** June 5, 2026


