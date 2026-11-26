# Defect Reports

Defects found while testing [Sauce Demo](https://www.saucedemo.com/).

> **Note:** Sauce Demo plants these defects on purpose in some demo users, so testers can practice finding them.
> They are reported here as they would be in a real project: reproduced, with evidence, and with an automated
> scenario that exposes each one. Those scenarios are tagged `@known-defect` and skipped by default; run them with
> `mvn clean verify -Dcucumber.filter.tags="@known-defect"`.

| ID | Defect | User | Severity | Status |
|---|---|---|---|---|
| [BUG-003](#bug-003--opening-a-product-shows-a-different-product) | Opening a product shows a different product | `problem_user` | **Critical** | Open |
| [BUG-005](#bug-005--the-catalog-shows-wrong-prices) | The catalog shows wrong prices | `visual_user` | **Critical** | Open |
| [BUG-001](#bug-001--sorting-does-not-change-the-order-of-the-products) | Sorting does not change the order of the products | `problem_user` | High | Open |
| [BUG-004](#bug-004--sorting-shows-a-sorting-is-broken-alert) | Sorting shows a "Sorting is broken!" alert | `error_user` | High | Open |
| [BUG-002](#bug-002--every-product-shows-the-same-broken-image) | Every product shows the same broken image | `problem_user` | Medium | Open |

---

## BUG-001 · Sorting does not change the order of the products

| Field | Value |
|---|---|
| **Severity** | High: customers cannot find the cheapest or most expensive products |
| **Priority** | High |
| **Area** | Product catalog · sorting |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `catalog/special-users.feature` · *Sorting works for problem_user* (`@BUG-001`) |
| **Related test cases** | TC-CAT-08 |

**Steps to reproduce**

1. Log in as `problem_user`.
2. Choose **Price (low to high)** in the sort drop-down.

**Expected result**

The products are listed from the lowest to the highest price: 7.99, 9.99, 15.99, 15.99, 29.99, 49.99.

**Actual result**

The order does not change: 29.99, 9.99, 15.99, 49.99, 7.99, 15.99.

---

## BUG-002 · Every product shows the same broken image

| Field | Value |
|---|---|
| **Severity** | Medium: customers cannot see what they are buying |
| **Priority** | Medium |
| **Area** | Product catalog · images |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `catalog/special-users.feature` · *problem_user sees the image of every product* (`@BUG-002`) |
| **Related test cases** | TC-CAT-09 |

**Steps to reproduce**

1. Log in as `problem_user` and look at the products page.

**Expected result**

Each of the 6 products shows its own picture.

**Actual result**

All 6 products show the same image, `https://www.saucedemo.com/assets/sl-404-Cq1a9k9X.jpg`, a "page not found" picture.

---

## BUG-003 · Opening a product shows a different product

| Field | Value |
|---|---|
| **Severity** | Critical: a customer can add or buy a product they did not choose |
| **Priority** | Highest |
| **Area** | Product catalog · product details |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `catalog/special-users.feature` · *problem_user opens the product that was clicked* (`@BUG-003`) |
| **Related test cases** | TC-CAT-10 |

**Steps to reproduce**

1. Log in as `problem_user`.
2. Click the name **Sauce Labs Backpack**.

**Expected result**

The details page of **Sauce Labs Backpack** ($29.99).

**Actual result**

The details page of **Sauce Labs Fleece Jacket** ($49.99): the link points to the next product id.

---

## BUG-004 · Sorting shows a "Sorting is broken!" alert

| Field | Value |
|---|---|
| **Severity** | High: sorting is unusable and the customer sees an internal error |
| **Priority** | High |
| **Area** | Product catalog · sorting |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `catalog/special-users.feature` · *Sorting works for error_user* (`@BUG-004`) |
| **Related test cases** | TC-SORT-05 |

**Steps to reproduce**

1. Log in as `error_user`.
2. Choose **Name (Z to A)** in the sort drop-down.

**Expected result**

The products are listed by name from Z to A.

**Actual result**

A browser alert says *"Sorting is broken! This error has been reported to Backtrace."* and the order does not change.

---

## BUG-005 · The catalog shows wrong prices

| Field | Value |
|---|---|
| **Severity** | Critical: customers see prices that are not the real ones |
| **Priority** | Highest |
| **Area** | Product catalog · prices |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `catalog/special-users.feature` · *visual_user sees the real prices* (`@BUG-005`) |
| **Related test cases** | TC-CAT-11 |

**Steps to reproduce**

1. Log in as `visual_user` and look at the price of **Sauce Labs Backpack**.

**Expected result**

$29.99, the same price that every other user sees.

**Actual result**

$69.74. The prices change on every visit, so the amount is different each time.

**Impact**

- A customer can decide to buy, or not, based on a wrong price; if the cart and checkout use the real price, the total will not match what was shown.
