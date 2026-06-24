Feature: Cart and Checkout Booking Flow

  As a shopper on SauceDemo
  I want to add a product to my cart and complete checkout
  So that I can successfully place an order

  Background:
    Given the user is logged in to SauceDemo

  Scenario: Complete end-to-end booking flow
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1 item
    When the user opens the cart
    Then the cart page should display "Sauce Labs Backpack"
    When the user proceeds to checkout
    And the user fills in shipping details "Vaibhav" "Singh" "201010"
    Then the order overview should display the item total, tax, and order total
    When the user finishes the order
    Then the order confirmation message should be displayed
    When the user returns to the products page
    Then the products page should be displayed
