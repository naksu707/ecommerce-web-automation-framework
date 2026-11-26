@authentication
Feature: Logout and protected pages
  The store pages are only available to a customer who is logged in.

  @smoke @critical
  Scenario: A logged-in customer logs out
    Given Maria has logged in as "standard_user"
    When she logs out
    Then she should see the login form

  @critical
  Scenario: The products page is not available after logging out
    Given Maria has logged in as "standard_user"
    When she logs out
    And she opens the products page by its address
    Then she should see the error "Epic sadface: You can only access '/inventory.html' when you are logged in."

  @critical
  Scenario: The products page is not available without logging in
    Given Maria is on the store login page
    When she opens the products page by its address
    Then she should see the error "Epic sadface: You can only access '/inventory.html' when you are logged in."
