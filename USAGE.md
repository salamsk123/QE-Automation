# 📘 Phoenix Framework - Usage Guide

## Table of Contents
1. [Writing TestNG Tests](#writing-testng-tests)
2. [Writing Cucumber BDD Tests](#writing-cucumber-bdd-tests)
3. [Using Page Objects](#using-page-objects)
4. [Test Data Management](#test-data-management)
5. [Element Interactions](#element-interactions)
6. [Assertions and Verifications](#assertions-and-verifications)
7. [Logging and Reporting](#logging-and-reporting)
8. [Configuration and Properties](#configuration-and-properties)
9. [Advanced Features](#advanced-features)
10. [Best Practices](#best-practices)

---

## Writing TestNG Tests

### Basic TestNG Test

```java
package testNGScripts;

import core.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    
    /**
     * Test: User can login with valid credentials
     */
    @Test(description = "Login with valid credentials")
    public void testUserLogin() {
        // Arrange
        String username = "admin";
        String password = "password123";
        
        // Act
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin(username, password);
        
        // Assert
        // Add assertions here
    }
}
```

### TestNG with Groups

```java
@Test(groups = {"smoke", "critical"})
public void testCriticalFeature() {
    // Test implementation
}

@Test(groups = "regression")
public void testRegressionFeature() {
    // Test implementation
}

@Test(groups = "optional")
public void testOptionalFeature() {
    // Test implementation
}
```

### Parameterized TestNG Tests

```java
@DataProvider(name = "loginCredentials")
public Object[][] getLoginCredentials() {
    return new Object[][] {
        {"admin", "password123", true},
        {"user", "password456", true},
        {"invalid", "wrong", false}
    };
}

@Test(dataProvider = "loginCredentials")
public void testLoginWithMultipleCredentials(String username, String password, boolean shouldSucceed) {
    LoginPage loginPage = new LoginPage();
    try {
        loginPage.userLogin(username, password);
        // Verify success
    } catch (Exception e) {
        // Verify failure expected
    }
}
```

### TestNG with Dependencies

```java
@Test(description = "Login")
public void testLogin() {
    // Implementation
}

@Test(dependsOnMethods = "testLogin", description = "Access Dashboard after login")
public void testDashboardAccess() {
    // This test runs only if testLogin passed
}
```

### TestNG with Expected Exceptions

```java
@Test(expectedExceptions = NoSuchElementException.class)
public void testExceptionHandling() {
    // Code that should throw NoSuchElementException
}
```

---

## Writing Cucumber BDD Tests

### Feature File Format

```gherkin
# src/test/java/features/login.feature

Feature: User Login
  As a user
  I want to login to the application
  So that I can access my dashboard

  Background:
    Given user navigates to login page

  Scenario: Successful login with valid credentials
    Given user is on login page
    When user enters username "admin"
    And user enters password "password123"
    And user clicks login button
    Then user should see dashboard
    And user name should be displayed as "Admin User"

  Scenario Outline: Login with multiple credentials
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks login button
    Then login status should be "<status>"

    Examples:
      | username | password    | status      |
      | admin    | password123 | success     |
      | user     | password456 | success     |
      | invalid  | wrong       | failed      |
```

### Step Definitions

```java
package tests.stepDefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginSteps {
    
    private LoginPage loginPage;
    
    @Given("user is on login page")
    public void userIsOnLoginPage() {
        loginPage = new LoginPage();
        // Verify user is on login page
    }
    
    @When("user enters username {string}")
    public void userEntersUsername(String username) {
        loginPage.enterUsername(username);
    }
    
    @When("user enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.enterPassword(password);
    }
    
    @When("user clicks login button")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
    }
    
    @Then("user should see dashboard")
    public void userShouldSeeDashboard() {
        // Verify dashboard is visible
    }
    
    @Then("user name should be displayed as {string}")
    public void userNameShouldBeDisplayed(String expectedName) {
        String actualName = loginPage.getUserName();
        // Assert
    }
}
```

### Cucumber Hooks

```java
package test.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import core.DriverManager;
import utils.ReportManager;

public class Hooks {
    
    @Before
    public void setUp(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());
        DriverManager.initDriver("chrome");
        ReportManager.createTest(scenario.getName());
    }
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("Scenario failed: " + scenario.getName());
            // Take screenshot on failure
        }
        DriverManager.quitDriver();
        ReportManager.unload();
    }
}
```

---

## Using Page Objects

### Creating a Page Object

```java
package pages;

import org.openqa.selenium.By;
import utils.ElementActions;

public class DashboardPage extends BasePage {
    
    // Locators
    private By userNameDisplay = By.xpath("//span[@class='user-name']");
    private By logoutButton = By.id("logout-btn");
    private By profileMenu = By.css(".profile-menu");
    private By settingsOption = By.linkText("Settings");
    
    // Constructor
    public DashboardPage() {
        super();
    }
    
    // Page Actions
    public String getUserName() {
        return elementActions.getElementText(userNameDisplay);
    }
    
    public void logout() {
        elementActions.clickElement(logoutButton);
    }
    
    public void navigateToSettings() {
        elementActions.clickElement(profileMenu);
        elementActions.clickElement(settingsOption);
    }
    
    public boolean isUserNameDisplayed() {
        return elementActions.isElementDisplayed(userNameDisplay);
    }
    
    public boolean isLogoutButtonEnabled() {
        return elementActions.isElementEnabled(logoutButton);
    }
}
```

### Using Page Objects in Tests

```java
@Test
public void testUserDashboard() {
    DashboardPage dashboard = new DashboardPage();
    
    String userName = dashboard.getUserName();
    System.out.println("Logged in user: " + userName);
    
    dashboard.navigateToSettings();
    // Verify settings page
    
    dashboard.logout();
    // Verify logged out
}
```

### BasePage Pattern

```java
package pages;

import utils.ElementActions;

public class BasePage {
    protected ElementActions elementActions;
    
    public BasePage() {
        this.elementActions = new ElementActions();
    }
}
```

---

## Test Data Management

### JSON Test Data Files

**File: src/test/resources/testdata/login.json**
```json
{
  "validUser": {
    "username": "admin",
    "password": "password123"
  },
  "invalidUser": {
    "username": "invalid",
    "password": "wrong"
  },
  "testUser": {
    "username": "testuser",
    "password": "testpass"
  }
}
```

### Using JSON Data in Tests

```java
@Test
public void testWithJsonData() {
    // Get data as JsonNode
    JsonNode data = DataManager.getTestData("login.json", "validUser");
    String username = data.get("username").asString();
    String password = data.get("password").asString();
    
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin(username, password);
}
```

### Using POJO Models

**Model Class:**
```java
package models;

public class LoginData {
    private String username;
    private String password;
    
    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
```

**Using POJO:**
```java
@Test
public void testWithPojoData() {
    LoginData data = DataManager.getPojoData("login.json", "validUser", LoginData.class);
    
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin(data.getUsername(), data.getPassword());
}
```

---

## Element Interactions

### Click Element

```java
// Click with default timeout
elementActions.clickElement(loginButton);

// Click with custom timeout
Duration timeout = Duration.ofSeconds(15);
elementActions.clickElement(loginButton, timeout);

// JavaScript click (for hidden elements)
elementActions.jsClick(loginButton);

// Action click (hover and click)
elementActions.actionClick(loginButton);
```

### Enter Text

```java
// Enter text with default timeout
elementActions.enterText(usernameField, "admin");

// Enter text with custom timeout
Duration timeout = Duration.ofSeconds(15);
elementActions.enterText(usernameField, "admin", timeout);
```

### Get Element Information

```java
// Get text
String buttonText = elementActions.getElementText(submitButton);

// Check if displayed
boolean isDisplayed = elementActions.isElementDisplayed(usernameField);

// Check if enabled
boolean isEnabled = elementActions.isElementEnabled(submitButton);
```

### Select Dropdown

```java
List<String> values = Arrays.asList("Option1", "Option2");
elementActions.selectDropdownValue(dropdownLocator, values);
```

### Wait for Elements

```java
// Wait for element to be clickable
WebElement element = waitsUtil.waitForClickability(locator);

// Wait for element to be visible
WebElement element = waitsUtil.waitForVisibility(locator);

// With custom timeout
Duration timeout = Duration.ofSeconds(20);
WebElement element = waitsUtil.waitForClickability(locator, timeout);
```

---

## Assertions and Verifications

### Using Assertions

```java
// Basic assertions
String actualText = elementActions.getElementText(heading);
assert actualText.equals("Expected Text");

// Multiple assertions
boolean isDisplayed = elementActions.isElementDisplayed(dashboard);
boolean isEnabled = elementActions.isElementEnabled(button);
assert isDisplayed && isEnabled;
```

### Verifying Page Elements

```java
@Test
public void testPageElements() {
    DashboardPage dashboard = new DashboardPage();
    
    // Verify user is logged in
    assert dashboard.isUserNameDisplayed();
    assert dashboard.getUserName().equals("Admin User");
    
    // Verify buttons are available
    assert dashboard.isLogoutButtonEnabled();
}
```

### Custom Verification Methods

```java
private void verifyLoginSuccess() {
    DashboardPage dashboard = new DashboardPage();
    assert dashboard.isUserNameDisplayed() : "User name not displayed";
    assert dashboard.isLogoutButtonEnabled() : "Logout button not enabled";
}

@Test
public void testLoginFlow() {
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin("admin", "password");
    
    verifyLoginSuccess();
}
```

---

## Logging and Reporting

### Logging in Tests

```java
import org.slf4j.Logger;
import utils.LoggerUtil;

public class MyTest extends BaseTest {
    private static final Logger log = LoggerUtil.getLogger(MyTest.class);
    
    @Test
    public void testWithLogging() {
        log.info("Test execution started");
        log.debug("Debug information");
        log.warn("Warning message");
        log.error("Error occurred", new Exception());
    }
}
```

### Using Extent Reports

```java
import static utils.ReportManager.*;

@Test
public void testWithReporting() {
    getTest().info("Starting login test");
    
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin("admin", "password");
    getTest().pass("Login successful");
    
    DashboardPage dashboard = new DashboardPage();
    getTest().info("Verifying dashboard elements");
    
    boolean isDisplayed = dashboard.isUserNameDisplayed();
    if (isDisplayed) {
        getTest().pass("User name is displayed");
    } else {
        getTest().fail("User name is not displayed");
    }
}
```

### Screenshot Management

```java
import utils.ScreenshotUtil;

@Test
public void testWithScreenshots() {
    LoginPage loginPage = new LoginPage();
    
    // Take screenshot
    String path = ScreenshotUtil.capture("after_login");
    System.out.println("Screenshot saved at: " + path);
    
    // Screenshot is automatically captured on failure
}
```

---

## Configuration and Properties

### Accessing Configuration

```java
import core.ConfigReader;

public class MyTest {
    @Test
    public void testWithConfig() {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        String browser = ConfigReader.getProperty("browser");
        String timeout = ConfigReader.getProperty("timeout");
        
        System.out.println("Base URL: " + baseUrl);
        System.out.println("Browser: " + browser);
        System.out.println("Timeout: " + timeout);
    }
}
```

### Creating Multi-Environment Properties

**config-qa.properties:**
```properties
browser=chrome
baseUrl=https://qa.yourapp.com
timeout=10
env=qa
retryCount=1
```

**config-staging.properties:**
```properties
browser=firefox
baseUrl=https://staging.yourapp.com
timeout=15
env=staging
retryCount=2
```

### Using Environment-Specific Config

```bash
# Run in QA
mvn test -Denv=qa

# Run in Staging
mvn test -Denv=staging
```

---

## Advanced Features

### Test Retry Mechanism

```java
// Automatic retry is configured in testng.xml
// Tests marked with @Test annotation will retry on failure
// Retry count is configurable in config-qa.properties

@Test
public void testFlakeyFeature() {
    // This test will retry if it fails
    // Retry count: from config file
}
```

### Parallel Execution

```bash
# Enable parallel execution via TestNG
# Configured in testng-*.xml

# Run specific suite with parallel execution
mvn test -Dtest=CucumberRunner
```

### Data-Driven Testing

```java
@DataProvider
public Object[][] getUserData() {
    return new Object[][] {
        {"admin", "password123", "Admin User"},
        {"user1", "password456", "User One"},
        {"user2", "password789", "User Two"}
    };
}

@Test(dataProvider = "getUserData")
public void testLoginWithMultipleUsers(String username, String password, String fullName) {
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin(username, password);
    
    DashboardPage dashboard = new DashboardPage();
    assert dashboard.getUserName().contains(fullName);
}
```

### Test Context Storage

```java
import core.context.TestContext;
import core.context.ContextKey;

public class MySteps {
    private TestContext testContext;
    
    @Before
    public void setUp() {
        testContext = new TestContext();
    }
    
    @Given("user stores login credentials")
    public void storeCredentials() {
        testContext.storeData(ContextKey.USERNAME, "admin");
        testContext.storeData(ContextKey.PASSWORD, "password123");
    }
    
    @When("user login with stored credentials")
    public void loginWithStoredCredentials() {
        String username = testContext.getStoredData(ContextKey.USERNAME);
        String password = testContext.getStoredData(ContextKey.PASSWORD);
        
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin(username, password);
    }
}
```

### Custom Waits

```java
import java.time.Duration;

@Test
public void testWithCustomWait() {
    // Wait for 20 seconds instead of default 10
    Duration customTimeout = Duration.ofSeconds(20);
    
    WebElement element = waitsUtil.waitForVisibility(locator, customTimeout);
    element.sendKeys("text");
}
```

---

## Best Practices

### 1. Use Page Objects
```java
// ✅ DO - Use Page Objects
LoginPage loginPage = new LoginPage();
loginPage.userLogin("admin", "password");

// ❌ DON'T - Use locators directly
webDriver.findElement(By.id("username")).sendKeys("admin");
```

### 2. Meaningful Test Names
```java
// ✅ DO - Descriptive names
@Test(description = "User can login with valid email and password")
public void testValidLoginCredentials() {}

// ❌ DON'T - Generic names
@Test
public void test1() {}
```

### 3. Test One Thing
```java
// ✅ DO - Single responsibility
@Test
public void testLoginSuccess() {
    // Test login only
}

// ❌ DON'T - Multiple things
@Test
public void testLoginAndDashboard() {
    // Test login and dashboard access
}
```

### 4. Use Proper Waits
```java
// ✅ DO - Use waits
WebElement element = waitsUtil.waitForClickability(locator);
element.click();

// ❌ DON'T - Use hardcoded sleeps
Thread.sleep(5000);
```

### 5. Clean Assertions
```java
// ✅ DO - Clear assertions
boolean isDisplayed = elementActions.isElementDisplayed(userNameField);
assert isDisplayed : "User name field not displayed";

// ❌ DON'T - Silent failures
assert elementActions.isElementDisplayed(userNameField);
```

### 6. Proper Resource Cleanup
```java
// ✅ DO - Cleanup in @AfterMethod
@AfterMethod
public void tearDown() {
    DriverManager.quitDriver();
    ReportManager.flush();
}

// ❌ DON'T - Forget cleanup
```

### 7. Use Configuration
```java
// ✅ DO - Use config
String baseUrl = ConfigReader.getProperty("baseUrl");
driver.get(baseUrl);

// ❌ DON'T - Hardcode URLs
driver.get("https://qa.yourapp.com");
```

### 8. Descriptive Logging
```java
// ✅ DO - Log important steps
log.info("Logging in with username: {}", username);
getTest().info("Clicked login button");

// ❌ DON'T - Noisy logging
log.debug("Step executed");
```

### 9. Handle Exceptions Properly
```java
// ✅ DO - Handle with context
try {
    loginPage.userLogin(username, password);
    getTest().pass("Login successful");
} catch (TimeoutException e) {
    getTest().fail("Login timeout");
    throw e;
}

// ❌ DON'T - Silent failures
try {
    loginPage.userLogin(username, password);
} catch (Exception e) {}
```

### 10. DRY Principle
```java
// ✅ DO - Reusable methods
private void performLogin(String username, String password) {
    LoginPage loginPage = new LoginPage();
    loginPage.userLogin(username, password);
}

@Test
public void testLogin() {
    performLogin("admin", "password");
}

// ❌ DON'T - Repeat code
```

---

## Running Tests

### Via Command Line

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginApplicationTest

# Run specific test method
mvn test -Dtest=LoginApplicationTest#loginTest

# Run with specific browser
mvn test -Dbrowser=firefox

# Run with specific environment
mvn test -Denv=staging
```

### Via IDE

**IntelliJ:**
- Right-click test class → Run
- Right-click feature file → Run

**Eclipse:**
- Right-click test → Run As → TestNG Test

---

## Viewing Reports

### Extent Report
- **Location:** `target/report.html`
- Open in browser to view detailed report

### Cucumber Report
- **Location:** `target/cucumber-report.html`

### TestNG Report
- **Location:** `target/surefire-reports/`

---

**Last Updated:** June 5, 2026


