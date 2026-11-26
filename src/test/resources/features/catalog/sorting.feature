@catalog @sorting
Feature: Sorting products
  Customers can sort the catalog by name or by price, in both directions.

  Background:
    Given Maria has logged in as "standard_user"

  @smoke @high
  Scenario Outline: Products can be sorted by <order>
    When she sorts the products by <order>
    Then the products should be listed by <order>

    Examples:
      | order             |
      | name A to Z       |
      | name Z to A       |
      | price low to high |
      | price high to low |
