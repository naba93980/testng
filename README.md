## TestNG

A maven project exploring TestNG-based test automation using Selenium WebDriver, with and without the PageFactory pattern.

### Overview

This repository contains a basic Maven-based TestNG project demonstrating UI test automation using Selenium WebDriver.

It explores two approaches to implementing the Page Object Model (POM):

- **Without PageFactory:** Page objects are implemented using regular Selenium WebDriver element locators.
- **With PageFactory:** Page objects use Selenium's PageFactory mechanism to initialize and manage web elements.

The project includes SauceDemo login test examples, a reusable test base, TestNG configuration, and Log4j configuration.

### Topics Covered

- TestNG test automation framework
- Selenium WebDriver integration with TestNG
- Maven-based test project setup
- Page Object Model (POM)
- PageFactory and element initialization
- Page Object implementation without PageFactory
- Reusable test base and test setup
- TestNG XML suite configuration
- Log4j logging configuration


### Getting Started

**Prerequisites:** Java JDK, Apache Maven, and a supported web browser.

1. Clone the repository:

   ```bash
   git clone https://github.com/naba93980/testng.git
   ```

2. Navigate to the Maven project:

   ```bash
   cd testng/Testng-Maven-Basic
   ```

3. Install dependencies and compile:

   ```bash
   mvn clean install
   ```

4. Execute the TestNG test suite:

   ```bash
   mvn test
   ```

   Alternatively, run the `testng.xml` suite directly through your IDE.

### Purpose

A hands-on learning repository for understanding TestNG and Selenium-based UI automation, particularly the implementation of the Page Object Model with and without PageFactory.
