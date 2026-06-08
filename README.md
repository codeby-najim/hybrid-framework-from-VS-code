# Ashley Furniture - Hybrid Test Automation Framework

**Enterprise-Grade UI Test Automation for https://www.ashleyfurniture.com/**

## 📋 Project Overview

This is a **production-ready hybrid test automation framework** combining **Selenium WebDriver 3.x**, **TestNG 7.4**, and **Cucumber 6.10.4** for comprehensive UI testing of the Ashley Furniture e-commerce website.

### Key Features
✅ **No Login Required** - Pure UI-based testing (guest checkout only)  
✅ **Page Object Model** - Maintainable, reusable test code  
✅ **BDD & Unit Tests** - Both Cucumber scenarios and TestNG classes  
✅ **Enterprise Configuration** - Multi-environment support (prod, QA, staging)  
✅ **CI/CD Ready** - Parallel execution, reporting, screenshot capture  
✅ **10+ Test Scenarios** - Comprehensive coverage of real-world flows  

## 📁 Project Structure

```
HybridAutomation/
├── src/
│   ├── main/
│   │   ├── java/com/framework/
│   │   │   ├── base/
│   │   │   │   └── BaseTest.java                 # Test setup/teardown
│   │   │   ├── pages/                            # Page Object Models
│   │   │   │   ├── AshleyHomePage.java
│   │   │   │   ├── ProductListPage.java
│   │   │   │   ├── ProductDetailsPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── CheckoutPage.java
│   │   │   │   ├── WishlistPage.java
│   │   │   │   └── SearchResultsPage.java
│   │   │   ├── utils/
│   │   │   │   ├── DriverManager.java            # Singleton WebDriver
│   │   │   │   ├── ConfigReader.java             # Configuration
│   │   │   │   └── WaitUtils.java                # Wait strategies
│   │   │   └── listeners/
│   │   │       └── TestListener.java             # Test lifecycle
│   │   └── resources/
│   │       ├── config.properties                 # Environment config
│   │       └── testng.xml                        # Suite configuration
│   └── test/
│       ├── java/com/framework/
│       │   ├── steps/                            # Cucumber steps
│       │   │   ├── HomepageSteps.java
│       │   │   ├── SearchAndFilterSteps.java
│       │   │   ├── CartSteps.java
│       │   │   ├── CheckoutSteps.java
│       │   │   └── LoginSteps.java
│       │   └── tests/                            # TestNG tests
│       │       ├── HomepageTests.java
│       │       ├── ProductSearchTests.java
│       │       └── CheckoutTests.java
│       └── resources/features/                   # Cucumber scenarios
│           ├── homepage.feature
│           ├── search_and_filter.feature
│           ├── cart.feature
│           ├── checkout.feature
│           ├── products.feature
│           └── support_and_service.feature
├── pom.xml                                       # Maven dependencies
├── AGENTS.md                                     # AI agent guidelines
└── README.md
```

## 🧪 Test Coverage (10+ Real-World Scenarios)

| # | Test Scenario | Type | Tags |
|----|---------------|------|------|
| 1 | Homepage Navigation & Categories | UI | @smoke, @homepage |
| 2 | Product Search & Filtering | Functional | @search, @filter |
| 3 | Product Details & Wishlist | Functional | @product, @wishlist |
| 4 | Shopping Cart Operations | Critical | @cart, @functional |
| 5 | Guest Checkout Process | Critical | @checkout, @functional |
| 6 | Coupon Code Application | Functional | @cart, @functional |
| 7 | Shipping Method Selection | Functional | @checkout |
| 8 | Payment Processing | Critical | @checkout |
| 9 | Customer Support Access | Functional | @support |
| 10 | Form Validations & Errors | Negative | @validation |
| 11 | Inventory & Stock Management | Functional | @cart |
| 12 | Bundle Deal Detection | Functional | @cart |

## 🚀 Getting Started

### Prerequisites
- **Java** 8 or higher
- **Maven** 3.6+
- **Chrome/Firefox** browser installed
- **Git** for version control

