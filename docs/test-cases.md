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
