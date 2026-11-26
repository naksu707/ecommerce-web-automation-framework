# Test Plan · E-commerce Web Automation Framework

| | |
|---|---|
| **Application under test** | [Sauce Demo (Swag Labs)](https://www.saucedemo.com/), a demo online store by Sauce Labs |
| **Owner** | Maria Jose Ospina |
| **Last updated** | 2026-11-26 |
| **Related documents** | [Test strategy](test-strategy.md) · [Test cases](test-cases.md) · [Defects](defects.md) |

---

## 1. Scope

### In scope

| Area | Feature files | Test cases |
|---|---|---|
| Login, logout and protected pages | `authentication/login.feature`, `authentication/logout.feature` | TC-AUTH-01 to TC-AUTH-15 |
| Product catalog and product details | `catalog/products.feature` | TC-CAT-01 to TC-CAT-07 |
| Sorting | `catalog/sorting.feature` | TC-SORT-01 to TC-SORT-04 |
| Shopping cart | `cart/cart.feature` | TC-CART-01 to TC-CART-08 |
| Checkout and end-to-end purchase | `checkout/checkout.feature` | TC-CHK-01 to TC-CHK-11 |
| Special demo users (known defects) | `catalog/special-users.feature`, `cart/cart-special-users.feature`, `checkout/checkout-special-users.feature` | TC-CAT-08 to TC-CAT-11, TC-SORT-05, TC-CART-09 to TC-CART-12, TC-CHK-12, TC-CHK-13 |

The full list, with priorities and the scenario for each case, is in **[test-cases.md](test-cases.md)**.

### Out of scope

- The "About" link, the footer and the social links.
- API, performance, security scanning and accessibility.
- Mobile browsers and screen sizes.

## 2. Approach

Testing follows the [test strategy](test-strategy.md): Gherkin scenarios automated with Serenity BDD and the Screenplay pattern, run through the browser, prioritized by risk, with positive, negative and calculation checks.

## 3. Test environment

| Item | Value |
|---|---|
| Application | https://www.saucedemo.com/ |
| Browsers in CI | Chrome, Firefox and Edge (headless, one job each) |
| Runner | GitHub Actions, `ubuntu-latest` |
| Java | 17 (Temurin) |

## 4. Phases and status

| Phase | Content | Status |
|---|---|---|
| Phase 1 | Framework core, CI and authentication | ✅ Done |
| Phase 2 | Product catalog, details and sorting | ✅ Done |
| Phase 3 | Shopping cart | ✅ Done |
| Phase 4 | Checkout and end-to-end purchase | ✅ Done |
| Phase 5 | Cross-browser CI (Chrome, Firefox, Edge), catalog test data file, strategy and plan | ✅ Done |

## 5. Deliverables

- The automated scenarios (this repository).
- A Serenity report for every CI run and browser (artifact `serenity-report-<browser>`).
- [Test cases](test-cases.md) with traceability to the scenarios.
- [Defect reports](defects.md).
- This plan and the [test strategy](test-strategy.md).

## 6. Entry and exit criteria

**Entry**
- The site answers and `standard_user` can log in.

**Exit**
- Every scenario outside `@known-defect` passes in CI on every browser of the matrix.
- Every open defect is documented and has a `@known-defect` scenario that reproduces it.

## 7. Risks and mitigations

| Risk | Impact | Mitigation |
|---|---|---|
| The public site changes its pages or data | Scenarios fail without a real defect | Locators use the store's `data-test` attributes; products and prices live in one data file |
| Chrome and Edge show a "change your password" pop-up after logging in with the public password | The pop-up blocks the page | Incognito/InPrivate and the password-leak detection is turned off in `serenity.conf` |
| Browser differences | A scenario passes in one browser and fails in another | The CI matrix runs every scenario in Chrome, Firefox and Edge |
| `performance_glitch_user` is slow on purpose | False timeouts | The login check waits up to 15 seconds |
| Defects planted in the demo users | Red pipeline | Those scenarios are tagged `@known-defect` and skipped by default |

## 8. Results summary

The suite has **56 automated scenarios** (41 run by default and 15 that expose known defects), covering **56 documented test cases**. Testing found **15 defects, 6 of them Critical**, all documented in [defects.md](defects.md).

Four of them happen with the standard user, so they would affect every customer:

- **BUG-010:** the cart of one customer is shown to the next customer on the same browser.
- **BUG-015:** the item total shows $59.980000000000004 instead of $59.98.
- **BUG-014:** checkout accepts customer details made only of spaces.
- **BUG-011:** after "Reset App State", the products still show "Remove".
