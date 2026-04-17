# 🛒 E-Commerce Selenium Automation Framework

[![Selenium CI](https://github.com/your-username/ecommerce-automation-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/your-username/ecommerce-automation-framework/actions/workflows/ci.yml)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.21-green.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10-red.svg)](https://testng.org/)
[![Allure](https://img.shields.io/badge/Allure-2.27-yellow.svg)](https://docs.qameta.io/allure/)

A production-grade Selenium automation framework built on **Java 17 + Selenium 4 + TestNG** with the Page Object Model, parallel cross-browser execution, Allure reporting, and GitHub Actions CI/CD. Demonstrates senior-level QA engineering: thread-safe design, retry policies, failure artifacts, and a full CI pipeline that publishes historical reports to GitHub Pages.

**Test target:** [saucedemo.com](https://www.saucedemo.com) — a public Sauce Labs demo site.

---

## 📋 Table of Contents

- [Key Features](#-key-features)
- [Architecture](#-architecture)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Running Tests](#-running-tests)
- [Reports](#-reports)
- [CI/CD Pipeline](#-cicd-pipeline)
- [Design Decisions](#-design-decisions)

---

## 🌟 Key Features

| Capability | Implementation |
|---|---|
| **Page Object Model** | Fluent-style page classes extending `BasePage` |
| **Parallel Execution** | `ThreadLocal` WebDriver + TestNG `parallel="methods"` |
| **Cross-Browser** | Chrome, Edge, Firefox — local or Selenium Grid |
| **Explicit Waits** | Centralized `WaitUtils` — no `Thread.sleep()` anywhere |
| **Retry Mechanism** | `IRetryAnalyzer` auto-applied via `IAnnotationTransformer` |
| **Screenshot on Failure** | File artifact + Allure attachment + page source |
| **Allure Reporting** | `@Epic`, `@Feature`, `@Story`, `@Severity`, `@Step` |
| **Environment Configs** | Owner library — `qa` / `ci` / override via `-D` |
| **Logging** | Log4j2 with thread-aware patterns & rolling files |
| **CI/CD** | GitHub Actions matrix build + Pages report publishing |

---

## 🏗 Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      Test Classes (TestNG)                  │
│          LoginTests │ AddToCartTests │ CheckoutTests        │
└──────────────────────────────┬──────────────────────────────┘
                               │ extends
                               ▼
                         ┌───────────┐
                         │ BaseTest  │  @BeforeMethod / @AfterMethod
                         └─────┬─────┘
                               │ creates driver via
                               ▼
┌─────────────────────────────────────────────────────────────┐
│                    Page Object Layer                        │
│   LoginPage → ProductsPage → CartPage → CheckoutPages       │
└──────────────────────────────┬──────────────────────────────┘
                               │ extends
                               ▼
                         ┌───────────┐
                         │ BasePage  │  click / type / waits
                         └─────┬─────┘
                               │ uses
                               ▼
┌─────────────────────────────────────────────────────────────┐
│                    Infrastructure Layer                     │
│  DriverFactory │ DriverManager │ WaitUtils │ ConfigManager  │
│  (ThreadLocal WebDriver — critical for parallel safety)     │
└─────────────────────────────────────────────────────────────┘
                               │
                               ▼
┌─────────────────────────────────────────────────────────────┐
│             Listeners → Allure → Reports                    │
│  TestListener (screenshots) │ RetryAnalyzer (flaky retries) │
└─────────────────────────────────────────────────────────────┘
```

---

## 🧰 Tech Stack

| Layer | Tool | Version |
|---|---|---|
| Language | Java | 17 |
| Automation | Selenium WebDriver | 4.21 |
| Runner | TestNG | 7.10 |
| Build | Maven | 3.9+ |
| Reporting | Allure | 2.27 |
| Logging | Log4j2 | 2.23 |
| Driver Management | WebDriverManager | 5.9 |
| Config | Owner | 1.0.12 |
| Data | Jackson | 2.17 |
| CI/CD | GitHub Actions | — |

---

## 📁 Project Structure

```
ecommerce-automation-framework/
├── .github/workflows/
│   └── ci.yml                          # GitHub Actions pipeline
├── src/
│   ├── main/java/com/ecommerce/
│   │   ├── base/
│   │   │   ├── BasePage.java           # Common page actions
│   │   │   └── BaseTest.java           # Driver lifecycle
│   │   ├── config/
│   │   │   ├── FrameworkConfig.java    # Owner interface
│   │   │   └── ConfigManager.java      # Singleton accessor
│   │   ├── driver/
│   │   │   ├── DriverFactory.java      # Chrome/Edge/Firefox/Grid
│   │   │   └── DriverManager.java      # ThreadLocal storage
│   │   ├── enums/
│   │   │   └── BrowserType.java
│   │   ├── listeners/
│   │   │   ├── RetryAnalyzer.java      # IRetryAnalyzer
│   │   │   ├── RetryListener.java      # Auto-applies retry
│   │   │   └── TestListener.java       # Screenshots + logs
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutInfoPage.java
│   │   │   ├── CheckoutOverviewPage.java
│   │   │   └── CheckoutCompletePage.java
│   │   └── utils/
│   │       ├── WaitUtils.java          # Explicit waits
│   │       ├── ScreenshotUtils.java
│   │       ├── JsonDataReader.java
│   │       └── TestDataProvider.java
│   └── test/
│       ├── java/com/ecommerce/tests/
│       │   ├── LoginTests.java
│       │   ├── AddToCartTests.java
│       │   └── CheckoutTests.java
│       └── resources/
│           ├── suites/
│           │   ├── testng.xml          # Full cross-browser
│           │   ├── smoke.xml
│           │   └── regression.xml
│           ├── testdata/
│           │   ├── users.json
│           │   └── checkout-data.json
│           ├── config.properties
│           ├── config-qa.properties
│           ├── config-ci.properties
│           ├── log4j2.xml
│           └── allure.properties
├── pom.xml
├── .gitignore
└── README.md
```

---

## 🔧 Prerequisites

- **Java 17+** — `java -version`
- **Maven 3.9+** — `mvn -version`
- **Google Chrome** and/or **Microsoft Edge** installed locally
- **Allure CLI** (optional, for local report viewing) — `brew install allure` or `scoop install allure`

WebDriverManager handles driver binaries automatically — no manual chromedriver downloads needed.

---

## 🚀 Running Tests

### Default run (full cross-browser suite)
```bash
mvn clean test
```

### Smoke tests only
```bash
mvn clean test -Psmoke
```

### Regression
```bash
mvn clean test -Pregression
```

### Single browser
```bash
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=edge
```

### Headless mode
```bash
mvn clean test -Dheadless=true
```

### CI environment profile
```bash
mvn clean test -Denv=ci -Dheadless=true
```

### Against Selenium Grid
```bash
mvn clean test -Dremote.execution=true -Dgrid.url=http://localhost:4444/wd/hub
```

### Custom TestNG suite file
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/suites/smoke.xml
```

---

## 📊 Reports

### Generate & view Allure locally
```bash
# After running tests:
mvn allure:serve       # Opens in browser automatically
# or
mvn allure:report      # Generates static HTML in target/site/allure-maven-plugin
```

### What gets captured on failure
- **Screenshot** → `target/screenshots/` + attached to Allure
- **Page source (HTML)** → Allure attachment
- **Current URL** → Allure attachment
- **Stack trace** → Allure + Surefire XML
- **Log file** → `target/logs/automation.log`

---

## 🔄 CI/CD Pipeline

The GitHub Actions workflow (`.github/workflows/ci.yml`) runs on:
- Every push to `main` / `develop`
- Every PR to `main`
- Nightly at **02:00 UTC** (regression suite)
- Manual dispatch with suite/browser inputs

**Pipeline stages:**
1. **Matrix build** — Chrome + Edge run in parallel
2. **Artifact upload** — Allure results, screenshots, logs, Surefire reports
3. **Merge results** — combines artifacts from all matrix jobs
4. **Report generation** — `simple-elf/allure-report-action` with historical trend
5. **GitHub Pages deploy** — publishes report to `gh-pages` branch (main branch only)

**To enable Pages:** In repo Settings → Pages → Source → `gh-pages` branch, `/` root.

---

## 💡 Design Decisions

### Why ThreadLocal WebDriver?
TestNG's `parallel="methods"` spawns multiple threads. A shared `static WebDriver` would be overwritten by concurrent `@BeforeMethod` calls. `ThreadLocal<WebDriver>` gives each thread its own slot — no locking, no collisions.

### Why `IAnnotationTransformer` for retry?
Decorating every `@Test(retryAnalyzer = ...)` is noisy and easy to forget. The transformer applies `RetryAnalyzer` globally at class-load time — one listener, zero per-test boilerplate.

### Why the Owner library for config?
Type-safe config beats stringly-typed `Properties.getProperty()`. Owner supports layered sources (system props → env file → default) with a clean interface — override anything via `-D` flags.

### Why fluent page objects?
Returning the next page type from actions (`loginAs(...)` → `ProductsPage`) gives compile-time guarantees about user flows — the compiler catches broken navigation before the test runs.

### Why saucedemo.com?
Public, stable, maintained by Sauce Labs specifically for automation practice. No auth tokens, no flaky third-party dependencies — the framework stays reviewable without setup hoops.

---

## 📝 License

MIT — use freely for portfolio and learning.

---

**Built by a senior QA engineer as a reference framework for production-grade Selenium automation.**
