Feature: Product Sorting and Filtering

  As a shopper on SauceDemo
  I want to sort the product listing
  So that I can find products in my preferred order

  Background:
    Given the user is logged in to SauceDemo

  Scenario: Sort products by price low to high
    When the user sorts products by "lohi"
    Then the products should be displayed in ascending price order

  Scenario: Sort products by name A to Z
    When the user sorts products by "az"
    Then the products should be displayed in alphabetical order
