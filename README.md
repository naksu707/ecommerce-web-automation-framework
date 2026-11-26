<div align="center">

# 🛒 E-commerce Web Automation Framework

**End-to-end UI test automation for an online store, built with Selenium WebDriver and the Screenplay pattern**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4-43B02A?style=flat-square&logo=selenium&logoColor=white)
![Serenity BDD](https://img.shields.io/badge/Serenity_BDD-Screenplay-6A1B9A?style=flat-square)
![Cucumber](https://img.shields.io/badge/Cucumber-Gherkin-23D96C?style=flat-square&logo=cucumber&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=flat-square&logo=junit5&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?style=flat-square&logo=githubactions&logoColor=white)

</div>

> [!NOTE]
> **Status: in progress 🚧** · Phase 1: framework core (Serenity BDD, Screenplay, Cucumber, CI) and authentication.

---

## 💡 About

A test automation framework for **[Sauce Demo (Swag Labs)](https://www.saucedemo.com/)**, a demo online store by Sauce Labs built for practicing test automation. It validates the main shopping journey: log in, browse and sort products, manage the cart and complete the checkout.

> Sauce Demo is a public demo application. No real products, payments or personal data are involved.

**Why Screenplay?** Instead of Page Objects that mix locators and actions, Screenplay models tests around **actors** who perform **tasks** and ask **questions**. Tests read like business steps, and every piece can be reused:

```java
customer.attemptsTo(
        Login.as(STANDARD_USER),
        AddToCart.theProduct("Sauce Labs Backpack"),
        Checkout.withCustomer(aValidCustomer())
);
customer.should(seeThat(TheOrder.confirmationMessage(), equalTo("Thank you for your order!")));
```

**Design goals**

- **Readable:** scenarios in Gherkin that a non-technical person can follow, backed by Screenplay code that reads the same way.
- **Reusable:** small tasks (log in, add to cart, fill in the checkout) combine into complete journeys.
- **Maintainable:** locators live in one place per screen (`ui` classes), separated from what the actor does.
- **Easy to debug:** Serenity captures a screenshot for every step and builds a living-documentation report.

---

## 🧪 Test scope

| Area | Scenarios | Status |
|---|---|---|
| Authentication | Valid login for every demo user, invalid credentials, locked-out user, empty fields, logout, protected pages | In progress |
| Product catalog | Product list, product details, sorting by name and price (A–Z, Z–A, low–high, high–low) | Planned |
| Shopping cart | Add and remove one or several products, cart badge, cart contents and prices | Planned |
| Checkout | Required fields, order summary (subtotal, tax, total), successful order, cancel | Planned |
| End-to-end | Complete purchase from login to order confirmation | Planned |
| Special users | Behavior of the demo users with known issues (`problem_user`, `error_user`, `performance_glitch_user`, `visual_user`) | Planned |

### Risk-based priorities

| Priority | Features |
|---|---|
| **Critical** | Login, add to cart, checkout, order confirmation |
| **High** | Cart totals, checkout validation, product sorting, removing products |
| **Medium** | Product details, navigation, logout, secondary negative scenarios |

Detailed test cases and their scenarios: **[docs/test-cases.md](docs/test-cases.md)**. Defects found will be documented in `docs/defects.md`.

---

## 🛠️ Tech stack

| Purpose | Tool |
|---|---|
| Language | Java 17 |
| Browser automation | Selenium WebDriver 4 |
| Test design pattern | Screenplay (Serenity BDD) |
| BDD scenarios | Cucumber (Gherkin) |
| Test runner | JUnit 5 Platform |
| Build | Maven |
| Reporting | Serenity BDD living-documentation report |
| CI/CD | GitHub Actions |
| IDE | IntelliJ IDEA |

---

## 🏗️ Architecture

```text
src/test
├── java/saucedemo
│   ├── tasks/          What the actor does: OpenTheStore, Login, Logout (next: AddToCart, Checkout…)
│   ├── interactions/   Small reusable actions used by tasks (added when needed)
│   ├── questions/      What the actor checks: CurrentPage, LoginError (next: CartBadge, OrderTotal…)
│   ├── ui/             Locators (Targets) for each screen: LoginPage, InventoryPage, NavigationMenu
│   ├── models/         Test data: DemoUser (next: Customer, Product)
│   ├── stepdefinitions/ Cucumber steps that connect Gherkin to the actor
│   └── runners/        CucumberTestSuite (JUnit Platform)
└── resources
    ├── features/       Gherkin scenarios by area: authentication (next: products, cart, checkout)
    ├── serenity.conf   Browser, screenshots and WebDriver settings
    ├── junit-platform.properties   Parallel execution of scenarios
    └── logback-test.xml
```

**How a scenario runs:**

```text
Feature file (Gherkin)
      ↓
Step definitions
      ↓
Actor ──performs──▶ Tasks ──use──▶ Interactions ──find──▶ Targets (ui)
  │
  └──asks──▶ Questions ──▶ Assertions
      ↓
Serenity report (steps, screenshots, results)
```

---

## ✍️ Example scenario

```gherkin
Feature: Checkout

  Scenario: A customer buys a product
    Given Maria has logged in as a standard user
    When she adds the "Sauce Labs Backpack" to the cart
    And she checks out with valid personal details
    Then she should see the message "Thank you for your order!"
```

---

## ▶️ Run the tests

**Requirements:** Java 17+, Maven 3.9+ and Chrome or Firefox. Selenium Manager downloads the browser driver automatically.

```bash
# All scenarios
mvn clean verify

# Only one tag: @smoke, @critical, @high, @authentication
mvn clean verify -Dcucumber.filter.tags="@smoke"

# Another browser
mvn clean verify -Dwebdriver.driver=firefox

# Watch the browser (headless is the default in CI)
mvn clean verify -Dheadless.mode=false
```

The report is generated at `target/site/serenity/index.html`.

---

## ⚙️ CI/CD

GitHub Actions runs the suite on every push and pull request to `main` (headless Chrome), and can be started manually with a Cucumber tag expression. The Serenity report is uploaded as the `serenity-report` artifact.

---

## 🗺️ Roadmap

- [ ] Framework core: Serenity BDD, Screenplay, Cucumber, configuration and report
- [ ] Authentication: login, locked-out user, validation messages and logout
- [ ] Product catalog: list, details and sorting
- [ ] Shopping cart: add, remove, badge and contents
- [ ] Checkout: validation, order summary and confirmation
- [ ] End-to-end purchase journey
- [ ] Special demo users and defect documentation
- [ ] CI with GitHub Actions and the Serenity report
- [ ] Cross-browser runs (Chrome, Firefox, Edge)
- [ ] Data-driven scenarios with Scenario Outlines
- [ ] Test strategy, test plan and test cases documents

---

## ⚠️ Known limitations

- Sauce Demo has no API, so this project covers the UI only.
- The demo users and their password are public and shown on the login page; they are test data, not real credentials.

---

<div align="center">

Made by 💜 **[Maria Jose Ospina](https://github.com/naksu707)** 💜

</div>
