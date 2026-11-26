# Test Cases

Each test case is automated as a Cucumber scenario. Feature files live in `src/test/resources/features`.

**Priority:** Critical (blocks buying or exposes the store) · High (wrong result in a main flow) · Medium (secondary behavior).

## Authentication · Login

Feature file: `authentication/login.feature`

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-AUTH-01 | A standard user logs in and sees the products page | Critical | Smoke, positive | A standard user logs in |
| TC-AUTH-02 | `problem_user` can log in | High | Positive | Every active demo user can log in: problem_user |
| TC-AUTH-03 | `performance_glitch_user` can log in (slow on purpose) | High | Positive | Every active demo user can log in: performance_glitch_user |
| TC-AUTH-04 | `error_user` can log in | High | Positive | Every active demo user can log in: error_user |
| TC-AUTH-05 | `visual_user` can log in | High | Positive | Every active demo user can log in: visual_user |
| TC-AUTH-06 | A locked-out user is rejected with "Sorry, this user has been locked out." | Critical | Smoke, negative | A locked-out user cannot log in |
| TC-AUTH-07 | A wrong password is rejected | Critical | Negative | Login is rejected: wrong password |
| TC-AUTH-08 | An unknown username is rejected | Critical | Negative | Login is rejected: unknown username |
| TC-AUTH-09 | An empty username shows "Username is required" | High | Negative, validation | Login is rejected: empty username |
| TC-AUTH-10 | An empty password shows "Password is required" | High | Negative, validation | Login is rejected: empty password |
| TC-AUTH-11 | An empty form shows "Username is required" first | Medium | Negative, validation | Login is rejected: both fields empty |
| TC-AUTH-12 | Usernames are case-sensitive: `Standard_User` is rejected | Medium | Negative | Login is rejected: username case |

## Authentication · Logout and protected pages

Feature file: `authentication/logout.feature`

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-AUTH-13 | A logged-in customer logs out from the menu and returns to the login form | Critical | Smoke, positive | A logged-in customer logs out |
| TC-AUTH-14 | After logging out, opening the products page by its address shows the login error | Critical | Negative, security | The products page is not available after logging out |
| TC-AUTH-15 | Without logging in, opening the products page by its address shows the login error | Critical | Negative, security | The products page is not available without logging in |

## Product catalog

Feature file: `catalog/products.feature`

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-CAT-01 | The catalog shows the 6 products of the store, each with its price | Critical | Smoke, positive | The catalog shows every product with its price |
| TC-CAT-02 | Products are listed by name from A to Z by default | High | Positive | Products are listed by name from A to Z by default |
| TC-CAT-03 | Opening "Sauce Labs Backpack" shows its name, price and description | Critical | Positive | The details page shows the product that was opened: Sauce Labs Backpack |
| TC-CAT-04 | Opening "Sauce Labs Fleece Jacket" shows its name, price and description | Critical | Positive | … Sauce Labs Fleece Jacket |
| TC-CAT-05 | Opening "Test.allTheThings() T-Shirt (Red)" shows its name, price and description (special characters in the name) | High | Positive | … Test.allTheThings() T-Shirt (Red) |
| TC-CAT-06 | "Back to products" returns from a product to the catalog | Medium | Positive, navigation | A customer goes back from a product to the catalog |
| TC-CAT-07 | Every product shows its own image, with no broken images | High | Positive | Every product shows its own image |

## Sorting

Feature file: `catalog/sorting.feature`

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-SORT-01 | Sorting by name A to Z lists the names in alphabetical order | High | Smoke, positive | Products can be sorted by name A to Z |
| TC-SORT-02 | Sorting by name Z to A lists the names in reverse alphabetical order | High | Smoke, positive | Products can be sorted by name Z to A |
| TC-SORT-03 | Sorting by price low to high lists the prices in ascending order | High | Smoke, positive | Products can be sorted by price low to high |
| TC-SORT-04 | Sorting by price high to low lists the prices in descending order | High | Smoke, positive | Products can be sorted by price high to low |

## Catalog with special demo users (known defects)

