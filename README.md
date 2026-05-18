# OrangeHRM Selenium Java Automation Framework

A Selenium-based test automation framework for the [OrangeHRM](https://opensource-demo.orangehrmlive.com) demo application, built with Java, TestNG, and the Page Object Model pattern.

---

## Tech Stack

| Tool / Library        | Version  | Purpose                          |
|-----------------------|----------|----------------------------------|
| Java                  | 25       | Programming language             |
| Selenium WebDriver    | 4.20.0   | Browser automation               |
| WebDriverManager      | 5.8.0    | Automatic ChromeDriver management|
| TestNG                | 7.10.2   | Test framework & reporting       |
| Apache POI            | 5.2.5    | Excel test data reading          |
| Apache Commons IO     | 2.15.1   | File utilities (screenshots)     |
| Maven                 | 3.x      | Build tool & dependency manager  |

---

## Project Structure

```
OrangeHRM-Selenium Java/
├── src/
│   ├── main/
│   │   └── resources/
│   │       └── config.properties        # Browser, URL, headless settings
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java        # WebDriver setup, teardown, screenshot util
│       │   ├── pages/
│       │   │   └── LoginPage.java       # Page Object for the login page
│       │   ├── tests/
│       │   │   └── LoginTest.java       # Data-driven login test cases
│       │   └── utils/
│       │       └── ExcelUtils.java      # Apache POI helper for .xlsx files
│       └── resources/
│           └── testdata.xlsx            # Test credentials for all scenarios
├── testng.xml                           # TestNG suite configuration
└── pom.xml                              # Maven project descriptor
```

---

## Configuration

Edit [src/main/resources/config.properties](src/main/resources/config.properties) to change runtime settings:

```properties
browser=chrome
base.url=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
headless=true
```

| Property    | Description                                        |
|-------------|----------------------------------------------------|
| `browser`   | Browser to use (currently supports `chrome`)       |
| `base.url`  | Application URL the driver navigates to on startup |
| `headless`  | Set `true` to run Chrome without a visible window  |

---

## Test Cases

All tests are in [LoginTest.java](src/test/java/tests/LoginTest.java) and are data-driven from [testdata.xlsx](src/test/resources/testdata.xlsx).

| Priority | Test Method             | Scenario                          | Expected Result               |
|----------|-------------------------|-----------------------------------|-------------------------------|
| 1        | `testValidLogin`        | Valid username and password        | Dashboard is visible          |
| 2        | `testInvalidPassword`   | Valid username, wrong password     | Error message displayed       |
| 3        | `testEmptyCredentials`  | Both fields empty                  | Required field error shown    |
| 4        | `testInvalidUsername`   | Wrong username, valid password     | Error message displayed       |
| 5        | `testInvalidCredentials`| Both username and password invalid | Error message displayed       |
| 6        | `testSQLInjection`      | SQL injection string as credentials| Error message displayed (login blocked) |

Each test captures a timestamped screenshot labeled `PASS` or `FAIL`.

---

## Framework Design

### Page Object Model

[LoginPage.java](src/test/java/pages/LoginPage.java) encapsulates all locators and interactions for the OrangeHRM login page, keeping test logic and UI details separate.

### Base Test

[BaseTest.java](src/test/java/base/BaseTest.java) handles:
- Loading `config.properties`
- Launching and configuring ChromeDriver via WebDriverManager
- Setting implicit waits (10 seconds)
- Quitting the driver after each test
- Capturing screenshots to `screenshots/` with timestamp-based filenames

### Data-Driven Testing

[ExcelUtils.java](src/test/java/utils/ExcelUtils.java) reads from the `.xlsx` file using Apache POI. Each test retrieves its credentials by row index from `Sheet1`.

---

## How to Run

### Prerequisites

- Java 25 installed and `JAVA_HOME` set
- Maven installed (`mvn -version` should work)
- Google Chrome installed (ChromeDriver is managed automatically)

### Run all tests via Maven

```bash
mvn test
```

### Run using TestNG XML directly

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run in headed (visible browser) mode

Set `headless=false` in `config.properties`, then run normally.

---

## Test Reports

After execution, reports are generated in:

```
target/surefire-reports/
├── index.html              # Human-readable HTML summary
├── testng-results.xml      # TestNG XML results
└── TEST-TestSuite.xml      # JUnit-compatible XML
```

Screenshots are saved to the `screenshots/` folder at the project root, named in the format:

```
<TestCaseType>_<PASS|FAIL>_<timestamp>.png
```

---

## Key Design Decisions

- **WebDriverManager** eliminates manual ChromeDriver version management.
- **Explicit waits** (`WebDriverWait`) are used in page methods for reliable element interaction; implicit waits are set as a baseline in `BaseTest`.
- **External config** (`config.properties`) keeps environment-specific values out of test code.
- **Excel-driven data** allows adding new test scenarios without changing Java code.
