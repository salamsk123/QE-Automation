# 🔥 Phoenix Automation Framework

## Overview

Phoenix is a **BDD-Driven Test Automation Framework** built with Java, Selenium, Cucumber, and TestNG. It provides a robust foundation for enterprise-grade test automation with support for parallel execution, multiple environments, and comprehensive reporting.

**Current Version:** 1.0-SNAPSHOT  
**Framework Score:** 6.5/10  
**Enterprise Readiness:** 35%

---

## ⭐ Key Features

### ✅ What's Working Well
- **Thread-Local Driver Management** - Safe parallel test execution
- **BDD Integration** - Cucumber + TestNG with feature files
- **Multi-Environment Support** - QA, Staging, Production configurations
- **JSON Test Data Management** - Data-driven testing with caching
- **Comprehensive Logging** - SLF4J + Logback integration
- **Extent Reports** - Beautiful HTML test reports
- **Automatic Screenshots** - Failure screenshots in reports
- **Retry Mechanism** - Automatic test retry on failure
- **Page Object Model** - Clean test code organization

### ⚠️ Needs Enhancement
- No Dependency Injection framework
- API testing infrastructure missing
- No database integration layer
- Basic exception handling
- Limited documentation
- No performance monitoring

---

## 📋 Quick Start

### Prerequisites
- **Java:** 17 or higher
- **Maven:** 3.8.0 or higher
- **Git:** Any recent version

### Installation

```bash
# Clone the repository
git clone <repository-url>
cd Phoenix

# Build the project
mvn clean install

# Run tests
mvn test
```

### Run Specific Test Suite

```bash
# Run all tests
mvn test

# Run smoke tests only
mvn test -Dgroups=smoke

# Run regression tests
mvn test -Dgroups=regression

# Run in specific environment
mvn test -Denv=qa
mvn test -Denv=staging
```

---

## 📁 Project Structure

```
Phoenix/
├── src/
│   ├── main/
│   │   └── java/org/example/
│   │
│   └── test/
│       ├── java/
│       │   ├── core/                    # Core framework
│       │   │   ├── BaseTest.java
│       │   │   ├── ConfigReader.java
│       │   │   ├── DriverManager.java
│       │   │   ├── WebDriverFactory.java
│       │   │   ├── Listeners.java
│       │   │   ├── DataManager.java
│       │   │   └── retry/
│       │   │
│       │   ├── pages/                   # Page Object Models
│       │   │   ├── BasePage.java
│       │   │   └── LoginPage.java
│       │   │
│       │   ├── utils/                   # Utility Classes
│       │   │   ├── ElementActions.java
│       │   │   ├── WaitsUtil.java
│       │   │   ├── ScreenshotUtil.java
│       │   │   ├── LoggerUtil.java
│       │   │   ├── ReportManager.java
│       │   │   └── JsonUtils.java
│       │   │
│       │   ├── models/                  # Data Models
│       │   │   └── LoginData.java
│       │   │
│       │   ├── runners/                 # Test Runners
│       │   │   ├── CucumberRunner.java
│       │   │   └── TestNGRunner.java
│       │   │
│       │   ├── tests/
│       │   │   └── stepDefinitions/     # Step Definitions
│       │   │       └── LoginSteps.java
│       │   │
│       │   ├── test/
│       │   │   └── hooks/               # Cucumber Hooks
│       │   │       └── Hooks.java
│       │   │
│       │   ├── features/                # Feature Files
│       │   │   └── login.feature
│       │   │
│       │   └── core/
│       │       └── context/             # Test Context
│       │           ├── ScenarioContext.java
│       │           ├── TestContext.java
│       │           └── ContextKey.java
│       │
│       ├── resources/
│       │   ├── config/
│       │   │   └── config-qa.properties
│       │   └── testdata/
│       │
│       └── testng-*.xml                # TestNG Configuration
│
├── pom.xml                             # Maven Configuration
├── target/
│   ├── report.html                     # Extent Report
│   └── screenshot/                     # Failure Screenshots
│
└── Documentation/
    ├── README.md                       # This file
    ├── SETUP.md                        # Setup Guide
    ├── USAGE.md                        # Usage Examples
    ├── ARCHITECTURE.md                 # Architecture Details
    └── TESTING.md                      # Testing Guide
```

---

## 🛠️ Core Components

### 1. **DriverManager**
Thread-safe WebDriver management using ThreadLocal pattern
```java
DriverManager.initDriver("chrome");
WebDriver driver = DriverManager.getDriver();
DriverManager.quitDriver();
```

### 2. **ConfigReader**
Environment-specific configuration management
```java
String baseUrl = ConfigReader.getProperty("baseUrl");
String browser = ConfigReader.getProperty("browser");
```

### 3. **ElementActions**
Common element interactions with built-in waits and logging
```java
elementActions.clickElement(locator);
elementActions.enterText(locator, text);
elementActions.getElementText(locator);
```

### 4. **DataManager**
Thread-safe JSON test data access with caching
```java
JsonNode data = DataManager.getTestData("login.json", "validUser");
LoginData pojo = DataManager.getPojoData("login.json", "validUser", LoginData.class);
```

### 5. **ReportManager**
Extent Reports integration with thread-safe operations
```java
ReportManager.createTest("TestName");
ReportManager.getTest().pass("Step passed");
ReportManager.flush();
```

---

## 🧪 Test Execution

### Running Tests via Maven

