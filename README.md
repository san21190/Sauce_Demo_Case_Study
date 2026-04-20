# SauceDemo Automation Testing Framework

A comprehensive test automation framework for SauceDemo e-commerce application using Selenium WebDriver, TestNG, and ExtentReports.

## 📋 Table of Contents
- [Prerequisites](#prerequisites)
- [Framework Setup](...)
- [Dependencies](..)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Test Execution](#test-execution)
- [Reporting](#reporting)
- [Design Notes](#design-notes)

## 🔧 Prerequisites

### System Requirements
- **Java**: JDK 9 or higher
- **Maven**: 3.6.0 or higher
- **Operating System**: Windows 10/11, macOS, or Linux
- **Browser**: Chrome (recommended), Firefox, Edge, or Internet Explorer

### Browser Drivers
- ChromeDriver (included in `/drivers` folder)
- GeckoDriver (for Firefox)
- EdgeDriver (for Microsoft Edge)
- IEDriverServer (for Internet Explorer)

## 🚀 Framework Setup

### 1. Clone/Download the Project
```bash
# Navigate to your workspace directory
cd C:\SauceDemo
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Verify Setup
```bash
mvn test -Dtest=Product_Sorting_Validation#Product_Sorting_Validation_Test
```

## 📦 Dependencies

### Core Dependencies
- **Selenium WebDriver 4.0.0-alpha-1**: Browser automation
- **TestNG 6.14.3**: Test framework and execution
- **ExtentReports 4.0.6**: HTML reporting with screenshots
- **Apache POI 5.2.3**: Excel data handling

### Additional Libraries
- **Jackson**: JSON processing
- **FreeMarker**: Template processing

## 🏗️ Project Structure

```
SauceDemo/
├── pom.xml                              # Maven configuration
├── drivers/                             # WebDriver executables
│   └── chromedriver.exe
├── src/
│   └── test/
│       └── java/
│           └── com.saucedemoautomation/
│               ├── Base/
│               │   └── Base.java        # Base test class with setup/teardown
│               ├── Pages/
│               │   ├── DemoSauce.java   # Page Object Model for SauceDemo
│               │   └── Loginfunction.java # Login page object
│               └── TestCases/
│                   ├── Shopping_Flow_with_Cart_Management.java
│                   └── Product_Sorting_Validation.java
├── resources/                           # Configuration files
│   ├── browser-config.properties        # Browser settings
│   ├── testdata-config.properties       # Test data and credentials
│   ├── Uidata.properties               # UI element locators
│   └── Datatables/
│       └── TestData.xlsx               # Test data spreadsheet
├── suitefiles/                          # TestNG suite configurations
│   └── SauceDemoSuite.xml
├── Reports/                             # Test execution reports
│   └── Screenshots/                    # Screenshot captures
└── target/                              # Maven build output
```

## ⚙️ Configuration

### Browser Configuration
Edit `resources/browser-config.properties`:
```properties
#Browser Settings
browser.baseURL=https://www.saucedemo.com/
browser.name=Chrome
TCName=SauceDemo
sheetname=SauceDemo
testdatafilepath=./resources/Datatables/TestData.xlsx
```

### Test Data Configuration
Edit `resources/testdata-config.properties`:
```properties
# SauceDemo configuration
saucedemo.url=https://www.saucedemo.com/
saucedemo.browser=Chrome
saucedemo.username=standard_user
saucedemo.password=secret_sauce
```

### Supported Browsers
- **Chrome** (default): Full support with headless mode
- **Firefox**: GeckoDriver required
- **Edge**: Microsoft Edge WebDriver required
- **Internet Explorer**: IEDriverServer required
- **Headless Chrome**: For CI/CD pipelines

### Environment Variables
- `browser.name`: Browser type (Chrome, Firefox, IE, Edge, headless)
- `browser.baseURL`: Application URL
- `saucedemo.username`: Login username
- `saucedemo.password`: Login password

## 🧪 Test Execution

### Execute Full Test Suite
```bash
mvn clean test
```
This runs all tests defined in `suitefiles/SauceDemoSuite.xml`

### Execute Individual Test Class
```bash
mvn test -Dtest=Product_Sorting_Validation
```

### Execute Specific Test Method
```bash
mvn test -Dtest=Product_Sorting_Validation#Product_Sorting_Validation_Test
```

### Execute with Custom Parameters
```bash
mvn test -Dtest=Shopping_Flow_with_Cart_Management -Dbrowser=Chrome
```

### TestNG Suite Execution
```bash
mvn test -DsuiteXmlFile=suitefiles/SauceDemoSuite.xml
```

### Parallel Execution
Edit `suitefiles/SauceDemoSuite.xml` to configure parallel execution:
```xml
<suite name="SauceDemo Test Suite" parallel="methods" thread-count="3">
```

## 📊 Reporting

### ExtentReports HTML Reports
- **Location**: `Reports/` directory
- **Format**: Interactive HTML reports with screenshots
- **Features**:
  - Test execution summary
  - Step-by-step test logs
  - Screenshot attachments
  - Pass/Fail status with color coding
  - Execution time tracking

### Screenshot Management
- **Location**: `Reports/Screenshots/`
- **Naming**: `TestResults{datetime}_{testname}.png`
- **Automatic Capture**: On test failures and key validations

### TestNG Reports
- **Location**: `test-output/`
- **Formats**: HTML, XML, and email reports
- **Integration**: Works alongside ExtentReports

## 🎯 Design Notes

### Framework Architecture Choices

#### **Page Object Model (POM)**
- **Choice**: Implemented POM pattern for maintainable and reusable code
- **Benefits**:
  - Separation of test logic from page elements
  - Easy maintenance when UI changes
  - Reusable page methods across tests
- **Trade-offs**: Initial setup overhead vs. long-term maintainability

#### **TestNG over JUnit**
- **Choice**: TestNG for advanced features and parallel execution
- **Benefits**:
  - Built-in parameterization
  - Flexible test configuration
  - Better reporting capabilities
  - Parallel test execution support
- **Trade-offs**: Learning curve vs. comprehensive features

#### **ExtentReports for Reporting**
- **Choice**: ExtentReports v4 for rich HTML reporting
- **Benefits**:
  - Interactive dashboards
  - Screenshot integration
  - Customizable themes
  - Historical trend analysis
- **Trade-offs**: Additional dependency vs. enhanced reporting

#### **Properties Files for Configuration**
- **Choice**: External properties files for environment-specific settings
- **Benefits**:
  - Environment-agnostic code
  - Easy configuration changes
  - No code modifications for different environments
- **Trade-offs**: File I/O operations vs. configuration flexibility

### Design Patterns Implemented

#### **Base Class Pattern**
- Common setup/teardown logic
- WebDriver initialization
- Reporting setup
- Utility methods

#### **Factory Pattern**
- Browser driver factory in Base class
- Supports multiple browser types
- Centralized driver management

#### **Data-Driven Testing**
- Excel integration for test data
- Properties files for configuration
- Parameterized test execution

### Trade-offs and Considerations

#### **Selenium WebDriver Version**
- **Version 4.0.0-alpha-1**: Early adoption for new features
- **Trade-off**: Potential stability issues vs. future-proofing

#### **Thread.sleep() Usage**
- **Used**: For explicit waits in some scenarios
- **Alternative**: WebDriverWait preferred for better reliability
- **Trade-off**: Simple implementation vs. robust synchronization

#### **Screenshot Strategy**
- **On-demand**: Captured during key validations and failures
- **Storage**: Local file system (not cloud storage)
- **Trade-off**: Local storage simplicity vs. scalability

#### **Browser Driver Management**
- **Manual**: Drivers stored in `/drivers` folder
- **Alternative**: WebDriverManager for automatic management
- **Trade-off**: Manual control vs. automation convenience

### Best Practices Implemented
- ✅ Page Object Model for UI interactions
- ✅ Data-driven testing with external data sources
- ✅ Comprehensive error handling and logging
- ✅ Screenshot capture for test evidence
- ✅ Cross-browser testing support
- ✅ Parallel test execution capability
- ✅ Detailed reporting with ExtentReports
- ✅ Configuration management via properties files

