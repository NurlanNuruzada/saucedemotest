# 🧪 Saucedemo Test Suite

A comprehensive Selenium WebDriver test suite for testing the Saucedemo e-commerce application. This project includes automated testing for login, shopping cart, checkout, and end-to-end order flow functionality.

## 📋 Table of Contents

- [Features](#features)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [Test Classes](#test-classes)
- [Configuration](#configuration)
- [Troubleshooting](#troubleshooting)

## ✨ Features

- **Automated Test Execution** - Run all tests with a single command
- **Comprehensive Reporting** - Automatic generation of detailed test reports
- **Parallel Test Execution** - Tests run concurrently for faster execution
- **Refactored Code** - Clean, maintainable code with reusable utilities
- **Cross-browser Support** - Chrome WebDriver with automatic driver management
- **Error Handling** - Robust error handling and retry mechanisms

## 🔧 Prerequisites

- **Java 17+** - Required for running the tests
- **Maven 3.6+** - For dependency management and build automation
- **Chrome Browser** - WebDriverManager will automatically download the appropriate ChromeDriver
- **Internet Connection** - Required for accessing saucedemo.com and downloading dependencies

## 📁 Project Structure

```
saucedemo-tests/
├── README.md                                 # This file
├── pom.xml                                   # Maven configuration
├── run-tests.sh                             # Automated test runner script
└── src/test/java/saucedemo/
    ├── base/
    │   └── BaseTest.java                    # Base test class with common functionality
    ├── common/
    │   ├── TestConstants.java               # Centralized test constants
    │   ├── TestUtils.java                   # Reusable test utility methods
    │   └── TestResultGenerator.java         # Automatic test report generator
    ├── login/
    │   └── LoginTest.java                   # Login functionality tests
    ├── cart/
    │   └── CartTest.java                    # Shopping cart tests
    ├── checkout/
    │   └── CheckoutTest.java                # Checkout process tests
    ├── e2e/
    │   └── E2EOrderFlowTest.java            # End-to-end order flow tests
    └── resources/
        └── test-results/                    # 📊 Generated test reports
            └── test-report_*.txt            # Timestamped test reports
```

## 🚀 Getting Started

### 1. Clone or Download the Project
```bash
# If using git
git clone <repository-url>
cd saucedemo-tests

# Or simply download and extract the project files
```

### 2. Verify Prerequisites
```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

### 3. Make Script Executable (Linux/Mac)
```bash
chmod +x run-tests.sh
```

## 🧪 Running Tests

### Option 1: Automated Test Runner (Recommended)
```bash
./run-tests.sh
```
This script will:
- Clean and compile the project
- Run all tests
- Generate comprehensive reports
- Display results summary

### Option 2: Maven Commands
```bash
# Run all tests
mvn test

# Clean and run tests
mvn clean test

# Run specific test class
mvn test -Dtest=LoginTest

# Run tests in parallel
mvn test -Dparallel=true
```

### Option 3: IDE Integration
- Import the project into your preferred IDE (IntelliJ IDEA, Eclipse, VS Code)
- Run individual test classes or methods directly from the IDE
- Reports will still be generated automatically

## 📊 Test Reports

### Automatic Report Generation
- Reports are automatically generated after each test run
- Located in: `src/test/resources/test-results/`
- Format: `test-report_YYYY-MM-DD_HH-mm-ss.txt`

### Report Contents
Each report includes:
- **Test Summary** - Total tests, passed, failed, success rate
- **Execution Time** - Total and average duration
- **Detailed Results** - Individual test class results
- **Timestamp** - When the tests were executed

### Sample Report
```
================================================================================
                    SAUCEDEMO TEST EXECUTION REPORT
================================================================================
Execution Date: 2025-09-08 03:09:01
Report Generated: 2025-09-08_03-09-01
================================================================================

TEST SUMMARY
----------------------------------------
Total Tests: 5
Passed: 5 ✅
Failed: 0 ❌
Errors: 0 ⚠️
Skipped: 0 ⏭️
Success Rate: 100.0%
Total Duration: 25.26s
Average Duration: 6.32s per class

DETAILED TEST RESULTS
----------------------------------------
saucedemo.login.LoginTest      | PASS ✅ | 2 tests | 5.87s
saucedemo.checkout.CheckoutTest | PASS ✅ | 1 tests | 6.56s
saucedemo.e2e.E2EOrderFlowTest | PASS ✅ | 1 tests | 6.89s
saucedemo.cart.CartTest        | PASS ✅ | 1 tests | 5.94s
```

## 🧪 Test Classes

### 1. LoginTest
- **Purpose**: Tests user authentication functionality
- **Tests**: 1 test method
- **Coverage**: Valid login with standard user credentials

### 2. CartTest
- **Purpose**: Tests shopping cart operations
- **Tests**: 1 test method
- **Coverage**: Add products to cart, remove products, verify cart contents

### 3. CheckoutTest
- **Purpose**: Tests checkout process validation
- **Tests**: 2 test methods
- **Coverage**: 
  - Empty form validation (error handling)
  - Successful checkout with valid information

### 4. E2EOrderFlowTest
- **Purpose**: Tests complete end-to-end order flow
- **Tests**: 1 test method
- **Coverage**: Login → Add products → Cart → Checkout → Complete order

## ⚙️ Configuration

### Browser Configuration
- **Default Browser**: Chrome
- **Headless Mode**: Available via system property
  ```bash
  mvn test -Dheadless=true
  ```

### Test Data
All test data is centralized in `TestConstants.java`:
- Username: `standard_user`
- Password: `secret_sauce`
- Test products: Backpack, Bike Light
- Test user info: Nurlan Nur, AZ1000

### Parallel Execution
Tests run in parallel by default for faster execution. This can be disabled by modifying the Maven Surefire plugin configuration.

## 🔍 Troubleshooting

### Common Issues

#### 1. ChromeDriver Issues
```
WARNING: Unable to find CDP implementation matching 139
```
**Solution**: This is a warning, not an error. The tests will still run successfully. WebDriverManager handles driver compatibility automatically.

#### 2. Compilation Errors
```
[ERROR] COMPILATION ERROR
```
**Solution**: 
- Ensure Java 17+ is installed
- Run `mvn clean compile test-compile`
- Check for missing dependencies

#### 3. Test Failures
```
Tests run: 5, Failures: 1, Errors: 0
```
**Solution**:
- Check internet connection (tests require access to saucedemo.com)
- Verify Chrome browser is installed
- Check test reports for detailed error information

#### 4. Permission Denied (Linux/Mac)
```
bash: ./run-tests.sh: Permission denied
```
**Solution**:
```bash
chmod +x run-tests.sh
```

### Debug Mode
Run tests with debug output:
```bash
mvn test -X
```

### Clean Build
If you encounter issues, try a clean build:
```bash
mvn clean test
```

## 📝 About the Target Folder

The `target/` folder contains Maven build artifacts and is **automatically managed** by Maven:

- **Purpose**: Stores compiled classes, test results, and build outputs
- **Should you delete it?**: No, it's automatically regenerated
- **When it's created**: During `mvn compile`, `mvn test`, or `mvn package`
- **When it's cleaned**: During `mvn clean` or `./run-tests.sh`

**Important**: The `target/` folder is essential for Maven builds and should not be manually deleted or modified.

## 🤝 Contributing

1. Follow the existing code structure and naming conventions
2. Add new test methods to appropriate test classes
3. Update `TestConstants.java` for new test data
4. Ensure all tests pass before submitting changes
5. Update this README if adding new features

## 📄 License

This project is for educational and testing purposes. The Saucedemo application is used for testing Selenium WebDriver functionality.

---

**Happy Testing! 🎉**

For questions or issues, please check the troubleshooting section or review the generated test reports for detailed error information.
