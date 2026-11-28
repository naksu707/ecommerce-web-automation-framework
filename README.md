<div align="center">

# E-commerce Web Automation Framework

**End-to-end UI test automation for an online store, built with Selenium WebDriver and the Screenplay pattern**

![Java](https://img.shields.io/badge/Java-17-F9B7D6?style=flat-square&labelColor=B8A4E3&logo=openjdk&logoColor=5B4688)
![Selenium](https://img.shields.io/badge/Selenium-4-ADBEF7?style=flat-square&labelColor=B8A4E3&logo=selenium&logoColor=5B4688)
![Serenity BDD](https://img.shields.io/badge/Serenity_BDD-Screenplay-A8DDF0?style=flat-square&labelColor=B8A4E3)
![Cucumber](https://img.shields.io/badge/Cucumber-Gherkin-FBE3A9?style=flat-square&labelColor=B8A4E3&logo=cucumber&logoColor=5B4688)
![JUnit 5](https://img.shields.io/badge/JUnit-5-F9C6B6?style=flat-square&labelColor=B8A4E3&logo=junit5&logoColor=5B4688)
![Maven](https://img.shields.io/badge/Maven-D4B8F5?style=flat-square&logo=apachemaven&logoColor=5B4688)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-F9B7D6?style=flat-square&logo=githubactions&logoColor=5B4688)

</div>

> [!NOTE]
> **Status: complete ✅** · The whole shopping journey is automated (authentication, catalog and sorting, cart, checkout), runs on Chrome, Firefox and Edge in CI, and is documented with a test strategy, test plan, test cases and defect reports.

---

## 💡 About

A test automation framework for **[Sauce Demo (Swag Labs)](https://www.saucedemo.com/)**, a demo online store by Sauce Labs built for practicing test automation. It validates the main shopping journey: log in, browse and sort products, manage the cart and complete the checkout.

> Sauce Demo is a public demo application. No real products, payments or personal data are involved.

**Why Screenplay?** Instead of Page Objects that mix locators and actions, Screenplay models tests around **actors** who perform **tasks** and ask **questions**. Tests read like business steps, and every piece can be reused:

```java
maria.attemptsTo(
        OpenTheStore.loginPage(),
        Login.as(DemoUser.STANDARD),
        Checkout.purchaseOf(List.of("Sauce Labs Backpack"), Customer.aValidCustomer()),
        Ensure.that(OrderSummary.confirmation()).isEqualTo("Thank you for your order!")
);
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
| Authentication | Valid login for every demo user, invalid credentials, locked-out user, empty fields, logout, protected pages | Done |
| Product catalog | Products and prices, product details, images, sorting by name and price (A–Z, Z–A, low–high, high–low) | Done |
| Shopping cart | Add and remove products (catalog and cart page), badge, contents and prices, continue shopping, reset app state, cart after logout | Done |
| Checkout | Required fields, spaces-only details, order summary (item total, 8% tax, total), cancel, successful order, back home | Done |
| End-to-end | Complete purchase from login to order confirmation | Done |
| Special users | Catalog, cart and checkout with the demo users that have known issues (`problem_user`, `error_user`, `visual_user`), tagged `@known-defect` | Done |

### Risk-based priorities

| Priority | Features |
|---|---|
| **Critical** | Login, add to cart, checkout, order confirmation |
| **High** | Cart totals, checkout validation, product sorting, removing products |
| **Medium** | Product details, navigation, logout, secondary negative scenarios |

📄 **Documentation:** [Test strategy](docs/test-strategy.md) · [Test plan](docs/test-plan.md) · [Test cases and traceability](docs/test-cases.md) · [Defect reports](docs/defects.md)

### 🐞 Defects found

| ID | Defect | User | Severity |
|---|---|---|---|
| [BUG-010](docs/defects.md#bug-010--the-cart-of-one-customer-is-shown-to-the-next-customer-on-the-same-browser) | **The cart of one customer is shown to the next customer** on the same browser | `standard_user` | **Critical** |
| [BUG-003](docs/defects.md#bug-003--opening-a-product-shows-a-different-product) | **Opening a product shows a different product** | `problem_user` | **Critical** |
| [BUG-005](docs/defects.md#bug-005--the-catalog-shows-wrong-prices) | **The catalog shows wrong prices** | `visual_user` | **Critical** |
| [BUG-012](docs/defects.md#bug-012--problem_user-cannot-enter-the-last-name-at-checkout) | **The last name cannot be entered at checkout** | `problem_user` | **Critical** |
| [BUG-013](docs/defects.md#bug-013--error_user-cannot-finish-the-order) | **The order cannot be finished** (JavaScript error) | `error_user` | **Critical** |
| [BUG-006](docs/defects.md#bug-006--problem_user-cannot-add-some-products-to-the-cart) | **Some products cannot be added to the cart** | `problem_user` | **Critical** |
| [BUG-008](docs/defects.md#bug-008--error_user-cannot-add-some-products-to-the-cart) | **Some products cannot be added to the cart** (JavaScript error) | `error_user` | **Critical** |
| [BUG-015](docs/defects.md#bug-015--the-item-total-shows-floating-point-noise-instead-of-two-decimals) | **The item total shows $59.980000000000004 instead of $59.98** | `standard_user` | High |
| [BUG-001](docs/defects.md#bug-001--sorting-does-not-change-the-order-of-the-products) | Sorting does not change the order of the products | `problem_user` | High |
| [BUG-004](docs/defects.md#bug-004--sorting-shows-a-sorting-is-broken-alert) | Sorting shows a "Sorting is broken!" alert | `error_user` | High |
| [BUG-007](docs/defects.md#bug-007--problem_user-cannot-remove-some-products-from-the-cart) | Some products cannot be removed from the cart | `problem_user` | High |
| [BUG-009](docs/defects.md#bug-009--error_user-cannot-remove-some-products-from-the-cart) | Some products cannot be removed from the cart (JavaScript error) | `error_user` | High |
| [BUG-014](docs/defects.md#bug-014--checkout-accepts-customer-details-made-only-of-spaces) | Checkout accepts customer details made only of spaces | `standard_user` | Medium |
| [BUG-011](docs/defects.md#bug-011--after-reset-app-state-the-products-still-show-remove) | After "Reset App State", the products still show "Remove" | `standard_user` | Medium |
| [BUG-002](docs/defects.md#bug-002--every-product-shows-the-same-broken-image) | Every product shows the same broken image | `problem_user` | Medium |

Sauce Demo plants most of these defects on purpose in some demo users; **BUG-010, BUG-011, BUG-014 and BUG-015 happen with the standard user**. Each one has a scenario tagged `@known-defect`, skipped by default so the pipeline stays green. Full reports with steps and evidence: **[docs/defects.md](docs/defects.md)**.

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
| CI/CD | GitHub Actions (Chrome, Firefox and Edge matrix) |
| IDE | IntelliJ IDEA |

---

## 🏗️ Architecture

```text
src/test
├── java/saucedemo
│   ├── tasks/          What the actor does: OpenTheStore, Login, Logout, SortProducts, ViewProduct, AddToCart,
│   │                   RemoveFromCart, Navigate, Checkout, CancelCheckout
│   ├── questions/      What the actor checks: CurrentPage, LoginError, ProductList, ProductDetails, TheCart,
│   │                   OrderSummary
│   ├── ui/             Locators (Targets): LoginPage, InventoryPage, ProductDetailsPage, CartPage, Header,
│   │                   ProductButtons, NavigationMenu, CheckoutInformationPage, CheckoutOverviewPage,
│   │                   CheckoutCompletePage
│   ├── models/         Test data: DemoUser, SortOrder, Customer
│   ├── stepdefinitions/ Cucumber steps that connect Gherkin to the actor
│   └── runners/        CucumberTestSuite (JUnit Platform)
└── resources
    ├── features/       Gherkin scenarios by area: authentication, catalog, cart, checkout
    ├── serenity.conf   Browser, screenshots and WebDriver settings
    ├── data/           products.csv: the catalog with its prices, the single source of truth for products
    ├── junit-platform.properties   Parallel execution and default tag filter (not @known-defect)
    └── logback-test.xml
```

**How a scenario runs:**

```text
Feature file (Gherkin)
      ↓
Step definitions
      ↓
Actor ──performs──▶ Tasks ──use──▶ Serenity interactions (Click, Enter, SelectFromOptions) ──on──▶ Targets (ui)
  │
  └──asks──▶ Questions ──▶ Assertions
      ↓
Serenity report (steps, screenshots, results)
```

---

## ✍️ Example scenario

From `checkout/checkout.feature`:

```gherkin
@smoke @critical
Scenario: A customer buys one product
  Given she has these products in the cart:
    | Sauce Labs Backpack |
  When she starts the checkout
  And she enters valid customer details
  Then the order should list these products:
    | name                |
    | Sauce Labs Backpack |
  And the order should show "Item total: $29.99", "Tax: $2.40" and "Total: $32.39"
  When she finishes the order
  Then she should see the order confirmation "Thank you for your order!"
  And the cart badge should not be shown
```

---

## ▶️ Run the tests

**Requirements:** Java 17+, Maven 3.9+ and Chrome, Firefox or Edge. Selenium Manager downloads the browser driver automatically.

```bash
# All scenarios
mvn clean verify

# Only one tag: @smoke, @critical, @high, @authentication, @catalog, @sorting, @cart, @checkout
mvn clean verify -Dcucumber.filter.tags="@smoke"

# Scenarios that expose known defects (skipped by default)
mvn clean verify -Dcucumber.filter.tags="@known-defect"

# Another browser
mvn clean verify -Dwebdriver.driver=firefox
mvn clean verify -Dwebdriver.driver=edge -Denvironment=edge

# Watch the browser (headless is the default in CI)
mvn clean verify -Dheadless.mode=false
```

The report is generated at `target/site/serenity/index.html`.

---

## ⚙️ CI/CD

GitHub Actions runs the scenarios on every push and pull request to `main`, and can be started manually with a Cucumber tag expression.

- **Cross-browser matrix:** three parallel jobs, one per browser: **Chrome, Firefox and Edge**, all headless. A failure in one browser does not cancel the others.
- **Reports:** a Serenity report per browser, uploaded as the `serenity-report-<browser>` artifact.
- **Known defects:** scenarios tagged `@known-defect` are skipped, so the pipeline stays green while the defects stay documented.

---

## 🗺️ Roadmap

- [x] Framework core: Serenity BDD, Screenplay, Cucumber, configuration and report
- [x] Authentication: login, locked-out user, validation messages, logout and protected pages
- [x] Product catalog: list, details and sorting
- [x] Shopping cart: add, remove, badge and contents
- [x] Checkout: validation, order summary and confirmation
- [x] End-to-end purchase journey
- [x] Special demo users and defect documentation
- [x] CI with GitHub Actions and the Serenity report
- [x] Cross-browser runs in CI (Chrome, Firefox and Edge)
- [x] Data-driven scenarios: Scenario Outlines and a catalog data file (`data/products.csv`)
- [x] [Test strategy](docs/test-strategy.md), [test plan](docs/test-plan.md) and [test cases](docs/test-cases.md)

---

## ⚠️ Known limitations

- Sauce Demo has no API, so this project covers the UI only.
- The demo users and their password are public and shown on the login page; they are test data, not real credentials.

---

> [!NOTE]
> **Project status: Completed ✅**
> This repository is finished and is no longer being updated. All projects were last verified to work correctly as of **November 26, 2026**. Later changes to browsers, libraries or dependencies may affect how some projects run.

<div align="center">

---

Made by 💜 **[Maria Jose Ospina](https://github.com/naksu707)** 💜

</div>
