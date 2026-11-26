@authentication
Feature: Login
  Only customers with a valid, active account can enter the store.
  The demo users and their shared password are listed on the login page.

  Background:
    Given Maria is on the store login page

  @smoke @critical
  Scenario: A standard user logs in
    When she logs in as "standard_user"
    Then she should see the products page

  @high
  Scenario Outline: Every active demo user can log in: <username>
    When she logs in as "<username>"
    Then she should see the products page

    Examples:
      | username                |
      | problem_user            |
      | performance_glitch_user |
      | error_user              |
      | visual_user             |

  @smoke @critical
  Scenario: A locked-out user cannot log in
    When she logs in as "locked_out_user"
    Then she should see the error "Epic sadface: Sorry, this user has been locked out."

  @critical
  Scenario Outline: Login is rejected: <case>
    When she logs in with username "<username>" and password "<password>"
    Then she should see the error "<message>"

    Examples:
      | case               | username      | password     | message                                                                   |
      | wrong password     | standard_user | wrong_sauce  | Epic sadface: Username and password do not match any user in this service |
      | unknown username   | unknown_user  | secret_sauce | Epic sadface: Username and password do not match any user in this service |
      | empty username     |               | secret_sauce | Epic sadface: Username is required                                        |
      | empty password     | standard_user |              | Epic sadface: Password is required                                        |
      | both fields empty  |               |              | Epic sadface: Username is required                                        |
      | username case      | Standard_User | secret_sauce | Epic sadface: Username and password do not match any user in this service |