### Installation

```bash
# 1. Clone the repository
git clone <repository-url>
cd HybridAutomation

# 2. Install dependencies
mvn clean install

# 3. Configure environment
edit src/main/resources/config.properties

# 4. Run tests
mvn test
```

## 📊 Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=HomepageTests
```

### Run by Test Tags (Cucumber)
```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@critical"
```

### Run Tests in Parallel
```bash
mvn test -DparallelRuns=5
```

### Run with Specific Browser
```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=chrome
```

### Run Against Different Environments
```bash
mvn test -Denvironment=qa
mvn test -Denvironment=staging
mvn test -Denvironment=production
```

### Generate HTML Report
```bash
mvn verify
# Report: target/surefire-reports/index.html
```

## ⚙️ Configuration

Edit `src/main/resources/config.properties`:

```properties
# Environment
url=https://www.ashleyfurniture.com/
environment=production

# Browser
browser=chrome
headless=false
window.size=1920,1080

# Waits
implicit.wait=10
explicit.wait=15
page.load.timeout=30

# Test Data
guest.first.name=John
guest.last.name=Doe
guest.email=guest@example.com
coupon.code.valid=SUMMER20

# Reporting
screenshot.on.failure=true
report.folder=test-results
```

## 🏗️ Architecture Patterns

### Page Object Model (POM)
```java
public class AshleyHomePage {
    @FindBy(xpath = "//input[@placeholder='Search']")
    private WebElement searchBox;
    
    public void searchProduct(String productName) {
        searchBox.sendKeys(productName);
        // User action, no assertions
    }
}
```

### Singleton Driver Management
```java
WebDriver driver = DriverManager.getDriver();
// Use driver...
DriverManager.quitDriver(); // Cleanup
```

### Explicit Waits
```java
WebElement element = WaitUtils.waitForElementVisibility(driver, locator, 10);
```

## 💡 Best Practices

✅ **DO:**
- Use Page Object Model for all interactions
- Implement explicit waits for dynamic elements
- Organize tests with meaningful tags
- Take screenshots on failures
- Use ConfigReader for all test data
- Clean up resources in @AfterClass

❌ **DON'T:**
- Hard-code URLs or test data
- Use Thread.sleep() instead of waits
- Add assertions in page objects
- Create WebDriver instances directly
- Leave resources uncleaned

## 📝 Adding New Tests

### 1. Create Feature File
```gherkin
@regression @functional
Feature: Feature Description
  Scenario: Test scenario
    Given user is on homepage
    When user clicks button
    Then result should appear
```

### 2. Create Step Definitions
```java
public class MySteps {
    @Given("user is on homepage")
    public void user_on_homepage() {
        homePage.navigateToHomePage();
    }
}
```

### 3. Create Page Object
```java
public class MyPage {
    public void navigateToHomePage() {
        driver.get(BASE_URL);
    }
}
```

## 🔧 Troubleshooting

| Issue | Solution |
|-------|----------|
| `NoSuchElementException` | Update @FindBy locator or increase wait time |
| `StaleElementReferenceException` | Re-find element or refresh page object |
| `NullPointerException` | Initialize page object: `new PageName(driver)` |
| Tests timing out | Increase timeout in config.properties |
| Driver not closing | Ensure `DriverManager.quitDriver()` called |

## 📚 Technology Stack

| Technology | Version | Purpose |
|-----------|---------|----------|
| Selenium | 3.141.59 | Browser automation |
| TestNG | 7.4.0 | Test execution |
| Cucumber | 6.10.4 | BDD scenarios |
| Java | 1.8 | Programming |
| Maven | 3.8.1 | Build tool |

## 🔗 Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [Cucumber.io](https://cucumber.io/docs/cucumber/)
- [Page Object Model](https://www.sauceleabs.com/resources/articles/best-practices-for-test-automation)

## 📞 Support

For issues or questions, contact the QA automation team.

## 📄 License

This project is proprietary to Ashley Furniture Test Automation Team.