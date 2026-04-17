# Precision UI BDD Automation Framework

Hybrid test automation framework using Java, Selenium, Cucumber, TestNG, and Maven — built on the Page Object Model (POM) pattern with BDD-style test scenarios targeting [Target.com](https://www.target.com).

**GitHub Repository:** [https://github.com/haritha-1107/Selenium_Automation_Framework](https://github.com/haritha-1107/Selenium_Automation_Framework)


## Tech Stack

|Tool|Purpose|
|-|-|
|Java 11|Core programming language|
|Selenium WebDriver|Browser automation|
|Cucumber|BDD / Gherkin test scenarios|
|TestNG|Test execution and assertions|
|WebDriverManager|Automatic Driver setup|
|ExtentReports|HTML execution reports|
|Log4j2|Execution logging|
|Jackson|JSON test data parsing|
|Maven|Build and dependency management|



## Prerequisites

Ensure the following are installed before running the framework:

* **Java JDK 11+** — [Download here](https://www.oracle.com/java/technologies/downloads/)
* **Apache Maven 3.6+** — [Download here](https://maven.apache.org/download.cgi)
* **Google Chrome (latest)**
* **Microsoft Edge**
* **IntelliJ IDEA** (recommended) or Eclipse

Verify your installation:

```bash
java -version
mvn -version
```



## Project Structure

```
BDD\_Framework/
├── pom.xml                        # Maven build configuration and dependencies
├── .gitignore
├── README.md
├── docs/
│   └── architecture-diagram.png  # Framework architecture diagram
└── src/
    └── test/
        ├── java/
        │   ├── base/              # BaseTest — WebDriver init, setup, teardown
        │   ├── browser/           # BrowserFactory interface, ChromeBrowser, EdgeBrowser
        │   ├── pages/             # HomePage, SearchResultsPage, ProductPage, CartPage
        │   ├── runner/            # TestRunner — Cucumber + TestNG entry point
        │   ├── stepdefinitions/   # SearchSteps, CartSteps, Hooks
        │   └── utils/             # ConfigReader, JsonDataReader, WaitUtil,
        │                          # ScreenshotUtil, ExtentReportManager
        └── resources/
            ├── features/          # shopping.feature — Gherkin test scenarios
            ├── config.properties  # Browser and driver configuration
            ├── test-data.json     # Externalized test data
            └── log4j2.xml         # Logging configuration
```


## Configuration

### 1. Browser setup

Open `src/test/resources/config.properties` and set your preferred browser:

```properties
# Options: chrome | edge
browser=chrome
```

### 2. Test data

All test inputs and expected values are maintained in `src/test/resources/test-data.json`.
No changes are needed for a standard run. Update values here if the target product or URL changes.



### 3.How to Run

### Option 1 — Maven (recommended)

Open a terminal at the project root and run:

```bash
mvn clean test
```

This will clean previous builds, compile the project, execute all scenarios, and generate reports.

### Option 2 — IntelliJ IDEA

1. Open the project in IntelliJ IDEA
2. Navigate to `src/test/java/runner/TestRunner.java`
3. Right-click the file → **Run 'TestRunner'**



## Reports

Reports are generated automatically after each test run:

|Report|Location|Description|
|-|-|-|
|Extent HTML|`target/extent-reports/extent-report.html`|Detailed visual report with screenshots on failure|
|Cucumber HTML|`target/cucumber-reports.html`|BDD step-by-step execution report|
|Surefire XML|`target/surefire-reports/`|Raw XML results for CI integration|

&#x20;Open `target/extent-reports/extent-report.html` in any browser to view the full execution dashboard.

### Architecture

![Framework Architecture](docs/architecture-diagram.png)

---
