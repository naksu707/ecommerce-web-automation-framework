# Defect Reports

Defects found while testing [Sauce Demo](https://www.saucedemo.com/).

> **Note:** Sauce Demo plants most of these defects on purpose in some demo users (`problem_user`, `error_user`,
> `visual_user`), so testers can practice finding them. BUG-010, BUG-011, BUG-014 and BUG-015 are different: they
> happen with `standard_user`. All of them are reported as they would be in a real project: reproduced, with evidence, and
> with an automated scenario that exposes each one. Those scenarios are tagged `@known-defect` and skipped by default; run them with
> `mvn clean verify -Dcucumber.filter.tags="@known-defect"`.

| ID | Defect | User | Severity | Status |
|---|---|---|---|---|
| [BUG-010](#bug-010--the-cart-of-one-customer-is-shown-to-the-next-customer-on-the-same-browser) | The cart of one customer is shown to the next customer on the same browser | `standard_user` | **Critical** | Open |
| [BUG-003](#bug-003--opening-a-product-shows-a-different-product) | Opening a product shows a different product | `problem_user` | **Critical** | Open |
| [BUG-005](#bug-005--the-catalog-shows-wrong-prices) | The catalog shows wrong prices | `visual_user` | **Critical** | Open |
| [BUG-012](#bug-012--problem_user-cannot-enter-the-last-name-at-checkout) | problem_user cannot enter the last name at checkout | `problem_user` | **Critical** | Open |
| [BUG-013](#bug-013--error_user-cannot-finish-the-order) | error_user cannot finish the order | `error_user` | **Critical** | Open |
| [BUG-006](#bug-006--problem_user-cannot-add-some-products-to-the-cart) | problem_user cannot add some products to the cart | `problem_user` | **Critical** | Open |
| [BUG-008](#bug-008--error_user-cannot-add-some-products-to-the-cart) | error_user cannot add some products to the cart | `error_user` | **Critical** | Open |
| [BUG-015](#bug-015--the-item-total-shows-floating-point-noise-instead-of-two-decimals) | The item total shows floating-point noise instead of two decimals | `standard_user` | High | Open |
| [BUG-001](#bug-001--sorting-does-not-change-the-order-of-the-products) | Sorting does not change the order of the products | `problem_user` | High | Open |
| [BUG-004](#bug-004--sorting-shows-a-sorting-is-broken-alert) | Sorting shows a "Sorting is broken!" alert | `error_user` | High | Open |
| [BUG-007](#bug-007--problem_user-cannot-remove-some-products-from-the-cart) | problem_user cannot remove some products from the cart | `problem_user` | High | Open |
| [BUG-009](#bug-009--error_user-cannot-remove-some-products-from-the-cart) | error_user cannot remove some products from the cart | `error_user` | High | Open |
| [BUG-014](#bug-014--checkout-accepts-customer-details-made-only-of-spaces) | Checkout accepts customer details made only of spaces | `standard_user` | Medium | Open |
| [BUG-011](#bug-011--after-reset-app-state-the-products-still-show-remove) | After "Reset App State", the products still show "Remove" | `standard_user` | Medium | Open |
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

---

## BUG-006 · problem_user cannot add some products to the cart

| Field | Value |
|---|---|
| **Severity** | Critical: some products cannot be bought at all |
| **Priority** | Highest |
| **Area** | Shopping cart · add to cart |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `cart/cart-special-users.feature` · *problem_user can add the Bolt T-Shirt to the cart* (`@BUG-006`) |
| **Related test cases** | TC-CART-09 |

**Steps to reproduce**

1. Log in as `problem_user`.
2. Click **Add to cart** for **Sauce Labs Bolt T-Shirt**.

**Expected result**

The cart badge shows 1 and the button changes to "Remove".

**Actual result**

Nothing happens: no badge and the button still says "Add to cart".

**Notes**

- It affects every product with an odd id in the store: Sauce Labs Bolt T-Shirt, Test.allTheThings() T-Shirt (Red) and Sauce Labs Fleece Jacket.

---

## BUG-007 · problem_user cannot remove some products from the cart

| Field | Value |
|---|---|
| **Severity** | High: the customer cannot change their order and may pay for something they do not want |
| **Priority** | High |
| **Area** | Shopping cart · remove from cart |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `cart/cart-special-users.feature` · *problem_user can remove the Backpack from the cart* (`@BUG-007`) |
| **Related test cases** | TC-CART-10 |

**Steps to reproduce**

1. Log in as `problem_user` and add **Sauce Labs Backpack** to the cart.
2. Click **Remove** for the Backpack.

**Expected result**

The product leaves the cart and the badge disappears.

**Actual result**

Nothing happens: the badge still shows 1.

**Notes**

- It affects every product with an even id: Sauce Labs Bike Light, Sauce Labs Onesie and Sauce Labs Backpack.

---

## BUG-008 · error_user cannot add some products to the cart

| Field | Value |
|---|---|
| **Severity** | Critical: some products cannot be bought at all |
| **Priority** | Highest |
| **Area** | Shopping cart · add to cart |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `cart/cart-special-users.feature` · *error_user can add the Fleece Jacket to the cart* (`@BUG-008`) |
| **Related test cases** | TC-CART-11 |

**Steps to reproduce**

1. Log in as `error_user`.
2. Click **Add to cart** for **Sauce Labs Fleece Jacket**.

**Expected result**

The cart badge shows 1.

**Actual result**

The page throws a JavaScript error ("Failed to add item to the cart.") and the product is not added.

**Notes**

- Same products as BUG-006 (odd ids); the difference is that the error is reported to the error tracker instead of failing silently.

---

## BUG-009 · error_user cannot remove some products from the cart

| Field | Value |
|---|---|
| **Severity** | High: the customer cannot change their order |
| **Priority** | High |
| **Area** | Shopping cart · remove from cart |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `cart/cart-special-users.feature` · *error_user can remove the Bike Light from the cart* (`@BUG-009`) |
| **Related test cases** | TC-CART-12 |

**Steps to reproduce**

1. Log in as `error_user` and add **Sauce Labs Bike Light** to the cart.
2. Click **Remove** for the Bike Light.

**Expected result**

The product leaves the cart and the badge disappears.

**Actual result**

The page throws a JavaScript error ("Failed to remove item from cart.") and the product stays in the cart.

---

## BUG-010 · The cart of one customer is shown to the next customer on the same browser

| Field | Value |
|---|---|
| **Severity** | Critical: a customer sees, and could buy, what another customer chose (privacy issue on shared computers) |
| **Priority** | Highest |
| **Area** | Shopping cart · session |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `cart/cart.feature` · *The cart of one customer is not shown to the next customer on the same browser* (`@BUG-010`) |
| **Related test cases** | TC-CART-08 |

**Steps to reproduce**

1. Log in as `standard_user` and add **Sauce Labs Backpack** to the cart.
2. Log out from the menu.
3. Log in as `visual_user` (or any other user) and open the cart.

**Expected result**

The cart of `visual_user` is empty.

**Actual result**

The cart of `visual_user` contains **Sauce Labs Backpack**, added by the previous customer.

**Notes**

- The cart is stored in the browser (`localStorage`, key `cart-contents`) and logout only removes the session cookie, so the cart survives the logout and belongs to whoever logs in next.
- Not one of the deliberate defects of the demo users: it happens with `standard_user`.

---

## BUG-011 · After "Reset App State", the products still show "Remove"

| Field | Value |
|---|---|
| **Severity** | Medium: the cart is empty but the page says the products are in it, so the next click does nothing visible |
| **Priority** | Medium |
| **Area** | Shopping cart · reset app state |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `cart/cart.feature` · *Resetting the app state empties the cart and restores the buttons* (`@BUG-011`) |
| **Related test cases** | TC-CART-07 |

**Steps to reproduce**

1. Log in as `standard_user` and add **Sauce Labs Backpack** to the cart.
2. Open the menu and click **Reset App State**.

**Expected result**

The cart badge disappears and the button of the Backpack says "Add to cart" again.

**Actual result**

The badge disappears, but the button still says **"Remove"** until the page is reloaded.

**Notes**

- Reset clears the stored cart, but each product button keeps its own state, so the page shows stale information.
- Not one of the deliberate defects of the demo users: it happens with `standard_user`.

---

## BUG-012 · problem_user cannot enter the last name at checkout

| Field | Value |
|---|---|
| **Severity** | Critical: the customer cannot place any order |
| **Priority** | Highest |
| **Area** | Checkout · customer information |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `checkout/checkout-special-users.feature` · *problem_user can enter the last name* (`@BUG-012`) |
| **Related test cases** | TC-CHK-12 |

**Steps to reproduce**

1. Log in as `problem_user`, add **Sauce Labs Backpack** to the cart and open the cart.
2. Click **Checkout**.
3. Type `Maria` as first name, `Ospina` as last name and `76001` as postal code, and click **Continue**.

**Expected result**

The order overview opens.

**Actual result**

Typing in the last-name field replaces the first name and leaves the last name empty, so the page shows *"Error: Last Name is required"* and the order cannot continue.

---

## BUG-013 · error_user cannot finish the order

| Field | Value |
|---|---|
| **Severity** | Critical: the order is never placed |
| **Priority** | Highest |
| **Area** | Checkout · finish |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `checkout/checkout-special-users.feature` · *error_user can finish the order* (`@BUG-013`) |
| **Related test cases** | TC-CHK-13 |

**Steps to reproduce**

1. Log in as `error_user`, add **Sauce Labs Backpack** to the cart and start the checkout.
2. Enter valid customer details and click **Continue**.
3. Click **Finish**.

**Expected result**

The confirmation page shows *"Thank you for your order!"*.

**Actual result**

Nothing happens: clicking **Finish** throws a JavaScript error and the page stays on the overview.

**Notes**

- The last-name field also throws an error while typing for this user, and the form lets the order continue without a last name.

---

## BUG-014 · Checkout accepts customer details made only of spaces

| Field | Value |
|---|---|
| **Severity** | Medium: orders can be placed without a real name or postal code, so they cannot be shipped |
| **Priority** | Medium |
| **Area** | Checkout · customer information · validation |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `checkout/checkout.feature` · *Customer details made only of spaces are rejected* (`@BUG-014`) |
| **Related test cases** | TC-CHK-10 |

**Steps to reproduce**

1. Log in as `standard_user`, add a product to the cart and start the checkout.
2. Type three spaces in **First Name**, **Last Name** and **Zip/Postal Code**, and click **Continue**.

**Expected result**

*"Error: First Name is required"*, as with an empty field.

**Actual result**

No error: the order overview opens and the order can be placed.

**Notes**

- The form only checks that each field is not empty; it does not trim the spaces first.
- Not one of the deliberate defects of the demo users: it happens with `standard_user`.

---

## BUG-015 · The item total shows floating-point noise instead of two decimals

| Field | Value |
|---|---|
| **Severity** | High: the customer sees a wrong-looking amount in the money summary of the order |
| **Priority** | High |
| **Area** | Checkout · order overview · totals |
| **Environment** | https://www.saucedemo.com/ · Chrome 155 · found 2026-11-26 |
| **Automated scenario** | `checkout/checkout.feature` · *The item total is shown with two decimals* (`@BUG-015`) |
| **Related test cases** | TC-CHK-11 |

**Steps to reproduce**

1. Log in as `standard_user` and add **Sauce Labs Bike Light** ($9.99) and **Sauce Labs Fleece Jacket** ($49.99) to the cart.
2. Start the checkout, enter valid details and click **Continue**.

**Expected result**

*"Item total: $59.98"*, *"Tax: $4.80"*, *"Total: $64.78"*.

**Actual result**

*"Item total: $59.980000000000004"*. Tax and total are right, because they are rounded.

**Notes**

- The item total is the sum of the prices as binary floating-point numbers and is shown without rounding. Other combinations show the same problem, for example the Fleece Jacket with the Onesie ($57.980000000000004).
- Money amounts should be calculated with decimal types or in cents, and always formatted with two decimals.
- Not one of the deliberate defects of the demo users: it happens with `standard_user`.
