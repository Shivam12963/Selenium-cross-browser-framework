# Cross-Browser Automation Testing Framework (Selenium Grid & TestNG)

A modular, object-oriented Java automation framework designed to execute parallel cross-browser regression test suites across Chrome, Firefox, and Edge using Selenium WebDriver, Selenium Grid, and TestNG.

## Key Highlights
- **Multi-Browser Parallel Execution:** Configured via `testng.xml` to run concurrent functional and regression suites across Google Chrome, Mozilla Firefox, and Microsoft Edge.
- **Page Object Model (POM) Architecture:** Cleanly separates UI element locators and page actions from test assertions for maintainable, reusable test scripts.
- **Structured QA Documentation:** Includes Software Requirement Specification (SRS), Test Plan, and 30+ functional and cross-browser test cases.

## Tech Stack
- **Language:** Java 17
- **Automation & Test Runner:** Selenium WebDriver 4, Selenium Grid, TestNG
- **Build Tool:** Apache Maven (`pom.xml`)

## Project Structure
```text
selenium-cross-browser-framework/
├── src/
│   ├── main/java/com/shivam/framework/
│   │   ├── base/
│   │   │   └── DriverFactory.java       # Thread-safe WebDriver & Selenium Grid initialization
│   │   └── pages/
│   │       └── LoginPage.java           # Page Object Model (POM) class for authentication flows
│   └── test/java/com/shivam/framework/tests/
│       └── CrossBrowserLoginTest.java   # Parameterized TestNG functional & UI regression suite
├── docs/
│   ├── SRS_Document.md                  # Software Requirement Specification
│   └── Test_Plan_And_Cases.md           # Test Plan & 30+ functional/cross-browser test cases
├── pom.xml                              # Maven dependencies (Selenium, TestNG, WebDriverManager)
├── testng.xml                           # Parallel cross-browser suite configuration
└── README.md                            # Project documentation
```

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Shivam12963/selenium-cross-browser-framework.git
   cd selenium-cross-browser-framework
   ```
2. Execute the parallel TestNG suite via Maven:
   ```bash
   mvn clean test -DsuiteXmlFile=testng.xml
   ```
