# 🛒 ShopBot – Selenium Automation Framework

## 📌 Project Overview

ShopBot is a Selenium-Java based automation testing framework designed to validate a retail e-commerce application (SauceDemo). The framework follows the Page Object Model (POM) design pattern and uses TestNG for test execution.

## 🚀 Features

* End-to-End Automation (Login → Cart → Checkout)
* Page Object Model (POM)
* Data-driven testing using TestNG DataProvider
* Screenshot capture on failure
* Extent Reports integration
* Config-driven execution (browser, URL)
* Cross-browser support (Chrome, Firefox)

## 🛠️ Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* Extent Reports
* WebDriverManager

## 🌐 Application Under Test

URL: https://www.saucedemo.com

## 👤 Test Users

* standard_user
* locked_out_user
* problem_user

## 📂 Project Structure

```
src/main/java
  ├── base
  ├── pages
  ├── utils

src/test/java
  ├── tests
  ├── listeners

testng.xml
pom.xml
config.properties
```

## ▶️ How to Run

1. Clone the repository
2. Open in Eclipse / IntelliJ
3. Run using:

```
mvn test
```

OR run `testng.xml`

## 📊 Reports

* Extent Reports generated under `/ExtentReports`
* Screenshots stored in `/screenshots`

## ✅ Test Coverage

* Login scenarios
* Product listing & sorting
* Cart functionality
* Checkout flow
* Problem user behavior

## 📸 Screenshots

Captured automatically on test failure.

---

## 👨‍💻 Author

Katakamsetty Lakshmi Manasa 