```bash
# Clean build and run all tests
mvn clean test

# Run without rebuilding
mvn test

# Run specific test class
mvn test -Dtest=LoginApplicationTest

# Run with specific environment
mvn test -Denv=qa -Denv=staging -Denv=prod

# Run specific test groups
mvn test -Dgroups=smoke
mvn test -Dgroups=regression

# Run with specific browser
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge

# Parallel execution
mvn test -DparallelSuites=2 -DthreadCount=4
```

### Running Tests via IDE

**IntelliJ IDEA:**
- Right-click on test class → Run
- Right-click on feature file → Run

**Eclipse:**
- Right-click on test → Run As → TestNG Test

---

## 📊 Reports

### Extent Reports
HTML reports are generated automatically after test execution:
- **Location:** `target/report.html`
- **Contains:** 
  - Test execution summary
  - Pass/Fail/Skip statistics
  - Screenshots on failure
  - Execution timeline
  - Detailed logs

### Cucumber Reports
- **Location:** `target/cucumber-report.html`

### TestNG Reports
- **Location:** `target/surefire-reports/`

---

## 🔧 Configuration

### Environment Setup

Edit `config-qa.properties` or create new environment files:

```properties
# config-qa.properties
browser=chrome
baseUrl=https://www.yourapp.com
timeout=10
env=qa
retryCount=1
```

### Browsers Supported
- Chrome (default)
- Firefox
- Edge
- Safari (limited support)

### Timeouts
- Default Element Timeout: 10 seconds
- Page Load Timeout: 30 seconds
- Polling Interval: 500 milliseconds

---

## 📝 Writing Tests

### TestNG Test Example
```java
public class LoginApplicationTest extends BaseTest {
    @Test
    public void loginApplicationTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin("admin", "password123");
        // Assertions here
    }
}
```

### Cucumber Feature Example
```gherkin
Feature: Login
  Scenario: User can login with valid credentials
    Given user launches application tries Login
    Then user logs in as "validUser" for Data Driven Test
```

### Step Definition Example
```java
@Given("user launches application tries Login")
public void launchApp() {
    // Implementation
}
```

---

## 🐛 Troubleshooting

### Common Issues

**Issue:** Tests fail with "Driver not initialized"
```
Solution: Ensure @BeforeMethod calls DriverManager.initDriver()
```

**Issue:** "Property not found" error
```
Solution: Check config-qa.properties exists and has required properties
```

**Issue:** Screenshots not captured
```
Solution: Ensure target/screenshot/ directory exists
```

**Issue:** Tests run slowly
```
Solution: Increase timeout in config or check network
```

---

## 📚 Dependencies

### Key Libraries
- **Selenium:** 4.43.0 - WebDriver automation
- **Cucumber:** 7.34.2 - BDD framework
- **TestNG:** 7.10.2 - Test execution
- **Extent Reports:** 5.1.0 - Reporting
- **SLF4J + Logback:** 2.0.9 + 1.4.11 - Logging
- **Jackson:** 3.1.2 - JSON processing

See `pom.xml` for complete dependency list.

---

## 🗺️ Roadmap

### Phase 1: Stability (Current)
- ✅ Core framework setup
- ✅ BDD integration
- ✅ Parallel execution
- ✅ Reporting

### Phase 2: Enhancement (Next)
- ⏳ Dependency Injection
- ⏳ API Testing
- ⏳ Database Integration
- ⏳ Enhanced Exception Handling

### Phase 3: Enterprise
- ⏳ Performance Monitoring
- ⏳ Cloud Integration
- ⏳ CI/CD Pipeline
- ⏳ Advanced Security

---

## 📖 Documentation

- **[SETUP.md](./SETUP.md)** - Detailed setup instructions
- **[USAGE.md](./USAGE.md)** - Framework usage guide
- **[ARCHITECTURE.md](./ARCHITECTURE.md)** - System design
- **[TESTING.md](./TESTING.md)** - Testing guidelines
- **[FRAMEWORK_REVIEW.md](./FRAMEWORK_REVIEW.md)** - Comprehensive review
- **[ENTERPRISE_ENHANCEMENTS.md](./ENTERPRISE_ENHANCEMENTS.md)** - Enhancement guide

---

## 🤝 Contributing

### Code Style
- Follow Java naming conventions
- Use meaningful variable names
- Add comments for complex logic
- Write descriptive test names

### Pull Request Process
1. Create a feature branch
2. Make changes
3. Test thoroughly
4. Submit PR with description
5. Wait for review

---

## 📞 Support & Issues

For issues or questions:
1. Check [TROUBLESHOOTING.md](./TROUBLESHOOTING.md)
2. Review test logs in `logs/` directory
3. Check Extent Report in `target/report.html`
4. Review framework documentation

---

## 📄 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👥 Team

Developed and maintained by the QA Automation Team.

---

## 🎯 Current Status

| Aspect | Status | Score |
|--------|--------|-------|
| Functionality | ✅ Working | 7/10 |
| Code Quality | ⚠️ Needs work | 5/10 |
| Documentation | ❌ Minimal | 2/10 |
| Enterprise Ready | ⚠️ In progress | 3/10 |

**Action Required:** See [FRAMEWORK_REVIEW.md](./FRAMEWORK_REVIEW.md) for detailed analysis and [ENTERPRISE_ENHANCEMENTS.md](./ENTERPRISE_ENHANCEMENTS.md) for improvement roadmap.

---

**Last Updated:** June 5, 2026  
**Version:** 1.0-SNAPSHOT