Feature file: `catalog/special-users.feature` · tag `@known-defect`, excluded from the default run.

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-CAT-08 | Sorting works for `problem_user` | High | Negative, known defect | Sorting works for problem_user · ❌ fails: [BUG-001](defects.md#bug-001--sorting-does-not-change-the-order-of-the-products) |
| TC-CAT-09 | `problem_user` sees the right image for every product | High | Negative, known defect | problem_user sees the image of every product · ❌ fails: [BUG-002](defects.md#bug-002--every-product-shows-the-same-broken-image) |
| TC-CAT-10 | `problem_user` opens the product that was clicked | Critical | Negative, known defect | problem_user opens the product that was clicked · ❌ fails: [BUG-003](defects.md#bug-003--opening-a-product-shows-a-different-product) |
| TC-SORT-05 | Sorting works for `error_user` | High | Negative, known defect | Sorting works for error_user · ❌ fails: [BUG-004](defects.md#bug-004--sorting-shows-a-sorting-is-broken-alert) |
| TC-CAT-11 | `visual_user` sees the real prices | Critical | Negative, known defect | visual_user sees the real prices · ❌ fails: [BUG-005](defects.md#bug-005--the-catalog-shows-wrong-prices) |

## Shopping cart

Feature file: `cart/cart.feature`

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-CART-01 | Adding a product shows 1 on the cart badge and changes its button to "Remove" | Critical | Smoke, positive | Adding a product updates the cart badge and the button |
| TC-CART-02 | The cart lists every product added, with its price and a quantity of 1 | Critical | Positive | The cart shows every product added, with its price |
| TC-CART-03 | Removing a product from the products page updates the badge and the button | High | Positive | Removing a product from the products page |
| TC-CART-04 | Removing a product from the cart page leaves only the other products | Critical | Positive | Removing a product from the cart page |
| TC-CART-05 | The cart keeps its products after "Continue Shopping" | High | Positive, navigation | The cart keeps its products while the customer keeps shopping |
| TC-CART-06 | A new customer starts with an empty cart and no badge | Medium | Positive | A new customer starts with an empty cart |
| TC-CART-07 | "Reset App State" empties the cart and restores the "Add to cart" buttons | High | Positive | Resetting the app state empties the cart and restores the buttons · ❌ fails: [BUG-011](defects.md#bug-011--after-reset-app-state-the-products-still-show-remove) |
| TC-CART-08 | After logging out, the next customer on the same browser does not see the previous cart | Critical | Negative, privacy | The cart of one customer is not shown to the next customer on the same browser · ❌ fails: [BUG-010](defects.md#bug-010--the-cart-of-one-customer-is-shown-to-the-next-customer-on-the-same-browser) |

## Cart with special demo users (known defects)

Feature file: `cart/cart-special-users.feature` · tag `@known-defect`, excluded from the default run.

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-CART-09 | `problem_user` can add the Sauce Labs Bolt T-Shirt | Critical | Negative, known defect | problem_user can add the Bolt T-Shirt to the cart · ❌ fails: [BUG-006](defects.md#bug-006--problem_user-cannot-add-some-products-to-the-cart) |
| TC-CART-10 | `problem_user` can remove the Sauce Labs Backpack | High | Negative, known defect | problem_user can remove the Backpack from the cart · ❌ fails: [BUG-007](defects.md#bug-007--problem_user-cannot-remove-some-products-from-the-cart) |
| TC-CART-11 | `error_user` can add the Sauce Labs Fleece Jacket | Critical | Negative, known defect | error_user can add the Fleece Jacket to the cart · ❌ fails: [BUG-008](defects.md#bug-008--error_user-cannot-add-some-products-to-the-cart) |
| TC-CART-12 | `error_user` can remove the Sauce Labs Bike Light | High | Negative, known defect | error_user can remove the Bike Light from the cart · ❌ fails: [BUG-009](defects.md#bug-009--error_user-cannot-remove-some-products-from-the-cart) |

## Checkout

Feature file: `checkout/checkout.feature` · tax is 8% of the item total.

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-CHK-01 | Buying one product shows the right products and totals and ends with "Thank you for your order!" and an empty cart | Critical | Smoke, end-to-end | A customer buys one product |
| TC-CHK-02 | With several products, the item total is the sum of the prices, the tax is 8% and the total adds up | Critical | Positive, calculation | The order totals add up for several products |
| TC-CHK-03 | A missing first name shows "Error: First Name is required" | High | Negative, validation | Every customer detail is required: missing first name |
| TC-CHK-04 | A missing last name shows "Error: Last Name is required" | High | Negative, validation | … missing last name |
| TC-CHK-05 | A missing postal code shows "Error: Postal Code is required" | High | Negative, validation | … missing postal code |
| TC-CHK-06 | An empty form shows the first-name error first | Medium | Negative, validation | … all fields missing |
| TC-CHK-07 | Cancelling on the information step returns to the cart with its products | Medium | Positive, navigation | Cancelling on the information step returns to the cart with its products |
| TC-CHK-08 | Cancelling on the overview returns to the products and keeps the cart | Medium | Positive, navigation | Cancelling on the overview returns to the products and keeps the cart |
| TC-CHK-09 | "Back Home" after the order returns to the products with an empty cart | Medium | Positive, navigation | After the order, "Back Home" returns to the products with an empty cart |
| TC-CHK-10 | Customer details made only of spaces are rejected | High | Negative, validation | Customer details made only of spaces are rejected · ❌ fails: [BUG-014](defects.md#bug-014--checkout-accepts-customer-details-made-only-of-spaces) |
| TC-CHK-11 | The item total is shown with two decimals (Bike Light + Fleece Jacket = $59.98) | High | Positive, calculation | The item total is shown with two decimals · ❌ fails: [BUG-015](defects.md#bug-015--the-item-total-shows-floating-point-noise-instead-of-two-decimals) |

## Checkout with special demo users (known defects)

Feature file: `checkout/checkout-special-users.feature` · tag `@known-defect`, excluded from the default run.

| ID | Test case | Priority | Type | Scenario |
|---|---|---|---|---|
| TC-CHK-12 | `problem_user` can enter the last name and reach the overview | Critical | Negative, known defect | problem_user can enter the last name · ❌ fails: [BUG-012](defects.md#bug-012--problem_user-cannot-enter-the-last-name-at-checkout) |
| TC-CHK-13 | `error_user` can finish the order | Critical | Negative, known defect | error_user can finish the order · ❌ fails: [BUG-013](defects.md#bug-013--error_user-cannot-finish-the-order) |
