# 🐛 Phoenix Framework - Troubleshooting Guide

## Quick Navigation

- [Installation Issues](#installation-issues)
- [Build & Compilation Issues](#build--compilation-issues)
- [Test Execution Issues](#test-execution-issues)
- [WebDriver Issues](#webdriver-issues)
- [Element Interaction Issues](#element-interaction-issues)
- [Reporting Issues](#reporting-issues)
- [Configuration Issues](#configuration-issues)
- [Performance Issues](#performance-issues)
- [Parallel Execution Issues](#parallel-execution-issues)

---

## Installation Issues

### Issue: Java not recognized

**Error:**
```
'java' is not recognized as an internal or external command
```

**Solutions:**

1. **Verify Java Installation**
   ```bash
   java -version
   javac -version
   ```

2. **Add to PATH (Windows)**
   - System Properties → Environment Variables
   - Edit PATH variable
   - Add: `C:\Program Files\Java\jdk-17\bin`
   - Restart terminal

3. **Set JAVA_HOME**
   ```bash
   # Windows
   set JAVA_HOME=C:\Program Files\Java\jdk-17
   
   # Mac/Linux
   export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home
   export PATH=$JAVA_HOME/bin:$PATH
   ```

4. **Reinstall Java**
   - Download from oracle.com
   - Reinstall to default location
   - Verify installation

---

### Issue: Maven not recognized

**Error:**
```
'mvn' is not recognized as an internal or external command
```

**Solutions:**

1. **Verify Maven Installation**
   ```bash
   mvn -version
   ```

2. **Add Maven to PATH**
   - Download Maven from apache.org
   - Extract to `C:\apache-maven-3.9.x`
   - Add to PATH: `C:\apache-maven-3.9.x\bin`
   - Restart terminal

3. **Set MAVEN_HOME**
   ```bash
   # Windows
   set MAVEN_HOME=C:\apache-maven-3.9.x
   
   # Mac/Linux
   export MAVEN_HOME=/usr/local/apache-maven-3.9.x
   export PATH=$MAVEN_HOME/bin:$PATH
   ```

---

### Issue: Git repository clone fails

**Error:**
```
fatal: could not read Username for 'https://github.com': terminal prompts disabled
```

**Solutions:**

1. **Using HTTPS with Token**
   ```bash
   git clone https://<token>@github.com/<user>/Phoenix.git
   ```

2. **Using SSH**
   ```bash
   # Generate SSH key
   ssh-keygen -t rsa -b 4096
   
   # Add to GitHub
   cat ~/.ssh/id_rsa.pub
   
   # Clone with SSH
   git clone git@github.com:<user>/Phoenix.git
   ```

3. **Configure Git Credentials**
   ```bash
   git config --global user.name "Your Name"
   git config --global user.email "your.email@example.com"
   ```

---

## Build & Compilation Issues

### Issue: Maven build fails - dependency not found

**Error:**
```
Could not find artifact com.fasterxml.jackson.core:jackson-databind:jar:2.16.1
```

**Solutions:**

1. **Update Maven Repository**
   ```bash
   mvn clean install -U
   ```

2. **Check Maven Settings**
   ```bash
   # View current settings
   mvn help:describe
   
   # Update settings.xml
   # ~/.m2/settings.xml
   ```

3. **Clear Maven Cache**
   ```bash
   # Windows
   rmdir %USERPROFILE%\.m2\repository
   
   # Mac/Linux
   rm -rf ~/.m2/repository
   
   # Rebuild
   mvn clean install
   ```

4. **Check Network Connection**
   ```bash
   # Test connectivity
   ping repo.maven.apache.org
   ```

---

### Issue: Java compilation error - version mismatch

**Error:**
```
error: Source option 17 is not supported. Use 8 or less.
```

**Solutions:**

1. **Check Java Version**
   ```bash
   java -version
   # Should show: openjdk version "17" or higher
   ```

2. **Update IDE JDK**
   - IntelliJ: File → Project Structure → SDK → Select JDK 17
   - Eclipse: Window → Preferences → Java → Installed JREs → Select Java 17

3. **Set JAVA_HOME Correctly**
   ```bash
   echo $JAVA_HOME
   # Should point to JDK 17, not JRE
   ```

---

### Issue: pom.xml parsing error

**Error:**
```
org.apache.maven.model.resolution.ModelResolutionException: Could not find artifact
```

**Solutions:**

1. **Validate pom.xml**
   ```bash
   mvn validate
   ```

2. **Check XML Syntax**
   - Open pom.xml in editor
   - Verify all tags are properly closed
   - Check for special characters

3. **Rebuild Project**
   ```bash
   mvn clean install -DskipTests
   ```

---

## Test Execution Issues

### Issue: No tests found to run

**Error:**
```
No tests run. See reports in target/surefire-reports for details.
```

**Solutions:**

1. **Verify Test Naming**
   ```
   Test classes must end with "Test"
   Example: LoginApplicationTest.java
   ```

2. **Verify Test Location**
   ```
   Tests should be in: src/test/java/
   Not in: src/main/java/
   ```

3. **Check Test Annotations**
   ```java
   @Test  // Required annotation
   public void testExample() {}
   ```

4. **Verify TestNG Configuration**
   ```bash
   # Check testng.xml exists
   # Can be in src/test/resources/ or project root
   ```

5. **Run Specific Test**
   ```bash
   mvn test -Dtest=LoginApplicationTest
   ```

---

### Issue: Build passes but tests don't run

**Error:**
```
BUILD SUCCESS (but no tests executed)
```

**Solutions:**

1. **Check Test Includes**
   ```xml
   <!-- In pom.xml, ensure includes are set -->
   <includes>
       <include>**/*Test.java</include>
       <include>**/*Tests.java</include>
   </includes>
   ```

2. **Skip Test Setting**
   ```bash
   # Check if tests are being skipped
   mvn test -DskipTests=false
   ```

3. **Verify TestNG Plugin**
   ```bash
   # Should see TestNG in output
   mvn test -X | grep testng
   ```

---

### Issue: Test timeouts

**Error:**
```
org.testng.internal.thread.TestNGThreadPoolException: 
Test didn't start within timeout of 30000ms
```

**Solutions:**

1. **Increase Timeout in testng.xml**
   ```xml
   <suite name="Suite" configfailurepolicy="continue">
       <test name="test" timeout="60000">
   ```

2. **Check System Resources**
   ```bash
   # Check available memory
   java -Xmx1024m -Xms512m -version
   
   # Monitor system while running
   top (Mac/Linux)
   taskmgr (Windows)
   ```

3. **Reduce Parallel Thread Count**
   ```bash
   mvn test -DthreadCount=2
   ```

---

## WebDriver Issues

### Issue: ChromeDriver not found

**Error:**
```
Unable to locate the ChromeDriver executable
```

**Solutions:**

1. **Verify Chrome Installation**
   ```bash
   # Check Chrome version
   chrome --version
   
   # Mac
   /Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome --version
   ```

2. **Download Matching ChromeDriver**
   - Go to: https://googlechromelabs.github.io/chrome-for-testing/
   - Download driver matching your Chrome version
   - Place in PATH or project directory

3. **Set Driver Path Explicitly**
   ```java
   System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
   WebDriver driver = new ChromeDriver();
   ```

4. **Use WebDriver Manager (if available)**
   ```java
   WebDriverManager.chromedriver().setup();
   WebDriver driver = new ChromeDriver();
   ```

---

### Issue: Connection refused - can't connect to browser

**Error:**
```
Unable to connect to localhost:9515
```

**Solutions:**

1. **Check Port Availability**
   ```bash
   # Windows
   netstat -ano | findstr :9515
   
   # Mac/Linux
   lsof -i :9515
   ```

2. **Kill Existing Processes**
   ```bash
   # Windows
   taskkill /PID <PID> /F
   
   # Mac/Linux
   kill -9 <PID>
   ```

3. **Increase Wait Time**
   ```java
   DriverManager.initDriver("chrome");
   Thread.sleep(3000);  // Wait for driver to start
   WebDriver driver = DriverManager.getDriver();
   ```

---

### Issue: Browser hangs or not responding

**Error:**
```
unknown error: Chrome is being controlled by automated test software
```

**Solutions:**

1. **Restart Driver**
   ```bash
   mvn test  # Fresh driver for each test
   ```

2. **Close Browser Properly**
   ```java
   @AfterMethod
   public void tearDown() {
       try {
           driver.quit();  // Use quit, not close
       } finally {
           DriverManager.quitDriver();
       }
   }
   ```

3. **Check for Resource Leaks**
   - Monitor memory usage
   - Check for zombie processes
   - Ensure cleanup in @AfterMethod

---

## Element Interaction Issues

### Issue: NoSuchElementException

**Error:**
```
org.openqa.selenium.NoSuchElementException: 
no such element: Unable to locate element
```

**Solutions:**

1. **Verify Locator**
   ```java
   // Use inspector to verify locator
   // Open browser dev tools: F12
   // Right-click element → Inspect
   // Copy XPath or CSS selector
   ```

2. **Check Element Visibility**
   ```java
   // Wait for element instead of immediate click
   WebElement element = waitsUtil.waitForVisibility(locator);
   ```

3. **Handle Dynamic Elements**
   ```java
   // Wait for element to be clickable
   WebElement element = waitsUtil.waitForClickability(locator);
   element.click();
   ```

4. **Check for iFrames**
   ```java
   // If element in iFrame
   WebElement iframe = driver.findElement(By.id("frameId"));
   driver.switchTo().frame(iframe);
   // Now find element
   ```

5. **Increase Wait Timeout**
   ```java
   Duration timeout = Duration.ofSeconds(20);
   WebElement element = waitsUtil.waitForVisibility(locator, timeout);
   ```

---

### Issue: StaleElementReferenceException

**Error:**
```
org.openqa.selenium.StaleElementReferenceException: 
stale element reference
```

**Solutions:**

1. **Re-fetch Element**
   ```java
   // Instead of storing element
   WebElement element = driver.findElement(locator);
   element.click();
   
   // Re-fetch after DOM change
   element = driver.findElement(locator);
   element.sendKeys("text");
   ```

2. **Use ElementActions Wrapper**
   ```java
   // ElementActions handles re-fetching
   elementActions.clickElement(locator);
   elementActions.enterText(locator, "text");
   ```

3. **Increase Polling Interval**
   ```java
   // In WaitsUtil
   FluentWait<WebDriver> wait = new FluentWait<>(driver)
       .withTimeout(Duration.ofSeconds(10))
       .pollingEvery(Duration.ofMillis(1000))  // Increased from 500ms
   ```

---

### Issue: Element not clickable

**Error:**
```
org.openqa.selenium.ElementNotInteractableException: 
element not interactable (Reasons: element is not visible)
```

**Solutions:**

1. **Wait for Element**
   ```java
   // Wait for element to be clickable
   WebElement element = waitsUtil.waitForClickability(locator);
   element.click();
   ```

2. **Scroll to Element**
   ```java
   JavascriptExecutor js = (JavascriptExecutor) driver;
   js.executeScript("arguments[0].scrollIntoView(true);", element);
   element.click();
   ```

3. **Use JavaScript Click**
   ```java
   JavascriptExecutor js = (JavascriptExecutor) driver;
   js.executeScript("arguments[0].click();", element);
   ```

4. **Check for Overlays**
   ```
   Element might be hidden by:
   - Modal dialog
   - Overlay banner
   - Sticky header
   
   Close/dismiss first, then click
   ```

---

## Reporting Issues

### Issue: Report not generated

**Error:**
```
target/report.html not created
```

**Solutions:**

1. **Verify Report Location**
   ```bash
   # Check if directory exists
   ls target/
   # or
   dir target\
   ```

2. **Check ReportManager Configuration**
   ```java
   ReportManager.createTest("TestName");
   ReportManager.flush();  // Must call flush()
   ```

3. **Verify Directory Permissions**
   ```bash
   # Ensure write permission to target/
   chmod 755 target/
   ```

4. **Check Report Configuration**
   ```java
   // In ReportManager
   ExtentSparkReporter reporter = 
       new ExtentSparkReporter("target/report.html");
   // Path should be correct
   ```

---

### Issue: Screenshots not attached to report

**Error:**
```
Screenshots folder empty, not in report
```

**Solutions:**

1. **Verify Screenshot Path**
   ```bash
   # Check if directory exists
   ls target/screenshot/
   ```

2. **Ensure Screenshot Capture**
   ```java
   @AfterMethod
   public void tearDown(ITestResult result) {
       if (result.getStatus() == ITestResult.FAILURE) {
           String path = ScreenshotUtil.capture(result.getName());
           ReportManager.getTest().fail("Failed").addScreenCaptureFromPath(path);
       }
   }
   ```

3. **Verify ReportManager Initialized**
   ```java
   // In Listeners
   if (ReportManager.getTest() != null) {
       ReportManager.getTest().fail("Failed");
   }
   ```

---

## Configuration Issues

### Issue: Configuration file not found

**Error:**
```
java.io.FileNotFoundException: 
src/test/resources/config/config-qa.properties (No such file or directory)
```

**Solutions:**

1. **Verify File Location**
   ```bash
   # Should be at
   src/test/resources/config/config-qa.properties
   
   # Check if exists
   ls src/test/resources/config/
   ```

2. **Create Configuration File**
   ```bash
   mkdir -p src/test/resources/config
   touch src/test/resources/config/config-qa.properties
   ```

3. **Add Required Properties**
   ```properties
   browser=chrome
   baseUrl=https://yourapp.com
   timeout=10
   env=qa
   retryCount=1
   ```

4. **Verify Maven Resources Plugin**
   ```xml
   <plugin>
       <groupId>org.apache.maven.plugins</groupId>
       <artifactId>maven-resources-plugin</artifactId>
       <version>3.2.0</version>
   </plugin>
   ```

---

### Issue: Property value not found

**Error:**
```
java.lang.IllegalArgumentException: Property not found: baseUrl
```

**Solutions:**

1. **Verify Property Name**
   ```bash
   # Check config file spelling
   grep "baseUrl" src/test/resources/config/config-qa.properties
   ```

2. **Check Property Format**
   ```properties
   # Correct format
   key=value
   
   # Avoid
   key = value  # Spaces around =
   key:value    # Colon instead of =
   ```

3. **Add Default Value**
   ```java
   String baseUrl = ConfigReader.getProperty("baseUrl", "https://default.com");
   ```

---

## Performance Issues

### Issue: Tests running very slowly

**Causes & Solutions:**

1. **Excessive Waiting**
   ```java
   // Reduce timeout if element loads faster
   Duration timeout = Duration.ofSeconds(5);  // Instead of 10
   WebElement element = waitsUtil.waitForVisibility(locator, timeout);
   ```

2. **Unnecessary Delays**
   ```java
   // Remove sleep statements
   Thread.sleep(2000);  // ❌ Remove this
   
   // Use proper waits instead
   waitsUtil.waitForVisibility(locator);  // ✅ Use this
   ```

3. **Browser Overhead**
   ```bash
   # Use headless mode for faster execution
   mvn test -Dheadless=true
   ```

4. **Network Issues**
   ```
   - Check internet connection
   - Test in local environment
   - Use VPN if needed
   ```

---

### Issue: Out of memory error

**Error:**
```
java.lang.OutOfMemoryError: Java heap space
```

**Solutions:**

1. **Increase JVM Memory**
   ```bash
   export MAVEN_OPTS="-Xmx2048m -Xms1024m"
   mvn test
   ```

2. **In IDE (IntelliJ)**
   ```
   File → Project Structure → Project Settings
   → Build, Execution, Deployment → Compiler
   → Set Xmx to 2048m
   ```

3. **Clear Cache**
   ```bash
   mvn clean
   rm -rf target/
   ```

4. **Reduce Parallel Threads**
   ```bash
   mvn test -DthreadCount=2
   ```

---

## Parallel Execution Issues

### Issue: Tests fail in parallel but pass sequentially

**Causes:**

1. **Shared State**
   - Tests using global variables
   - Shared driver instance
   - Non-thread-safe operations

**Solution:**
```java
// ✅ Use ThreadLocal
private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

// ❌ Avoid shared driver
private static WebDriver driver;
```

2. **Test Dependency**
   - Test A expects Test B to run first
   - Sharing test data between tests

**Solution:**
```java
// Make each test independent
@Test
public void testA() {
    // Setup its own data
}

@Test
public void testB() {
    // Don't depend on testA
}
```

---

### Issue: Deadlock in parallel execution

**Error:**
```
All threads blocked, no progress
```

**Solutions:**

1. **Add Thread Timeout**
   ```xml
   <suite name="Suite" timeout="30000">
   ```

2. **Reduce Thread Count**
   ```bash
   mvn test -DthreadCount=2
   ```

3. **Identify Bottleneck**
   ```
   - Check logs for blocked threads
   - Review shared resources
   - Look for synchronized blocks
   ```

4. **Increase System Resources**
   ```
   - More RAM
   - More CPU cores
   - Faster disk
   ```

---

## Debug Checklist

Before reporting an issue, verify:

- [ ] Java 17+ installed: `java -version`
- [ ] Maven installed: `mvn -version`
- [ ] Git repository cloned: `cd Phoenix`
- [ ] Dependencies installed: `mvn clean install`
- [ ] Config file exists: `src/test/resources/config/config-qa.properties`
- [ ] Test runs locally: `mvn test`
- [ ] Report generated: `target/report.html`
- [ ] Browser installed: Chrome/Firefox/Edge
- [ ] Internet connection working
- [ ] No antivirus blocking ports
- [ ] No firewall blocking connections
- [ ] Disk space available: > 2GB
- [ ] RAM available: > 4GB
- [ ] No proxy issues
- [ ] Recent code changes reviewed

---

## Getting Help

### Provide Information

When reporting issues, include:

1. **Environment**
   ```
   OS: Windows 10/Mac/Linux
   Java: openjdk version "17"
   Maven: 3.9.x
   Browser: Chrome Version XX
   ```

2. **Command That Failed**
   ```bash
   mvn test -Denv=qa -Dbrowser=chrome
   ```

3. **Full Error Message**
   ```
   (Include complete stack trace)
   ```

4. **Logs**
   ```
   logs/test.log excerpt
   Console output
   ```

5. **Steps to Reproduce**
   ```
   1. Clone repository
   2. Run: mvn clean install
   3. Run: mvn test
   4. Error occurs at step X
   ```

---

**Last Updated:** June 5, 2026


