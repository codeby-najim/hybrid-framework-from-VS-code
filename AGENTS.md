# AI Agent Guidelines for HybridAutomation

This document helps AI agents understand the HybridAutomation framework, a hybrid test automation solution combining TestNG and Cucumber for web application testing.

## Project Overview

**HybridAutomation** is a test automation framework that combines:
- **Selenium WebDriver 3.x** for browser automation
- **TestNG 7.4.0** for test execution and reporting
- **Cucumber 6.10.4** for BDD-style feature files and step definitions
- **Page Object Model** for maintainable UI test code
- **Configuration-driven** browser and environment management

The framework supports both direct TestNG tests and Cucumber-driven tests, providing flexibility in how tests are written and executed.

## Architecture & Key Patterns

### 1. Page Object Model (POM)
All UI interactions are encapsulated in page objects located in `src/main/java/com/framework/pages/`:
- Each page is a separate class (e.g., `LoginPage.java`, `HomePage.java`)
- Uses Selenium's `@FindBy` annotations with `PageFactory` for element initialization
- Methods represent user actions or verifications (e.g., `enterUsername()`, `isLoginSuccessful()`)
- **Rule**: Page objects should never contain assertions; assertions live in test classes or step definitions

### 2. Driver Management (Singleton Pattern)
`DriverManager.java` implements a static singleton pattern:
- **Always use** `DriverManager.getDriver()` to get WebDriver instance across tests
- **Never create** new WebDriver instances directly in tests
- Driver is initialized once per session with lazy initialization
- Browser type is read from `config.properties` (default: chrome)
- Remember to call `DriverManager.quitDriver()` in cleanup methods to properly release resources

### 3. Test Structure
Tests are organized in two ways:

#### TestNG Direct Tests (src/test/java/com/framework/tests/)
- Extend `BaseTest` class which provides setup/teardown
- Use `@Test` annotation with optional `priority` parameter for execution order
- Instantiate page objects in `@BeforeClass` method
- Example: `LoginTests.java`, `ProductTests.java`

#### Cucumber BDD Tests (src/test/resources/features/)
- Feature files define test scenarios in Gherkin language
- Step definitions in `src/test/java/com/framework/steps/` implement the "when-then" logic
- Step classes instantiate page objects and make assertions
- Hooks can be defined in step classes using `@Before` and `@After` from cucumber-java

### 4. Configuration Management
`ConfigReader.java` manages configuration properties:
- Reads from `src/main/resources/config.properties`
- Supports browser selection, URLs, timeouts, and credentials
- Access via: `ConfigReader.getProperty("propertyName")`
- **Note**: ConfigReader is initialized with a hardcoded path; ensure it's instantiated after Maven has processed resources

## Directory Structure & Conventions

```
src/main/java/com/framework/
├── base/                 # Base classes for test setup/teardown
│   └── BaseTest.java     # Provides @BeforeClass/@AfterClass with driver setup
├── pages/                # Page Object Model classes (one per page)
│   ├── LoginPage.java
│   ├── HomePage.java
│   ├── ProductPage.java
│   └── CheckoutPage.java
├── utils/                # Utility classes for reusable functionality
│   ├── DriverManager.java     # Singleton WebDriver management
│   ├── ConfigReader.java      # Configuration property reader
│   └── WaitUtils.java         # Wait strategies (explicit, implicit waits)
└── listeners/            # TestNG listeners for logging/reporting
    └── TestListener.java  # Logs test events

src/test/java/com/framework/
├── tests/                # TestNG test classes
│   ├── LoginTests.java
│   ├── HomePageTests.java
│   ├── ProductTests.java
│   └── CheckoutTests.java
└── steps/                # Cucumber step definitions
    ├── LoginSteps.java
    ├── ProductSteps.java
    └── CheckoutSteps.java

src/test/resources/features/  # Cucumber feature files (Gherkin syntax)
├── login.feature
├── products.feature
└── checkout.feature

src/main/resources/
├── config.properties     # Configuration for browser, URLs, timeouts
└── testng.xml           # TestNG suite configuration
```

