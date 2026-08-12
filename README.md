# ShopGuard – E-Commerce Automated Testing Framework

ShopGuard is a Java-based automated testing project for SauceDemo. It demonstrates unit testing, UI automation, API testing, positive/negative scenarios, boundary value analysis, equivalence partitioning, page object model design, reporting, and GitHub Actions CI.

## Project Overview

ShopGuard is built as a professional test automation portfolio project. It validates a sample e-commerce workflow on SauceDemo and includes REST API automation against a public test API.

## Objectives

- Validate SauceDemo login, product browsing, cart, and checkout flows.
- Demonstrate JUnit 5 unit testing for business logic.
- Demonstrate REST Assured API validation.
- Use Maven for project management and GitHub Actions for CI.
- Keep configuration external and enable headless CI execution.

## Technologies Used

- Java 17
- Maven
- JUnit 5
- Selenium WebDriver
- REST Assured
- Google Chrome / ChromeDriver
- WebDriverManager
- GitHub Actions
- Allure reporting support

## Testing Types

- Unit tests for business logic
- UI automation tests for SauceDemo
- API automation tests for JSONPlaceholder
- Positive and negative test cases
- Boundary value analysis and equivalence partitioning

## Project Architecture

The project uses a standard Maven structure with separate packages for page objects, utils, base tests, unit tests, UI tests, and API tests.

## Page Object Model explanation

Page Object Model (POM) is used to separate page-specific locators and actions from test cases. This improves maintenance and readability by keeping UI interactions within page classes like `LoginPage`, `ProductsPage`, `CartPage`, and `CheckoutPage`.

## Test Scenarios

The suite covers login validation, product sorting and cart operations, checkout flow and validation errors, and REST API requests for GET/POST scenarios.

## Test Design Techniques

- Equivalence Partitioning used in `ShoppingCartCalculator` for valid and invalid discount rate partitions.
- Boundary Value Analysis used for shipping threshold tests around $50.
- Positive testing for successful login, checkout and API responses.
- Negative testing for invalid credentials, missing fields, and invalid resource requests.

## Installation

1. Install Java 17 or newer.
2. Install Maven.
3. Install Google Chrome.
4. Clone the repository.

## Prerequisites

- Java 17 SDK
- Maven 3.8+
- Google Chrome browser
- Internet access for SauceDemo and JSONPlaceholder

## Running Tests

Run all tests:

```bash
mvn clean test -Dbase.url=https://www.saucedemo.com/ -Dheadless=false -Dapi.base.url=https://jsonplaceholder.typicode.com
```

If you want headless execution for CI:

```bash
mvn clean test -Dbase.url=https://www.saucedemo.com/ -Dheadless=true -Dapi.base.url=https://jsonplaceholder.typicode.com
```

## Running Unit Tests

```bash
mvn test -Punit -Dheadless=true
```

## Running UI Tests

```bash
mvn test -Pui -Dheadless=true
```

## Running API Tests

```bash
mvn test -Papi
```

## Test Reports

JUnit test reports are generated in `target/surefire-reports`.
Allure support is configured via Maven but only generated when `mvn verify` is run with Allure installed.

## CI/CD with GitHub Actions

The workflow in `.github/workflows/tests.yml`:

- runs on push and pull request
- checks out code
- sets up Java 17
- caches Maven dependencies
- runs `mvn clean test` in headless mode
- uploads Surefire results as artifacts

## Project Structure

ShopGuard/
├── pom.xml
├── README.md
├── .gitignore
├── docs/test-cases.md
├── src/main/java/com/shopguard/pages/
├── src/main/java/com/shopguard/utils/
├── src/test/java/com/shopguard/base/
├── src/test/java/com/shopguard/unit/
├── src/test/java/com/shopguard/ui/
├── src/test/java/com/shopguard/api/
├── src/test/resources/config.properties
└── .github/workflows/tests.yml

## Screenshots placeholder

Add screenshots for:
- SauceDemo login page
- Successful login and products page
- Cart page with items
- Checkout confirmation screen
- Test report summary

## Future Improvements

- Add Allure report generation and screenshot attachments.
- Add retry logic for flaky UI actions.
- Add JavaScript error capture for UI tests.
- Expand API tests to cover authenticated endpoints and negative payloads.
