# SauceDemo Enterprise Automation Framework

A robust, scalable, and maintainable test automation engine designed for the SauceDemo e-commerce platform. This framework implements industry-standard design patterns and architecture to deliver reliable continuous integration testing.

## 🛠️ Tech Stack & Tools
* **Language:** Java (JDK 17+)
* **Automation Core:** Selenium WebDriver (v4.x)
* **Test Engine:** TestNG (v7.12.0)
* **Build Tool:** Apache Maven
* **Data-Driven Testing:** Apache POI (Excel Parsing)
* **CI/CD Integration:** Jenkins Pipelines

---

## 🏗️ Architectural Highlights

### 1. Robust Page Object Model (POM)
* Complete encapsulation of UI elements using advanced explicit synchronization (`WebDriverWait`) to eradicate flaky tests and handle processing delays (e.g., `performance_glitch_user`).
* Implements dynamic **Method Chaining** across page objects to enforce seamless transactional test flows.

### 2. Dynamic Data-Driven Engine
* Utilizes a generic **Apache POI Utility** mapped to TestNG `@DataProvider` to feed raw spreadsheet arrays directly into test scripts.
* Built-in execution loops that scale test permutations automatically based on live Excel dataset sizes without modifying underlying code blocks.

### 3. Advanced TestNG Listeners with Reflection
* Features a custom implementation of `ITestListener` over the `onTestFailure` event hook.
* Leverages **Java Reflection** to dynamically access and bypass package restrictions on active `WebDriver` memory blocks, taking atomic `.png` screenshots of target failures on the fly.

### 4. Enterprise Configuration & CI/CD Strategy
* Centralized, multi-environment runtime management executed strictly via `config.properties`.
* Decoupled system property injection enabling zero-touch configuration transitions directly through Maven command arguments (`mvn clean test -DsuiteXmlFile=...`) inside **Jenkins Freestyle jobs**.
