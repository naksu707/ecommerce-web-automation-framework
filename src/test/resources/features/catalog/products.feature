@catalog
Feature: Product catalog
  After logging in, customers see every product of the store with its price,
  and can open each product to read its details.

  Background:
    Given Maria has logged in as "standard_user"

  @smoke @critical
  Scenario: The catalog shows every product with its price
    Then she should see these products and prices:
      | name                              | price |
      | Sauce Labs Backpack               | 29.99 |
      | Sauce Labs Bike Light             | 9.99  |
      | Sauce Labs Bolt T-Shirt           | 15.99 |
      | Sauce Labs Fleece Jacket          | 49.99 |
      | Sauce Labs Onesie                 | 7.99  |
      | Test.allTheThings() T-Shirt (Red) | 15.99 |

  @high
  Scenario: Products are listed by name from A to Z by default
    Then the products should be listed by name A to Z

  @critical
  Scenario Outline: The details page shows the product that was opened: <name>
    When she opens the product "<name>"
    Then she should see the details of "<name>" with the price "<price>"

    Examples:
      | name                              | price  |
      | Sauce Labs Backpack               | $29.99 |
      | Sauce Labs Fleece Jacket          | $49.99 |
      | Test.allTheThings() T-Shirt (Red) | $15.99 |

  @medium
  Scenario: A customer goes back from a product to the catalog
    Given she opens the product "Sauce Labs Onesie"
    When she goes back to the products
    Then she should see the products page

  @high
  Scenario: Every product shows its own image
    Then every product should show its own image
