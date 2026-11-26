@cart
Feature: Shopping cart
  Customers add products to the cart from the catalog, see how many products it holds,
  review it before checking out, and remove what they no longer want.

  Background:
    Given Maria has logged in as "standard_user"

  @smoke @critical
  Scenario: Adding a product updates the cart badge and the button
    When she adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1
    And the button of "Sauce Labs Backpack" should say "Remove"

  @critical
  Scenario: The cart shows every product added, with its price
    When she adds these products to the cart:
      | Sauce Labs Backpack               |
      | Sauce Labs Bike Light             |
      | Test.allTheThings() T-Shirt (Red) |
    And she opens the cart
    Then the cart badge should show 3
    And the cart should contain these products:
      | name                              | price |
      | Sauce Labs Backpack               | 29.99 |
      | Sauce Labs Bike Light             | 9.99  |
      | Test.allTheThings() T-Shirt (Red) | 15.99 |

  @high
  Scenario: Removing a product from the products page
    Given she adds "Sauce Labs Backpack" to the cart
    And she adds "Sauce Labs Onesie" to the cart
    When she removes "Sauce Labs Backpack" from the cart
    Then the cart badge should show 1
    And the button of "Sauce Labs Backpack" should say "Add to cart"

  @critical
  Scenario: Removing a product from the cart page
    Given she adds "Sauce Labs Backpack" to the cart
    And she adds "Sauce Labs Fleece Jacket" to the cart
    And she opens the cart
    When she removes "Sauce Labs Fleece Jacket" from the cart
    Then the cart should contain these products:
      | name                | price |
      | Sauce Labs Backpack | 29.99 |
    And the cart badge should show 1

  @high
  Scenario: The cart keeps its products while the customer keeps shopping
    Given she adds "Sauce Labs Bolt T-Shirt" to the cart
    And she opens the cart
    When she continues shopping
    And she adds "Sauce Labs Onesie" to the cart
    And she opens the cart
    Then the cart should contain these products:
      | name                    | price |
      | Sauce Labs Bolt T-Shirt | 15.99 |
      | Sauce Labs Onesie       | 7.99  |

  @medium
  Scenario: A new customer starts with an empty cart
    When she opens the cart
    Then the cart should be empty
    And the cart badge should not be shown

  # Known defect BUG-011: the buttons keep saying "Remove" after the reset
  @high @known-defect @BUG-011
  Scenario: Resetting the app state empties the cart and restores the buttons
    Given she adds "Sauce Labs Backpack" to the cart
    When she resets the app state
    Then the cart badge should not be shown
    And the button of "Sauce Labs Backpack" should say "Add to cart"

  # Known defect BUG-010: the cart is kept in the browser and logging out does not clear it
  @critical @known-defect @BUG-010
  Scenario: The cart of one customer is not shown to the next customer on the same browser
    Given she adds "Sauce Labs Backpack" to the cart
    And she logs out
    When she logs in as "visual_user"
    And she opens the cart
    Then the cart should be empty
