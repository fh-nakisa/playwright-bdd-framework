# =============================================================================
#  Feature  : Product Inventory Management
#  App      : SauceDemo (https://www.saucedemo.com)
#  Author   :  Farhan Hameed
#  Tags     : @inventory @smoke @regression
# =============================================================================

@inventory
Feature: Product Inventory Management

  As a logged-in user
  I want to browse, filter, and add products to my cart
  So that I can purchase items I need

  Background:
    Given I am logged in as a standard user
    And I am on the inventory page

  # ─────────────────── SMOKE ───────────────────────────────────────

  @smoke
  Scenario: Inventory page loads with correct title and all products
    Then the inventory page title should be "Products"
    And the total product count should be 6

  @smoke
  Scenario: Add a single product to the cart
    When I add "Sauce Labs Backpack" to the cart
    Then the cart badge count should be 1

  # ─────────────────── CART MANAGEMENT ────────────────────────────

  @regression
  Scenario: Add multiple products to the cart
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    And I add "Sauce Labs Bolt T-Shirt" to the cart
    Then the cart badge count should be 3

  @regression
  Scenario: Remove a product from the inventory page after adding it
    When I add "Sauce Labs Backpack" to the cart
    Then the cart badge count should be 1
    When I remove "Sauce Labs Backpack" from the cart via inventory
    Then the cart badge should not be visible

  @regression
  Scenario: Cart badge reflects correct count after multiple add and remove operations
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Fleece Jacket" to the cart
    Then the cart badge count should be 2
    When I remove "Sauce Labs Backpack" from the cart via inventory
    Then the cart badge count should be 1

  # ─────────────────── SORTING ─────────────────────────────────────

  @regression
  Scenario: Sort products by Name A to Z
    When I sort the products by "Name (A to Z)"
    Then the products should be sorted alphabetically A to Z

  @regression
  Scenario: Sort products by Name Z to A
    When I sort the products by "Name (Z to A)"
    Then the products should be sorted alphabetically Z to A

  @regression
  Scenario: Sort products by Price low to high
    When I sort the products by "Price (low to high)"
    Then the products should be sorted by price low to high

  @regression
  Scenario: Sort products by Price high to low
    When I sort the products by "Price (high to low)"
    Then the products should be sorted by price high to low

  # ─────────────────── NAVIGATION ──────────────────────────────────

  @regression
  Scenario: Navigate to cart page from inventory
    When I add "Sauce Labs Backpack" to the cart
    And I navigate to the shopping cart
    Then the cart should contain "Sauce Labs Backpack"

  @regression
  Scenario: Verify all expected products are displayed
    Then the product "Sauce Labs Backpack" should be visible on the page
    And the product "Sauce Labs Bike Light" should be visible on the page
    And the product "Sauce Labs Fleece Jacket" should be visible on the page
    And the product "Sauce Labs Onesie" should be visible on the page
