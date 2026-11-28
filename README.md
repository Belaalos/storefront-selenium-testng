# Storefront Selenium TestNG

![Java CI](https://github.com/Belaalos/storefront-selenium-testng/actions/workflows/maven.yml/badge.svg)

UI test automation for [saucedemo.com](https://www.saucedemo.com) written in Java with Selenium 4 and TestNG, built with Maven and run headless in GitHub Actions.

## What is covered

- Login with the standard user lands on the Products page
- A locked out user gets a clear error message
- Adding an item updates the cart badge

## Project layout

- `src/test/java/com/belal/qa/BaseTest.java` - driver setup and teardown, headless switch via `-Dheadless=true`
- `src/test/java/com/belal/qa/pages/` - page objects for the login and inventory pages
- `src/test/java/com/belal/qa/` - the TestNG suites

## Run it locally

```bash
mvn test                  # Chrome on your machine
mvn test -Dheadless=true  # headless, like CI
```
