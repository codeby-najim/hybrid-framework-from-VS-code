# Hybrid QA Framework

## Overview
The Hybrid QA Framework is designed to facilitate automated testing of web applications using TestNG and Cucumber. This framework supports UI-based testing and provides a structured approach to writing and executing test cases.

## Project Structure
The project is organized as follows:

```
HybridAutomation
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── framework
│   │   │           ├── base
│   │   │           │   └── BaseTest.java
│   │   │           ├── pages
│   │   │           │   ├── LoginPage.java
│   │   │           │   ├── HomePage.java
│   │   │           │   ├── ProductPage.java
│   │   │           │   └── CheckoutPage.java
│   │   │           ├── utils
│   │   │           │   ├── DriverManager.java
│   │   │           │   ├── ConfigReader.java
│   │   │           │   └── WaitUtils.java
│   │   │           └── listeners
│   │   │               └── TestListener.java
│   │   └── resources
│   │       ├── config.properties
│   │       └── testng.xml
│   └── test
│       ├── java
│       │   └── com
│       │       └── framework
│       │           ├── tests
│       │           │   ├── LoginTests.java
│       │           │   ├── HomePageTests.java
│       │           │   ├── ProductTests.java
│       │           │   └── CheckoutTests.java
│       │           └── steps
│       │               ├── LoginSteps.java
│       │               ├── ProductSteps.java
│       │               └── CheckoutSteps.java
│       └── resources
│           └── features
│               ├── login.feature
│               ├── products.feature
│               └── checkout.feature
├── pom.xml
└── README.md
```

## Setup Instructions
1. **Clone the Repository**: Clone the project repository to your local machine.
2. **Install Dependencies**: Navigate to the project directory and run `mvn install` to download the necessary dependencies specified in the `pom.xml` file.
3. **Configure Properties**: Update the `src/main/resources/config.properties` file with your desired browser type and application URL.
4. **Run Tests**: You can execute the tests using the command line with the following command:
   ```
   mvn test
   ```

## Test Cases
The framework includes at least 10 UI-based test cases covering various functionalities:
- Login functionality
- Home page navigation
- Product selection and addition to cart
- Checkout process

## Usage Guidelines
- Test cases are organized into separate classes for better maintainability.
- Cucumber feature files define the scenarios and steps for each functionality.
- TestNG is used for managing test execution and reporting.

## Contribution
Feel free to contribute to the project by submitting issues or pull requests. Your feedback and suggestions are welcome!