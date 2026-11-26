@checkout @known-defect
Feature: Checkout with the demo users that have known issues
  These scenarios describe the expected behavior, so they fail while the defects exist.
  They are skipped by default; run them with: mvn clean verify -Dcucumber.filter.tags="@known-defect"

  @BUG-012
  Scenario: problem_user can enter the last name
    Given Maria has logged in as "problem_user"
    And she has these products in the cart:
      | Sauce Labs Backpack |
    When she starts the checkout
    And she enters valid customer details
    Then she should see the order overview

  @BUG-013
  Scenario: error_user can finish the order
    Given Maria has logged in as "error_user"
    And she has these products in the cart:
      | Sauce Labs Backpack |
    When she starts the checkout
    And she enters valid customer details
    And she finishes the order
    Then she should see the order confirmation "Thank you for your order!"
