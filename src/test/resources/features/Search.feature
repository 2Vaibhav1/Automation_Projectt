Feature: Product Search and Listing

  As a shopper on SauceDemo
  I want to log in and view the available products
  So that I can decide what to purchase

  Background:
    Given the user is on the SauceDemo login page

  Scenario: Successful login displays the products page
    When the user logs in with valid credentials
    Then the products page should be displayed
    And at least one product should be listed

  Scenario: Login fails with invalid credentials
    When the user logs in with username "invalid_user" and password "wrong_pass"
    Then an error message should be displayed
