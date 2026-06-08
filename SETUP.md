# 📦 Phoenix Framework - Setup Guide

## System Requirements

### Minimum Requirements
- **OS:** Windows, Mac, or Linux
- **Java:** JDK 17 or higher
- **Maven:** 3.8.0 or higher
- **Browser:** Chrome 90+, Firefox 88+, or Edge 90+
- **RAM:** 4GB minimum
- **Disk Space:** 2GB minimum

### Recommended Requirements
- **Java:** JDK 21 (LTS)
- **Maven:** 3.9.x
- **RAM:** 8GB or higher
- **IDE:** IntelliJ IDEA / Eclipse / VS Code

---

## 🖥️ Installation Steps

### Step 1: Install Java

#### Windows
```bash
# Download from https://www.oracle.com/java/technologies/downloads/
# Or use choco (if installed)
choco install openjdk17

# Verify installation
java -version
javac -version
```

#### Mac
```bash
# Using Homebrew
brew install openjdk@17

# Set JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
echo $JAVA_HOME
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt-get install openjdk-17-jdk

# Verify
java -version
```

### Step 2: Install Maven

#### Windows
```bash
# Download from https://maven.apache.org/download.cgi
# Unzip to C:\apache-maven-3.9.x
# Add to Path: C:\apache-maven-3.9.x\bin

# Verify
mvn -version
```

#### Mac
```bash
brew install maven

# Verify
mvn -version
```

#### Linux
```bash
sudo apt-get install maven

# Verify
mvn -version
```

### Step 3: Set Environment Variables

#### Windows
```
JAVA_HOME = C:\Program Files\Java\jdk-17
MAVEN_HOME = C:\apache-maven-3.9.x
PATH = %JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%
```

#### Mac/Linux
```bash
export JAVA_HOME=/path/to/jdk-17
export MAVEN_HOME=/path/to/maven
export PATH=$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH
```

### Step 4: Clone Repository

```bash
# Clone the project
git clone <repository-url>

# Navigate to project
cd Phoenix

# Verify structure
ls -la  # or dir (Windows)
```

### Step 5: Install Dependencies

```bash
# Download all dependencies
mvn clean install

# This will:
# - Clean previous builds
# - Download all dependencies from pom.xml
# - Compile source code
# - Run tests (if configured)
# - Package the project
```

---

## 🔧 IDE Setup

### IntelliJ IDEA

1. **Open Project**
   - File → Open
   - Select Phoenix folder
   - Click OK

2. **Configure SDK**
   - File → Project Structure
   - Select SDK: JDK 17
   - Click Apply

3. **Configure TestNG Plugin**
   - IntelliJ → Preferences
   - Plugins → Search "TestNG"
   - Install TestNG
   - Restart IDE

4. **Import Maven Project**
   - Right-click pom.xml
   - Maven → Reload Project

5. **Configure VM Options (if needed)**
   - Run → Edit Configurations
   - Select test template
   - VM options: `-Xmx1024m -Xms512m`

### Eclipse

1. **Import Project**
   - File → Import
   - Maven → Existing Maven Projects
   - Browse to Phoenix folder
   - Select pom.xml
   - Finish

2. **Install TestNG**
   - Help → Eclipse Marketplace
   - Search "TestNG"
   - Install

3. **Configure JRE**
   - Window → Preferences
   - Java → Installed JREs
   - Add JDK 17
   - Set as default

### VS Code

1. **Install Extensions**
   - Extension Pack for Java
   - Test Explorer UI
   - Maven for Java

2. **Open Folder**
   - File → Open Folder
   - Select Phoenix

3. **Configure settings.json**
```json
{
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-17",
            "path": "/path/to/jdk-17"
        }
    ]
}
```

---

## 📋 Configuration Files

### 1. pom.xml

Located at: `Phoenix/pom.xml`

Key sections:
```xml
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
</properties>

<dependencies>
    <!-- Your dependencies here -->
</dependencies>
```

**Do not modify** unless adding new libraries.

### 2. config-qa.properties

Located at: `src/test/resources/config/config-qa.properties`

```properties
browser=chrome              # Browser to use
baseUrl=https://yourapp.com # Base URL
timeout=10                  # Element timeout in seconds
env=qa                      # Environment
retryCount=1                # Test retry count
```

**Modify** as needed for your test environment.

### 3. TestNG XML Files

Located at: `src/test/`

- **testng-master.xml** - Main suite, includes all sub-suites
- **testng-cucumber.xml** - Cucumber BDD tests
- **testng-testng.xml** - TestNG unit tests

---

## 🌍 Multi-Environment Setup

### Create New Environment Config

1. **Create new properties file**
```bash
# Create config file for staging environment
touch src/test/resources/config/config-staging.properties
```

2. **Add configuration**
```properties
browser=firefox
baseUrl=https://staging.yourapp.com
timeout=15
env=staging
retryCount=2
```

3. **Run tests in specific environment**
```bash
mvn test -Denv=staging
```

### Supported Environments
```
qa          → config-qa.properties
staging     → config-staging.properties
prod        → config-prod.properties (if exists)
dev         → config-dev.properties (if exists)
```

