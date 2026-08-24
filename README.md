# SauceDemo UI Automation Framework

Automated test suite for [SauceDemo](https://www.saucedemo.com) built with **Selenium WebDriver**, **Java**, **TestNG**, and the **Page Object Model (POM)** pattern.

---

## Prerequisites

* **Java JDK**: Version 17 or higher
* **Apache Maven**: Version 3.8+
* **Google Chrome**: Latest stable version (ChromeDriver is managed automatically by Selenium Manager)

---

## Project Structure

```text
├── src
│   ├── main/java/pages
│   │   ├── LoginPage.java
│   │   └── ProductsPage.java
│   └── test/java/tests
│       ├── BaseTest.java
│       ├── LoginTest.java
│       └── ProductsTest.java
├── .gitignore
├── pom.xml
├── README.md
└── testng.xml
```

## How to Run the Tests

### Option 1: Using IntelliJ IDEA

1. Locate `testng.xml` in the project root.
2. Right-click `testng.xml`.
3. Select Run '.../testng.xml'.

### Option 2: Using Maven Command Line

Run the entire suite defined in `testng.xml`:

```bash
mvn clean test
```

To specify the suite XML directly from the CLI:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```

## Test Reports

After running the tests via Maven or TestNG, view execution reports at:

* TestNG HTML Report: `test-output/index.html`
* Maven Surefire Report: `target/surefire-reports/index.html`
* Emailable Report: `test-output/emailable-report.html`
