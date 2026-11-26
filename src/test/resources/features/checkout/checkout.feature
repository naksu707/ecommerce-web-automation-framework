@checkout
Feature: Checkout
  Customers give their details, review the order with its totals and place it.
  Tax is 8% of the item total.

  Background:
    Given Maria has logged in as "standard_user"

  @smoke @critical
  Scenario: A customer buys one product
    Given she has these products in the cart:
      | Sauce Labs Backpack |
    When she starts the checkout
    And she enters valid customer details
    Then the order should list these products:
      | name                |
      | Sauce Labs Backpack |
    And the order should show "Item total: $29.99", "Tax: $2.40" and "Total: $32.39"
    When she finishes the order
    Then she should see the order confirmation "Thank you for your order!"
    And the cart badge should not be shown

  @critical
  Scenario: The order totals add up for several products
    Given she has these products in the cart:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    When she starts the checkout
    And she enters valid customer details
    Then the order should show "Item total: $55.97", "Tax: $4.48" and "Total: $60.45"
    And the order totals should add up

  @high
  Scenario Outline: Every customer detail is required: <case>
    Given she has these products in the cart:
      | Sauce Labs Onesie |
    When she starts the checkout
    And she enters the customer details "<first>", "<last>" and "<postal>"
    Then she should see the checkout error "<message>"

    Examples:
      | case                | first | last   | postal | message                        |
      | missing first name  |       | Ospina | 76001  | Error: First Name is required  |
      | missing last name   | Maria |        | 76001  | Error: Last Name is required   |
      | missing postal code | Maria | Ospina |        | Error: Postal Code is required |
      | all fields missing  |       |        |        | Error: First Name is required  |

  @medium
  Scenario: Cancelling on the information step returns to the cart with its products
    Given she has these products in the cart:
      | Sauce Labs Onesie |
    And she starts the checkout
    When she cancels the checkout on the information step
    Then the cart should contain these products:
      | name              | price |
      | Sauce Labs Onesie | 7.99  |

  @medium
  Scenario: Cancelling on the overview returns to the products and keeps the cart
    Given she has these products in the cart:
      | Sauce Labs Onesie |
    And she starts the checkout
    And she enters valid customer details
    When she cancels the checkout on the overview
    Then she should see the products page
    And the cart badge should show 1

  @medium
  Scenario: After the order, "Back Home" returns to the products with an empty cart
    When she buys "Sauce Labs Bike Light" with valid customer details
    And she goes back home
    Then she should see the products page
    And the cart badge should not be shown

  # Known defect BUG-014: the form only checks that the fields are not empty
  @high @known-defect @BUG-014
  Scenario: Customer details made only of spaces are rejected
    Given she has these products in the cart:
      | Sauce Labs Onesie |
    When she starts the checkout
    And she enters the customer details "   ", "   " and "   "
    Then she should see the checkout error "Error: First Name is required"

  # Known defect BUG-015: the item total is not rounded, so it shows floating-point noise
  @high @known-defect @BUG-015
  Scenario: The item total is shown with two decimals
    Given she has these products in the cart:
      | Sauce Labs Bike Light    |
      | Sauce Labs Fleece Jacket |
    When she starts the checkout
    And she enters valid customer details
    Then the order should show "Item total: $59.98", "Tax: $4.80" and "Total: $64.78"
