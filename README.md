# Selenium POM Framework

This project is a Selenium-based test automation framework using the Page Object Model (POM) design pattern. It is designed to test the DemoQA website functionalities including forms, alerts, frames, web tables, and widgets.

## Prerequisites

- Java 8 or higher
- Maven 3.x

## Dependencies

- Selenium WebDriver 4.21.0
- TestNG 7.10.2
- ExtentReports 5.1.1
- WebDriverManager 5.8.0
- Apache POI 5.2.5
- Commons IO 2.15.1

## Setup

1. Clone the repository.
2. Navigate to the project directory.
3. Run `mvn clean install` to download dependencies.

## Running Tests

- To run all tests: `mvn test`
- To run specific test class: `mvn test -Dtest=FormTest`
- To run with TestNG suite: `mvn test -DsuiteXmlFile=testng.xml`

## Reports

Test reports are generated in the `test-output` directory and `reports/ExtentReport.html`.

## Project Structure

- `src/main/java/base/`: Base classes for tests and pages
- `src/main/java/driver/`: WebDriver factory
- `src/main/java/pages/`: Page object classes
- `src/main/java/utils/`: Utility classes for Excel reading, reporting, screenshots, waits
- `src/test/java/tests/`: Test classes
- `src/test/java/listeners/`: TestNG listeners
