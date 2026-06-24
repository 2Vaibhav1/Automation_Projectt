# Hosteller Automation Framework

A Cucumber BDD test automation framework for the SauceDemo e-commerce site,
built with Selenium, Cucumber, TestNG, and Allure reporting.

## Project Structure

```
HostellerAutomationFramework
│
├── src/test/java
│   ├── pageObjects        → HomePage, HostelPage, BookingPage (Page Object Model)
│   ├── stepDefinitions     → SearchSteps, FilterSteps, BookingSteps (Gherkin step implementations)
│   ├── hooks               → Hooks.java (scenario setup/teardown, screenshot-on-failure)
│   ├── runners             → TestRunner.java (Cucumber + TestNG + Allure entry point)
│   └── utils                → ConfigReader, DriverManager, WaitUtils, ScreenshotUtil
│
├── src/test/resources
│   ├── features            → Search.feature, Filters.feature, Booking.feature (Gherkin scenarios)
│   ├── config.properties
│   ├── log4j2.xml
│   └── allure.properties
│
├── allure-results / allure-report / test-output / screenshots
└── pom.xml
```

## What Each Layer Does

- **Feature files** (`.feature`) — Plain-English Gherkin scenarios describing *what* the app should do
  (Given/When/Then), written so non-developers can read them too.
- **Step Definitions** — Java code that maps each Gherkin line to an actual Selenium action.
- **Page Objects** — One class per screen, holding locators and actions for that screen only.
- **Hooks** — Code that runs automatically before/after every scenario (open browser, close browser,
  capture screenshot on failure).
- **Runner** — The single class that tells Maven/TestNG to actually execute the Cucumber scenarios.

## Page Object Naming Note

Since this structure was adapted from a SauceDemo project, the page names map as follows:
- `HomePage` → Login page
- `HostelPage` → Products / listing page
- `BookingPage` → Cart + Checkout + Order confirmation flow

## How to Run

```bash
mvn clean test
```

## How to View the Allure Report

```bash
mvn allure:serve
```

## Configuration

Edit `src/test/resources/config.properties` to change:
- `username` / `password` — login credentials
- `browser` — chrome or edge
- `headless` — true/false
- timeouts

Edit the relevant `.feature` file to change product names, shipping details, or sort options used in scenarios.