---

## 🌐 Browser Driver Setup

### Automatic Driver Management

The framework automatically manages browser drivers using Selenium 4.43.0

**Supported Browsers:**
- Chrome
- Firefox
- Edge
- Safari (limited)

### Manual Driver Setup (Optional)

If automatic driver download fails:

#### Chrome
```bash
# Download from https://googlechromelabs.github.io/chrome-for-testing/
# Place chromedriver in PATH or specify in code
```

#### Firefox
```bash
# Download geckodriver from https://github.com/mozilla/geckodriver/releases
# Place geckodriver in PATH
```

#### Edge
```bash
# Download edgedriver from https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/
# Place msedgedriver in PATH
```

---

## 📊 Verify Installation

### Run Verification Tests

```bash
# Quick verification
mvn test -Dtest=LoginApplicationTest

# Full verification
mvn test

# Check if report generated
# Should see: target/report.html created
```

### Check Logs

```bash
# View test logs
cat logs/test.log

# View application logs
cat logs/application.log
```

### Verify Directory Structure

```bash
# Should see these directories created:
target/
├── classes/
├── test-classes/
├── report.html
├── screenshot/
└── surefire-reports/

logs/
├── test.log
└── application.log
```

---

## ⚙️ Advanced Configuration

### Maven Settings

Create `~/.m2/settings.xml` for custom Maven configuration:

```xml
<settings>
    <mirrors>
        <mirror>
            <id>central</id>
            <name>Central Repository</name>
            <url>https://repo.maven.apache.org/maven2</url>
            <mirrorOf>central</mirrorOf>
        </mirror>
    </mirrors>
</settings>
```

### Java Memory Settings

Set JVM memory for Maven:

```bash
# Windows
set MAVEN_OPTS=-Xmx1024m -Xms512m

# Mac/Linux
export MAVEN_OPTS=-Xmx1024m -Xms512m
```

### Parallel Execution

Update `testng.xml`:

```xml
<suite name="Parallel Suite" parallel="methods" thread-count="4">
    <!-- your tests -->
</suite>
```

---

## 🔒 Security Setup

### Credentials Management

**Do NOT hardcode credentials.** Use environment variables:

```properties
# config-qa.properties
username=${TEST_USERNAME}
password=${TEST_PASSWORD}
```

Set environment variables:

```bash
# Windows
set TEST_USERNAME=admin
set TEST_PASSWORD=password123

# Mac/Linux
export TEST_USERNAME=admin
export TEST_PASSWORD=password123
```

### gitignore Configuration

Ensure `.gitignore` includes:

```
# Sensitive files
config-*.properties
logs/
target/
.DS_Store
*.log

# IDE files
.idea/
.vscode/
*.swp
*.iml
```

---

## 🧪 Troubleshooting Setup

### Issue: Maven not recognized

**Solution:**
```bash
# Check Maven installation
mvn -version

# Add to PATH if needed
# Windows: Add C:\apache-maven-VERSION\bin to Environment Variables
# Mac/Linux: export PATH=$PATH:/path/to/maven/bin
```

### Issue: Java version mismatch

**Solution:**
```bash
# Verify Java version
java -version

# Should show: openjdk version "17.*" or higher

# Update JAVA_HOME if needed
echo $JAVA_HOME
```

### Issue: Tests fail on first run

**Solution:**
```bash
# Clean build
mvn clean install

# Force update dependencies
mvn clean install -U
```

### Issue: WebDriver not found

**Solution:**
```bash
# Selenium 4 auto-downloads drivers
# If issue persists, manually download:
# Chrome: https://chromedriver.chromium.org/
# Firefox: https://github.com/mozilla/geckodriver/releases

# Add to PATH or update WebDriverFactory.java
```

### Issue: Cannot connect to database (if needed)

**Solution:**
```bash
# Check database connection properties
# Ensure database server is running
# Verify credentials in config file
```

---

## ✅ Post-Installation Checklist

- [ ] Java 17+ installed and verified
- [ ] Maven 3.8+ installed and verified
- [ ] Git installed and configured
- [ ] Repository cloned successfully
- [ ] All dependencies downloaded (`mvn clean install`)
- [ ] IDE configured with JDK 17
- [ ] Project opens without errors in IDE
- [ ] Configuration files reviewed and updated
- [ ] Browsers installed on system
- [ ] Sample test runs successfully
- [ ] Reports generated at `target/report.html`
- [ ] Logs created at `logs/`

---

## 📚 Next Steps

1. **Read:** [README.md](./README.md) for overview
2. **Learn:** [USAGE.md](./USAGE.md) for framework usage
3. **Explore:** [TESTING.md](./TESTING.md) for test creation
4. **Study:** [ARCHITECTURE.md](./ARCHITECTURE.md) for design

---

## 🆘 Support

If you encounter issues:

1. Check [TROUBLESHOOTING.md](./TROUBLESHOOTING.md)
2. Review setup logs
3. Ensure all prerequisites installed
4. Check dependency versions in pom.xml
5. Contact development team

---

**Last Updated:** June 5, 2026


