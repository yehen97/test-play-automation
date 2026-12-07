@login
Feature: Login
  As a registered user
  I want to log in to the store
  So that I can browse products

  Background:
    Given the user is on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should see the "Products" page

  @regression
  Scenario Outline: Login fails with invalid credentials
    When the user logs in with username "<username>" and password "<password>"
    Then an error message "<error>" should be displayed

    Examples:
      | username        | password     | error                                     |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out.     |
      | invalid_user    | wrong_pass   | Username and password do not match        |
      |                 | secret_sauce | Username is required                      |
