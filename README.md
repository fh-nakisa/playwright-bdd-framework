# Playwright BDD Automation Framework

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Playwright](https://img.shields.io/badge/Playwright-1.44-green?style=for-the-badge&logo=playwright)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-brightgreen?style=for-the-badge&logo=cucumber)
![TestNG](https://img.shields.io/badge/TestNG-7.10-red?style=for-the-badge)
![Allure](https://img.shields.io/badge/Allure-Reports-yellow?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-3.9-blue?style=for-the-badge&logo=apachemaven)
![CI/CD](https://img.shields.io/badge/GitHub_Actions-CI%2FCD-black?style=for-the-badge&logo=githubactions)

**Enterprise-grade End-to-End Test Automation Framework**  
*Built for scalability, maintainability, and parallel execution*

[![Test Suite](https://github.com/YOUR_USERNAME/playwright-bdd-framework/actions/workflows/playwright-tests.yml/badge.svg)](https://github.com/YOUR_USERNAME/playwright-bdd-framework/actions)
[![Allure Report](https://img.shields.io/badge/Allure-Report-orange)](https://YOUR_USERNAME.github.io/playwright-bdd-framework)

</div>

---

## Table of Contents

- [Overview](#-overview)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Quick Start](#-quick-start)
- [Running Tests](#-running-tests)
- [Configuration](#-configuration)
- [Reporting](#-reporting)
- [CI/CD Pipeline](#-cicd-pipeline)
- [Framework Features](#-framework-features)
- [Contributing](#-contributing)

---

## Overview

A production-ready, **Behavior-Driven Development (BDD)** test automation framework built using the **Playwright Java SDK**, **Cucumber**, and **TestNG**. Designed to test web applications with a focus on:

- **Clean Architecture** — strict separation of concerns via Page Object Model
- **Parallel Execution** — thread-safe design with ThreadLocal browser isolation
- **Rich Reporting** — Allure Reports with screenshots, traces, and step-level detail
- **CI/CD Ready** — GitHub Actions pipeline with cross-browser matrix testing
- **Maintainability** — configuration-driven, minimal code duplication

> **Application Under Test:** [SauceDemo](https://www.saucedemo.com) — an industry-standard demo e-commerce application

---

## Tech Stack

| Layer | Technology | Version |
|---|---|---|
| Language | Java | 17 (LTS) |
| Browser Automation | Microsoft Playwright | 1.44.0 |
| BDD Framework | Cucumber | 7.18.0 |
| Test Runner | TestNG | 7.10.2 |
| Build Tool | Apache Maven | 3.9+ |
| Reporting | Allure Reports | 2.27.0 |
| Logging | Log4j2 + SLF4J | 2.23.1 |
| Assertions | AssertJ | 3.26.0 |
| Test Data | Java Faker | 1.0.2 |
| Config | Owner | 1.0.12 |
| Dependency Injection | PicoContainer | 7.18.0 |
| CI/CD | GitHub Actions | — |

---

## Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                    TEST EXECUTION LAYER                         │
│              TestNG + Cucumber BDD Runners                      │
├─────────────────────────────────────────────────────────────────┤
│                    STEP DEFINITIONS LAYER                       │
│         LoginSteps │ InventorySteps │ CheckoutSteps             │
├─────────────────────────────────────────────────────────────────┤
│                    PAGE OBJECT MODEL LAYER                      │
│   BasePage → LoginPage │ InventoryPage │ CartPage │ CheckoutPage │
├─────────────────────────────────────────────────────────────────┤
│                    BROWSER FACTORY LAYER                        │
│      ThreadLocal<Playwright> │ Browser │ Context │ Page         │
├─────────────────────────────────────────────────────────────────┤
│                    CONFIGURATION LAYER                          │
│           ConfigManager (Owner) │ config.properties             │
├─────────────────────────────────────────────────────────────────┤
│                    INFRASTRUCTURE LAYER                         │
│     Hooks │ Listeners │ RetryAnalyzer │ ScreenshotUtil          │
└─────────────────────────────────────────────────────────────────┘
```

### Key Design Decisions

| Decision | Rationale |
|---|---|
| **ThreadLocal for browser instances** | Enables true parallel scenario execution without race conditions |
| **Owner library for config** | Type-safe config with system property and env var override support |
| **AssertJ for assertions** | Fluent, readable assertions with meaningful failure messages |
| **PicoContainer for DI** | Lightweight dependency injection to share state between step classes |
| **Allure + Cucumber integration** | Step-level reporting with automatic screenshot attachment on failure |

---

## Project Structure

```
playwright-bdd-framework/
│
├── .github/
│   └── workflows/
│       └── playwright-tests.yml        # GitHub Actions CI/CD pipeline
│
├── src/
│   ├── main/java/com/framework/
│   │   ├── config/
│   │   │   └── ConfigManager.java      # Centralised config (Owner library)
│   │   ├── constants/
│   │   │   └── AppConstants.java       # App-wide constants & test data
│   │   ├── pages/
│   │   │   ├── BasePage.java           # Core Playwright wrapper (all actions)
│   │   │   ├── LoginPage.java          # Login screen POM
│   │   │   ├── InventoryPage.java      # Products page POM
│   │   │   ├── CartPage.java           # Shopping cart POM
│   │   │   └── CheckoutPage.java       # Checkout flow POM
│   │   └── utils/
│   │       ├── BrowserFactory.java     # Thread-safe browser lifecycle
│   │       └── ScreenshotUtil.java     # Screenshot capture + Allure attach
│   │
│   └── test/
│       ├── java/com/framework/
│       │   ├── hooks/
│       │   │   └── Hooks.java          # @Before/@After with Allure metadata
│       │   ├── listeners/
│       │   │   ├── CucumberReportPlugin.java  # Custom execution summary
│       │   │   └── RetryAnalyzer.java         # Auto-retry on flaky tests
│       │   ├── runners/
│       │   │   ├── TestRunner.java       # Full suite runner (parallel)
│       │   │   └── SmokeTestRunner.java  # Smoke-only runner
│       │   └── stepdefinitions/
│       │       ├── LoginSteps.java       # Login BDD steps
│       │       ├── InventorySteps.java   # Inventory BDD steps
│       │       └── CheckoutSteps.java    # Cart + Checkout BDD steps
│       │
│       └── resources/
│           ├── features/
│           │   ├── login.feature         # Login scenarios
│           │   ├── inventory.feature     # Product management scenarios
│           │   └── checkout.feature      # End-to-end checkout scenarios
│           ├── config/
│           │   ├── config.properties     # Default configuration
│           │   ├── testng.xml            # Full suite config
│           │   └── smoke-testng.xml      # Smoke suite config
│           ├── allure.properties         # Allure reporting config
│           └── log4j2.xml               # Logging configuration
│
├── reports/                             # Generated at runtime
│   ├── screenshots/
│   ├── videos/
│   ├── traces/
│   └── logs/
│
├── pom.xml                              # Maven build config
├── .gitignore
└── README.md
```

---

##   Prerequisites

Ensure the following are installed:

```bash
java -version     # Java 17+
mvn -version      # Maven 3.9+
git --version     # Git 2.x+
```

> **Playwright browsers are installed automatically** by Maven on first run.

---

##  Quick Start

```bash
# 1. Clone the repository
git clone https://github.com/YOUR_USERNAME/playwright-bdd-framework.git
cd playwright-bdd-framework

# 2. Install dependencies + Playwright browsers
mvn clean install -DskipTests
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"

# 3. Run smoke tests (fastest feedback)
mvn test -Dcucumber.filter.tags="@smoke"

# 4. View Allure report
mvn allure:serve
```

---

##   Running Tests

### By Tag

```bash
# Smoke tests only (CI fast feedback)
mvn test -Dcucumber.filter.tags="@smoke"

# Full regression suite
mvn test -Dcucumber.filter.tags="@regression"

# End-to-end checkout scenarios
mvn test -Dcucumber.filter.tags="@e2e"

# Login tests only
mvn test -Dcucumber.filter.tags="@login"

# Critical tests across all features
mvn test -Dcucumber.filter.tags="@critical"

# Exclude WIP scenarios
mvn test -Dcucumber.filter.tags="not @wip"
```

### By Browser

```bash
mvn test -Dbrowser.type=chromium    # Default
mvn test -Dbrowser.type=firefox
mvn test -Dbrowser.type=webkit      # Safari engine
```

### Headed Mode (for debugging)

```bash
mvn test -Dbrowser.headless=false -Dbrowser.slowmo=500
```

### Parallel Execution

```bash
# Run with 4 parallel threads
mvn test -Dparallel.threads=4
```

### With Video Recording + Trace

```bash
mvn test -Dbrowser.record.video=true -Dbrowser.trace.enabled=true
```

### Using Specific TestNG Suite

```bash
# Smoke suite
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/config/smoke-testng.xml

# Full regression
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/config/testng.xml
```

---

## Configuration

All settings live in `src/test/resources/config/config.properties` and can be overridden at runtime:

| Property | Default | Description |
|---|---|---|
| `app.base.url` | `https://www.saucedemo.com` | Application URL |
| `browser.type` | `chromium` | `chromium` / `firefox` / `webkit` |
| `browser.headless` | `true` | Run in headless mode |
| `browser.slowmo` | `0` | Slow motion delay (ms) |
| `browser.timeout` | `30000` | Default element timeout (ms) |
| `browser.record.video` | `false` | Enable video recording |
| `browser.trace.enabled` | `false` | Enable Playwright trace |
| `screenshot.on.failure` | `true` | Auto-screenshot on fail |
| `retry.count` | `2` | Max retries for flaky tests |
| `parallel.threads` | `2` | Parallel thread count |
| `environment` | `staging` | Target environment label |

**Override examples:**
```bash
mvn test -Dbrowser.type=firefox -Dbrowser.headless=false -Dretry.count=3
```

---

## Reporting

### Allure Report (Recommended)

```bash
# Generate and open in browser
mvn allure:serve

# Generate static report only
mvn allure:report
# Report at: target/site/allure-maven-plugin/index.html
```

The Allure report includes:
-   Scenario-level pass/fail/skip breakdown
-   Automatic screenshots on failure
-   Video recordings (when enabled)
-   Playwright traces (when enabled)
-   Step-level execution timeline
-   Tag-based filtering
-   Trend charts (in CI)

### HTML Report

```bash
# Generated automatically after test run
open target/cucumber-reports/cucumber.html
```

### JSON / JUnit XML (for CI integration)

```
target/cucumber-reports/cucumber.json
target/cucumber-reports/cucumber.xml
```

---

## CI/CD Pipeline

The GitHub Actions pipeline (`.github/workflows/playwright-tests.yml`) includes:

### Triggers

| Trigger | Suite | Browsers |
|---|---|---|
| Push / PR to `main` or `develop` |   Smoke | Chromium |
| Nightly schedule (02:00 UTC) |   Regression | Chromium + Firefox + WebKit |
| Manual `workflow_dispatch` | Configurable | Configurable |

### Pipeline Stages

```
Push/PR  ──►  Smoke Tests (Chromium)
                    │
                Pass /   Fail

Schedule ──►  Regression Matrix
              ┌──────────────────────────┐
              │ chromium │ firefox │ webkit │
              └──────────────────────────┘
                    │
               Allure Report
                    │
               Deploy → GitHub Pages
                    │
               Comment on PR
```

---

##  Framework Features

### Parallel Execution

Scenarios run in parallel using TestNG's `@DataProvider(parallel = true)`. Each thread has its own isolated Playwright instance via `ThreadLocal`, preventing state leakage.

### Smart Retry Mechanism

The `RetryAnalyzer` automatically retries failed tests up to `retry.count` times, reducing flakiness from transient network or timing issues.

### Allure + Cucumber Integration

Every Cucumber step is a tracked Allure step. Failures automatically trigger:
1. Full-page screenshot
2. Allure attachment
3. Playwright trace save (if enabled)

### Configuration Hierarchy

Settings are resolved in this order (highest wins):
```
System Properties → Environment Variables → config.properties defaults
```

### Tagged Hook System

```gherkin
@Before("@smoke")      # Runs only before @smoke scenarios
@Before("@checkout")   # Runs only before @checkout scenarios
@After                 # Always runs — handles screenshot + browser teardown
```

### Soft Assertions

Critical UI validation steps use AssertJ's `SoftAssertions` to collect all failures before reporting, rather than stopping at the first failure.

---

## 🏷 Tag Strategy

| Tag | Purpose |
|---|---|
| `@smoke` | Quick sanity check (~5 min) |
| `@regression` | Full regression suite |
| `@critical` | Business-critical paths |
| `@e2e` | Full end-to-end flows |
| `@login` | Authentication tests |
| `@inventory` | Product management tests |
| `@checkout` | Cart and checkout tests |
| `@wip` | Work in progress — excluded from CI |

---

##  Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/new-test-module`
3. Follow the existing POM pattern for new pages
4. Write feature files using the established Gherkin style
5. Ensure all new scenarios are tagged appropriately
6. Run the full suite locally before raising a PR
7. Raise a Pull Request against `develop`

---

##  License

This project is licensed under the MIT License.

---

<div align="center">

**Built with love by Farhan Hameed**

*Clean code • Reliable tests • Fast feedback*

</div>
