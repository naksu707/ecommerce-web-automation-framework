# Test Strategy · E-commerce Web Automation Framework

| | |
|---|---|
| **Application under test** | [Sauce Demo (Swag Labs)](https://www.saucedemo.com/), a demo online store by Sauce Labs |
| **Owner** | Maria Jose Ospina |
| **Last updated** | 2026-11-26 |
| **Related documents** | [Test plan](test-plan.md) · [Test cases](test-cases.md) · [Defects](defects.md) |

This document explains **how** the store is tested and **why**. The [test plan](test-plan.md) describes **what** is tested.

---

## 1. Objectives

1. Confirm that a customer can complete the shopping journey: log in, find products, fill the cart and place an order.
2. Protect **money accuracy**: prices, item totals, tax and totals are right and shown correctly.
3. Protect **customer data**: one customer never sees another customer's cart or pages without logging in.
4. Find, document and track defects, each with evidence and an automated scenario that reproduces it.
5. Keep the scenarios readable for people who do not write code, so they also work as living documentation.

## 2. Test level and approach

Sauce Demo has no public API, so testing is done **end to end through the browser** (black box). Unit and API testing are out of scope.

- **BDD with Gherkin:** every behavior is written as a scenario in business language (`Given / When / Then`).
- **Screenplay pattern:** an actor performs **tasks** (log in, add to cart, check out) and asks **questions** (what the cart shows, the order totals). Locators live apart, in `ui` classes, so a change in the page touches one place.
- **Readable reports:** Serenity BDD turns each run into a report with every step and a screenshot.

## 3. Risk-based priorities

| Priority | Area | Main risks |
|---|---|---|
| **Critical** | Login, add to cart, checkout, order confirmation, prices and totals | The customer cannot buy, pays a wrong amount or sees someone else's data |
| **High** | Sorting, removing products, required checkout details, product details | The customer buys the wrong thing or gives incomplete details |
| **Medium** | Navigation, reset, empty states, secondary validation | A confusing experience, with no money or data at risk |

## 4. Test design techniques

- **Positive, negative and boundary cases** for every form: valid data, each required field empty, all fields empty, values made only of spaces.
- **Equivalence classes of users:** the store offers demo users with different behavior (`standard_user`, `locked_out_user`, `problem_user`, `error_user`, `visual_user`, `performance_glitch_user`); each one is tested as its own class.
- **Calculation checks:** the item total must equal the sum of the listed prices, the tax 8% of it and the total their sum, compared as the customer sees them (to two decimals).
- **State and session checks:** the cart across pages, after a reset and after logging out.
- **Data-driven scenarios:** Scenario Outlines for repeated checks (users, sort orders, required fields) and a catalog file, `src/test/resources/data/products.csv`, as the single source of truth for products and prices.

## 5. Test data

- The demo users and their password are public test data shown on the login page (`DemoUser`).
- Product names and prices come from `data/products.csv`; checkout details from `Customer.aValidCustomer()`.
- Every scenario starts with a new browser, so carts and sessions never leak between scenarios.

## 6. Environments and browsers

| Item | Value |
|---|---|
| Application | Public site, https://www.saucedemo.com/ |
| Local runs | Chrome by default; `-Dwebdriver.driver=firefox`, or `-Dwebdriver.driver=edge -Denvironment=edge` |
| CI | GitHub Actions, Ubuntu, headless **Chrome, Firefox and Edge** in parallel jobs |

## 7. Tools

| Need | Tool |
|---|---|
| Language and build | Java 17, Maven |
| Browser automation | Selenium WebDriver 4 (driver downloaded by Selenium Manager) |
| Test design and reports | Serenity BDD with the Screenplay pattern |
| Scenarios | Cucumber with Gherkin, on the JUnit 5 Platform |
| CI | GitHub Actions with a browser matrix |
| IDE | IntelliJ IDEA |

## 8. Known defects and the pipeline

- A scenario that exposes an open defect is tagged `@known-defect` and the defect id (`@BUG-010`), and is skipped by default (`cucumber.filter.tags=not @known-defect`), so the pipeline stays green while the defect stays documented.
- They run on demand with `mvn clean verify -Dcucumber.filter.tags="@known-defect"` to check whether a defect was fixed; a fixed defect means removing the tag.

## 9. Defect management

- Each defect has an id, severity, priority, steps to reproduce, expected and actual results and, when useful, notes on the cause.
- **Critical:** the customer cannot buy, pays a wrong amount or sees another customer's data. **High:** a main flow gives a wrong result. **Medium:** wrong but low-impact behavior.
- Defects planted on purpose in the special demo users are reported like any other, and the reports say so. Defects found with `standard_user` are marked as such, because they affect every customer.

## 10. Entry and exit criteria

**Entry:** the site answers, the demo users can log in and the project compiles.

**Exit:**
- Every scenario outside `@known-defect` passes in CI on Chrome, Firefox and Edge.
- Every failing check is either fixed in the scenarios or documented as a defect with a `@known-defect` scenario.
- Test cases, defects and the README are up to date.

## 11. Out of scope

- API, performance, load, security scanning and accessibility audits.
- Mobile browsers and screen sizes.
- Visual comparison of screenshots (the visual defects of `visual_user` are checked through prices, not pixels).
