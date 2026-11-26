@catalog @known-defect
Feature: Catalog with the demo users that have known issues
  Sauce Demo includes users with deliberate defects. These scenarios describe the expected
  behavior, so they fail while the defects exist. They are excluded from the default run;
  run them with: mvn clean verify -Dcucumber.filter.tags="@known-defect"

  @BUG-001
  Scenario: Sorting works for problem_user
    Given Maria has logged in as "problem_user"
    When she sorts the products by price low to high
    Then the products should be listed by price low to high

  @BUG-002
  Scenario: problem_user sees the image of every product
    Given Maria has logged in as "problem_user"
    Then every product should show its own image

  @BUG-003
  Scenario: problem_user opens the product that was clicked
    Given Maria has logged in as "problem_user"
    When she opens the product "Sauce Labs Backpack"
    Then she should see the details of "Sauce Labs Backpack" with the price "$29.99"

  @BUG-004
  Scenario: Sorting works for error_user
    Given Maria has logged in as "error_user"
    When she sorts the products by name Z to A
    Then the products should be listed by name Z to A

  @BUG-005
  Scenario: visual_user sees the real prices
    Given Maria has logged in as "visual_user"
    Then she should see these products and prices:
      | name                              | price |
      | Sauce Labs Backpack               | 29.99 |
      | Sauce Labs Bike Light             | 9.99  |
      | Sauce Labs Bolt T-Shirt           | 15.99 |
      | Sauce Labs Fleece Jacket          | 49.99 |
      | Sauce Labs Onesie                 | 7.99  |
      | Test.allTheThings() T-Shirt (Red) | 15.99 |
