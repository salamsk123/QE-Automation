# 🏗️ Phoenix Framework - Architecture Guide

## Table of Contents
1. [Architecture Overview](#architecture-overview)
2. [Design Patterns](#design-patterns)
3. [Component Details](#component-details)
4. [Data Flow](#data-flow)
5. [Thread Management](#thread-management)
6. [Configuration Management](#configuration-management)
7. [Reporting Architecture](#reporting-architecture)
8. [Test Execution Flow](#test-execution-flow)
9. [Integration Points](#integration-points)
10. [Scalability Considerations](#scalability-considerations)

---

## Architecture Overview

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────┐
│              Test Execution Layer                       │
│  ┌─────────────────────────────────────────────────┐   │
│  │  TestNG Runner    │    Cucumber Runner          │   │
│  └─────────────────────────────────────────────────┘   │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│           Test Classes & Step Definitions              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ TestNG Test  │  │ StepDef      │  │ Feature File │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│           Page Object Models & Actions                 │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ BasePage     │  │ LoginPage    │  │ ElementAct.  │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│            Utilities & Services Layer                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ WaitsUtil    │  │ ConfigReader │  │ DataManager  │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ ReportMgr    │  │ LoggerUtil   │  │ Screenshot   │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│           Core Framework Components                     │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ DriverMgr    │  │ BaseTest     │  │ Listeners    │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
│  ┌──────────────┐  ┌──────────────┐                   │
│  │ WebDrFactory │  │ RetryAnalyzer│                   │
│  └──────────────┘  └──────────────┘                   │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│           Browser Drivers (Selenium 4)                  │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ ChromeDriver │  │ FirefoxDrv.  │  │ EdgeDriver   │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
└─────────────────────────────────────────────────────────┘
```

---

## Design Patterns

### 1. Singleton Pattern

Used in: **ConfigReader, ReportManager, DriverManager**

```java
// Singleton with static initialization
public class ConfigReader {
    private static Properties properties = new Properties();
    
    static {
        // Initialize once
        properties.load(new FileInputStream(path));
    }
    
    // Single access point
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
```

**Benefits:**
- Single instance across application
- Thread-safe access
- Guaranteed initialization

### 2. ThreadLocal Pattern

Used in: **DriverManager, ReportManager**

```java
public class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    
    public static void initDriver(String browser) {
        WebDriver driverInstance = WebDriverFactory.createDriver(browser);
        driver.set(driverInstance);  // Store per thread
    }
    
    public static WebDriver getDriver() {
        return driver.get();  // Retrieve thread-specific instance
    }
    
    public static void quitDriver() {
        WebDriver driverInstance = driver.get();
        if (driverInstance != null) {
            driverInstance.quit();
            driver.remove();  // Clean up
        }
    }
}
```

**Benefits:**
- Thread-safe driver management
- Parallel test execution support
- No driver interference between tests

### 3. Factory Pattern

Used in: **WebDriverFactory**

```java
public class WebDriverFactory {
    public static WebDriver createDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                return new ChromeDriver();
            case "firefox":
                return new FirefoxDriver();
            case "edge":
                return new EdgeDriver();
            default:
                throw new RuntimeException("Unsupported browser");
        }
    }
}
```

**Benefits:**
- Centralized driver creation
- Easy to add new browsers
- Consistent driver initialization

### 4. Page Object Model (POM)

Used in: **BasePage, LoginPage**

```java
public class LoginPage extends BasePage {
    // Encapsulate locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.id("loginButton");
    
    // Encapsulate actions
    public void userLogin(String username, String password) {
        elementActions.enterText(usernameField, username);
        elementActions.enterText(passwordField, password);
        elementActions.clickElement(loginButton);
    }
}
```

**Benefits:**
- Separates test logic from UI details
- Easy maintenance (change locator once)
- Reusable components

### 5. Template Method Pattern

Used in: **BaseTest**

```java
public class BaseTest {
    @BeforeMethod
    public void setUp(@Optional String browser, @Optional String baseUrl, Method method) {
        // Template: Always execute before each test
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        driver.get(baseUrl);
    }
    
    @AfterMethod
    public void tearDown(ITestResult result) {
        // Template: Always execute after each test
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.capture(result.getName());
        }
        DriverManager.quitDriver();
    }
}
```

**Benefits:**
- Consistent test setup/teardown
- Reduced code duplication
- Enforces framework rules

---

## Component Details

### 1. DriverManager

**Responsibility:** Manage WebDriver lifecycle

**Key Methods:**
```java
initDriver(String browser)      // Initialize driver
getDriver()                    // Get current thread's driver
quitDriver()                   // Clean up driver
```

**Threading:** ThreadLocal storage ensures thread safety

**Example Flow:**
```
Thread 1: initDriver("chrome") → driver.set(ChromeDriver)
Thread 2: initDriver("firefox") → driver.set(FirefoxDriver)

Thread 1: getDriver() → Returns ChromeDriver
Thread 2: getDriver() → Returns FirefoxDriver
```

### 2. ConfigReader

**Responsibility:** Centralized configuration management

**Key Methods:**
```java
getProperty(String key)        // Get config value
```

**Configuration Sources:**
1. System properties (highest priority)
2. config-{env}.properties (medium priority)
3. Default values (lowest priority)

**Example:**
```bash
java -Denv=staging -Dbrowser=firefox mvn test

# ConfigReader will:
# 1. Load config-staging.properties
# 2. Override with -Dbrowser=firefox
```

### 3. ElementActions

**Responsibility:** Common element interactions

**Methods:**
```java
clickElement(By locator)                    // Click with wait
enterText(By locator, String text)          // Type in field
getElementText(By locator)                  // Get text
isElementDisplayed(By locator)              // Visibility check
selectDropdownValue(By locator, List list)  // Dropdown selection
```

**Internal Flow:**
```
clickElement(locator)
  ↓
waitForClickability(locator)  → Wait for element
  ↓
element.click()               → Perform action
  ↓
ReportManager.getTest().pass() → Log to report
```

### 4. DataManager

**Responsibility:** Test data access and caching

**Methods:**
```java
getTestData(String file, String key)              // Get JsonNode
getPojoData(String file, String key, Class type) // Get POJO
clearCache()                                      // Clear after suite
```

**Caching Strategy:**
```java
// First call: Read file
JsonNode data = DataManager.getTestData("login.json", "validUser");
// File is now in cache

// Subsequent calls: Retrieve from cache (faster)
JsonNode data2 = DataManager.getTestData("login.json", "validUser");
```

### 5. ReportManager

**Responsibility:** Test reporting with Extent Reports

**Methods:**
```java
getInstance()          // Get ExtentReports instance
createTest(String name) // Create test entry
getTest()               // Get current test
flush()                 // Generate HTML report
```

**Report Generation:**
```
Test Start
  ↓
createTest("login_test")
  ↓
getTest().info("Entering credentials")
  ↓
getTest().pass("Login successful")
  ↓
tearDown() → flush() → target/report.html
```

### 6. WaitsUtil

**Responsibility:** Smart waits for elements

**Methods:**
```java
waitForClickability(By locator)    // Wait until clickable
waitForVisibility(By locator)      // Wait until visible
```

**Wait Strategy:**
```java
// Uses FluentWait with polling
FluentWait<WebDriver>
  .withTimeout(Duration.ofSeconds(10))
  .pollingEvery(Duration.ofMillis(500))
  .ignoring(NoSuchElementException.class)
  .ignoring(StaleElementReferenceException.class)
  .until(condition)
```

---

## Data Flow

### Test Execution Flow

```
1. Test Startup
   ↓
2. BaseTest.setUp() [Before]
   ├─ ConfigReader.getProperty()      → Load config
   ├─ DriverManager.initDriver()      → Initialize WebDriver
   └─ driver.get(baseUrl)             → Navigate to app

3. Test Method Execution
   ├─ Create Page Object
   ├─ Call page methods
   ├─ ElementActions interact with UI
   ├─ ReportManager logs actions
   └─ ScreenshotUtil captures on failure

4. BaseTest.tearDown() [After]
   ├─ Check test result
   ├─ Screenshot if failed
   └─ DriverManager.quitDriver()      → Close browser

5. BaseTest.tearDownSuite() [After Suite]
   ├─ ReportManager.flush()           → Generate report
   └─ DataManager.clearCache()        → Clear cached data
```

### Element Interaction Flow

```
elementActions.clickElement(locator)
  ↓
WaitsUtil.waitForClickability(locator)
  ↓
FluentWait until:
  - Element found
  - Element displayed
  - Element enabled
  ↓
WebElement.click()
  ↓
ReportManager.getTest().pass("Clicked successfully")
  ↓
LoggerUtil log action
```

### Test Data Flow

```
Test Method
  ↓
DataManager.getTestData("file.json", "key")
  ↓
Cache Hit? → Return from cache
  ↓
Cache Miss? → Read from file → Store in cache
  ↓
JsonUtils.readJson() → Parse JSON
  ↓
Return data to test
```

---

## Thread Management

### Parallel Execution Model

```
Master Thread (TestNG)
  ├─ Thread 1 (Test 1)
  │   └─ ThreadLocal<WebDriver> = ChromeDriver1
  ├─ Thread 2 (Test 2)
  │   └─ ThreadLocal<WebDriver> = FirefoxDriver2
  └─ Thread 3 (Test 3)
      └─ ThreadLocal<WebDriver> = ChromeDriver3
```

### Thread Safety Mechanisms

1. **ThreadLocal Driver Storage**
   - Each thread gets its own driver instance
   - No interference between parallel tests

2. **Thread-Safe Report Manager**
   - ThreadLocal<ExtentTest> for test reporting
   - Each thread has isolated test report

3. **ConcurrentHashMap for Caching**
   - Thread-safe data cache
   - Multiple threads can read simultaneously

### Configuration

**testng.xml:**
```xml
<suite parallel="methods" thread-count="4">
    <!-- Tests run in 4 parallel threads -->
</suite>
```

---

## Configuration Management

### Configuration Hierarchy

```
┌─────────────────────────────┐
│  System Properties          │  (Highest Priority)
│  -Denv=qa -Dbrowser=chrome  │
└──────────┬──────────────────┘
           │
┌──────────▼──────────────────┐
│  Environment Config File    │
│  config-qa.properties       │
└──────────┬──────────────────┘
           │
┌──────────▼──────────────────┐
│  Default Values             │  (Lowest Priority)
│  Hardcoded in code          │
└─────────────────────────────┘
```

### Configuration Properties

**Scope: Global**
```properties
browser=chrome              # Browser type
baseUrl=https://app.com    # Application URL
timeout=10                 # Element timeout (seconds)
env=qa                     # Environment name
retryCount=1               # Test retry attempts
```

**Scope: Per Environment**
```
config-qa.properties       → QA environment settings
config-staging.properties  → Staging environment settings
config-prod.properties     → Production environment settings
```

---

## Reporting Architecture

### Extent Reports Structure

```
Report (HTML)
├─ Dashboard
│   ├─ Pass Count
│   ├─ Fail Count
│   └─ Skip Count
├─ Tests
│   ├─ Test 1
│   │   ├─ Info: "Test started"
│   │   ├─ Pass: "Login successful"
│   │   ├─ Screenshot: "screenshot1.png"
│   │   └─ Logs: Console logs
│   └─ Test 2
│       ├─ Info: "Entering credentials"
│       ├─ Fail: "Element not found"
│       └─ Screenshot: "screenshot2.png"
└─ System Info
    ├─ OS
    ├─ Browser
    └─ Java Version
```

### Screenshot Capture Flow

```
Test Execution
  ↓
Exception Occurs?
  ↓
YES → BaseTest.tearDown()
      ↓
     ITestResult.FAILURE?
      ↓
     YES → ScreenshotUtil.capture()
            ↓
           Save to target/screenshot/
            ↓
           Attach to Extent Report
```

---

## Test Execution Flow

### Sequential Execution

```
Test Suite
  ├─ Test 1 (Setup, Execute, Teardown)
  │   └─ Wait for completion
  ├─ Test 2 (Setup, Execute, Teardown)
  │   └─ Wait for completion
  └─ Test 3 (Setup, Execute, Teardown)
      └─ Generate Report

Total Time: T1 + T2 + T3
```

### Parallel Execution

```
Test Suite (thread-count="3")
  ├─ Thread 1: Test 1 (Setup, Execute, Teardown)
  ├─ Thread 2: Test 2 (Setup, Execute, Teardown)
  ├─ Thread 3: Test 3 (Setup, Execute, Teardown)
  └─ Generate Report

Total Time: MAX(T1, T2, T3)  ← Faster!
```

---

## Integration Points

### With Selenium WebDriver

```
Framework Element Actions
         ↓
WebElement.sendKeys()
WebElement.click()
WebElement.isDisplayed()
         ↓
Selenium WebDriver
         ↓
Browser Automation
```

### With TestNG

```
Framework BaseTest
         ↓
@BeforeMethod → setUp()
@Test → test method
@AfterMethod → tearDown()
@AfterSuite → tearDownSuite()
         ↓
TestNG Runner
         ↓
Test Execution
```

### With Cucumber

```
Feature Files (.feature)
         ↓
Step Definitions (Java)
         ↓
Page Objects & Element Actions
         ↓
Selenium WebDriver
```

### With Logging

```
Framework Components
         ↓
LoggerUtil.getLogger()
         ↓
SLF4J (Logger facade)
         ↓
Logback (Implementation)
         ↓
Log files + Console output
```

---

## Scalability Considerations

### Current Limitations

1. **Static Dependencies** - Tight coupling
2. **No Dependency Injection** - Hard to test framework
3. **Single Test Runner** - Limited flexibility
4. **Basic Configuration** - No profiles

### Scalability Improvements Needed

1. **Dependency Injection Framework**
   - Loose coupling
   - Easy testing
   - Better modularity

2. **Configuration Profiles**
   - Environment-specific settings
   - Feature toggles
   - Dynamic configuration

3. **API Testing Layer**
   - Integrate RestAssured
   - API + UI test correlation
   - Hybrid testing

4. **Database Integration**
   - Data validation
   - Test data setup
   - Database cleanup

5. **Performance Monitoring**
   - Execution time tracking
   - Performance baselines
   - Performance reports

---

## Summary

### Architecture Strengths
- ✅ Clear separation of concerns
- ✅ Reusable components
- ✅ Thread-safe parallel execution
- ✅ Flexible configuration
- ✅ Comprehensive reporting

### Architecture Gaps
- ⚠️ No dependency injection
- ⚠️ No API testing support
- ⚠️ Limited database connectivity
- ⚠️ Basic monitoring
- ⚠️ Incomplete documentation

### Recommendations for Enhancement
1. Introduce Spring Boot for DI
2. Add RestAssured for API testing
3. Integrate database layer
4. Add performance metrics
5. Expand documentation

---

**Last Updated:** June 5, 2026


