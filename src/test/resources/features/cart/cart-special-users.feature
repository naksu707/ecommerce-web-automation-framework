@cart @known-defect
Feature: Cart with the demo users that have known issues
  problem_user and error_user cannot add or remove some products. These scenarios describe
  the expected behavior, so they fail while the defects exist. They are skipped by default;
  run them with: mvn clean verify -Dcucumber.filter.tags="@known-defect"

  @BUG-006
  Scenario: problem_user can add the Bolt T-Shirt to the cart
    Given Maria has logged in as "problem_user"
    When she adds "Sauce Labs Bolt T-Shirt" to the cart
    Then the cart badge should show 1

  @BUG-007
  Scenario: problem_user can remove the Backpack from the cart
    Given Maria has logged in as "problem_user"
    And she adds "Sauce Labs Backpack" to the cart
    When she removes "Sauce Labs Backpack" from the cart
    Then the cart badge should not be shown

  @BUG-008
  Scenario: error_user can add the Fleece Jacket to the cart
    Given Maria has logged in as "error_user"
    When she adds "Sauce Labs Fleece Jacket" to the cart
    Then the cart badge should show 1

  @BUG-009
  Scenario: error_user can remove the Bike Light from the cart
    Given Maria has logged in as "error_user"
    And she adds "Sauce Labs Bike Light" to the cart
    When she removes "Sauce Labs Bike Light" from the cart
    Then the cart badge should not be shown
