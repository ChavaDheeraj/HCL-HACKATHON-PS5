# Design Document

## Overview

This document describes the design and architecture of the Selenium POM Framework.

## Architecture

The framework follows the Page Object Model (POM) pattern to separate test logic from page-specific code.

### Components

#### Base Classes

- BaseTest: Provides setup and teardown methods for tests using TestNG annotations.
- BasePage: Initializes WebDriver and uses PageFactory for element initialization.

#### Driver Management

- DriverFactory: Manages WebDriver instances using ThreadLocal for thread safety. Uses WebDriverManager for automatic driver setup.

#### Page Objects

Page classes extend BasePage and contain locators and methods for interacting with web elements.

#### Utilities

- ExcelReader: Reads test data from Excel files.
- ExtentManager: Manages ExtentReports for test reporting.
- ScreenshotUtil: Captures screenshots on test failures.
- WaitHelper: Provides safe click and type methods with waits.

#### Tests

Test classes extend BaseTest and use page objects to perform actions and assertions.

#### Listeners

TestListener implements TestNG listeners for reporting and screenshot capture.

## Data-Driven Testing

Tests use TestNG DataProvider with Excel data for parameterized testing.

## Reporting

ExtentReports are used for detailed HTML reports. Screenshots are captured on failures.

## Configuration

Configuration properties are stored in config.properties.
