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