## Build & Test Commands

```bash
# Clean and build the project
mvn clean install

# Run all TestNG tests
mvn test

# Run specific test class
mvn test -Dtest=LoginTests

# Run Cucumber tests
mvn test -Dcucumber.filter.tags="@tag_name"

# Run tests with specific browser (chrome/firefox)
mvn test -Dbrowser=firefox

# Run tests with custom configuration
mvn test -Dconfig=qa
```

**Important**: The project uses Java 8 target; ensure Java 8+ is installed and `JAVA_HOME` is set.

## How to Add New Tests

### Adding a New Page Object
1. Create a new class in `src/main/java/com/framework/pages/` (e.g., `CheckoutPage.java`)
2. Use `@FindBy` annotations with Page Factory for element location
3. Implement action methods (no assertions in page objects)
4. Constructor takes WebDriver and calls `PageFactory.initElements(driver, this)`

### Adding a TestNG Test
1. Create class in `src/test/java/com/framework/tests/` extending `BaseTest`
2. Instantiate page objects in `@BeforeClass`
3. Use `@Test` methods with descriptive names
4. Use assertions from `org.testng.Assert`

### Adding a Cucumber Test
1. Add scenario to feature file in `src/test/resources/features/`
2. Create or update step definitions in `src/test/java/com/framework/steps/`
3. Step methods use `@Given`, `@When`, `@Then` annotations with regex/string matchers

## Common Development Tasks

### Task: Wait for Element Visibility
Use `WaitUtils` for explicit waits (avoid hardcoded `Thread.sleep()`):
```java
WebElement element = WaitUtils.waitForElementVisibility(driver, locator, 10);
```

### Task: Switch Between Pages
Instantiate new page objects in tests as needed:
```java
HomePage homePage = new HomePage(driver);
ProductPage productPage = new ProductPage(driver);
```

### Task: Pass Test Data
Use Cucumber scenario outlines or TestNG data providers, or read from `config.properties`:
```java
String username = ConfigReader.getProperty("default.username");
```

### Task: Add Logging
Use `TestListener` to hook into test lifecycle events; extend with custom logging as needed.

## Configuration & Environment Setup

Edit `src/main/resources/config.properties`:
```properties
browser=chrome
base.url=http://yourapplicationurl.com
implicitWait=10
explicit.wait=15
```

For driver management, ensure WebDriver executables (chromedriver, geckodriver) are:
- In system PATH, or
- Placed in a known location and path configured in `DriverManager.java` or `BaseTest.java`

## Common Pitfalls & Solutions

| Pitfall | Cause | Solution |
|---------|-------|----------|
| `NullPointerException` on page object methods | Page object not initialized in `@BeforeClass` | Always instantiate: `loginPage = new LoginPage(driver)` after driver is ready |
| Tests fail intermittently on slow environments | Implicit waits insufficient | Use `WaitUtils.waitFor*()` for explicit waits on slow operations |
| Driver not properly closed | `DriverManager.quitDriver()` not called | Call in `@AfterClass` or use TestNG listeners to ensure cleanup |
| `StaleElementReferenceException` | Page elements cached before re-render | Re-find elements or refresh page object after major page changes |
| Configuration not loading | `config.properties` path incorrect | Verify path is `src/main/resources/config.properties` and relative to project root |
| Cucumber steps not found | Step annotations don't match feature file text | Ensure regex patterns in `@Given/@When/@Then` match feature file exactly |

## Testing Approach

- **Unit-level**: Direct TestNG tests for isolated page object functionality
- **Integration-level**: Cucumber scenarios for end-to-end user workflows
- **Cross-browser**: Set browser in `config.properties` or via `mvn test -Dbrowser=firefox`
- **Reporting**: TestNG generates HTML reports in `target/surefire-reports/`

## Relevant Documentation

- [README.md](README.md) - Project overview and structure
- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG User Guide](https://testng.org/doc/documentation-main.html)
- [Cucumber.io Documentation](https://cucumber.io/docs/cucumber/)
