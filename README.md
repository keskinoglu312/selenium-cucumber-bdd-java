# ☕ Selenium Cucumber BDD Framework (Java 17)

[![Selenium Cucumber BDD Tests](https://github.com/keskinoglu312/selenium-cucumber-bdd-java/actions/workflows/maven-bdd.yml/badge.svg)](https://github.com/keskinoglu312/selenium-cucumber-bdd-java/actions/workflows/maven-bdd.yml)
![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.27-green?logo=selenium)
![Cucumber](https://img.shields.io/badge/Cucumber-7.20-brightgreen?logo=cucumber)

A Behavior-Driven Development (BDD) UI test automation framework built with **Java 17**, **Selenium WebDriver 4**, **Cucumber**, and **TestNG**, following the **Page Object Model (POM)** and **ThreadLocal** WebDriver management for parallel test execution. Tested against [The Internet (Herokuapp)](https://the-internet.herokuapp.com).

---

## ✨ Key Features

- **BDD with Gherkin:** Human-readable feature files with `@Smoke` & `@Regression` tags and `Scenario Outline` data-driven testing.
- **Thread-Safe Parallel Execution:** `ThreadLocal<WebDriver>` inside `DriverFactory` + TestNG `DataProvider(parallel = true)`.
- **Explicit Waits & Clean POM:** Reusable `BasePage` synchronization wrappers (`WebDriverWait`).
- **Automatic Failure Screenshots:** Captured in `Hooks.java` and embedded directly into the Cucumber HTML report.
- **CI/CD Ready:** Headless Chrome execution configured in GitHub Actions.

---

## 📁 Project Structure

```text
selenium-cucumber-bdd-java/
├── .github/workflows/
│   └── maven-bdd.yml
├── src/test/
│   ├── java/com/keskinoglu/
│   │   ├── pages/
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── SecureAreaPage.java
│   │   │   └── ControlsPage.java
│   │   ├── runners/
│   │   │   └── TestRunner.java
│   │   ├── stepdefinitions/
│   │   │   ├── Hooks.java
│   │   │   ├── AuthenticationSteps.java
│   │   │   └── UiInteractionSteps.java
│   │   └── utils/
│   │       ├── ConfigReader.java
│   │       └── DriverFactory.java
│   └── resources/
│       ├── config.properties
│       └── features/
│           ├── authentication.feature
│           └── ui_interactions.feature
└── pom.xml
```

---

## 🚀 Getting Started

### Prerequisites
- JDK 17+
- Maven 3.8+
- Chrome or Firefox

### Running Tests
```bash
git clone https://github.com/keskinoglu312/selenium-cucumber-bdd-java.git
cd selenium-cucumber-bdd-java

# Run full suite (headless Chrome)
mvn test

# Run only @Smoke scenarios
mvn test -Dcucumber.filter.tags="@Smoke"

# Run with visible browser
mvn test -Dheadless=false
```

---

## 👤 Author
**Muhammet Ali KESKİNOĞLU** — QA Test Automation Engineer  
[GitHub](https://github.com/keskinoglu312) · [LinkedIn](https://www.linkedin.com/in/muhammet-ali-keskino%C4%9Flu-9543b02ba/)
