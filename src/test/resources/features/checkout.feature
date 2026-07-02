# =============================================================================
#  Feature  : End-to-End Checkout Flow
#  App      : SauceDemo (https://www.saucedemo.com)
#  Author   :  Farhan Hameed
#  Tags     : @checkout @smoke @regression
# =============================================================================

@checkout
Feature: End-to-End Checkout Flow

  As a logged-in user
  I want to add products to my cart and complete the checkout process
  So that I can successfully place an order

  Background:
    Given I am logged in as a standard user
    And I am on the inventory page

  # ─────────────────── SMOKE ───────────────────────────────────────

  @smoke @critical @e2e
  Scenario: Complete purchase of a single product — happy path
    When I add "Sauce Labs Backpack" to the cart
    And I navigate to the shopping cart
    Then the cart should contain "Sauce Labs Backpack"
    When I proceed to checkout
    And I enter checkout information with first name "John" last name "Doe" and postal code "10001"
    And I click continue on the checkout form
    Then I should see the order summary
    And the order total should be displayed
    When I complete the order by clicking Finish
    Then the order should be placed successfully

  # ─────────────────── MULTI-PRODUCT CHECKOUT ──────────────────────

  @regression @e2e
  Scenario: Complete purchase of multiple products
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    And I add "Sauce Labs Bolt T-Shirt" to the cart
    And I navigate to the shopping cart
    Then the cart should have 3 item(s)
    When I proceed to checkout
    And I proceed through checkout with details "Jane" "Smith" "SW1A 1AA"
    Then I should see the order summary
    When I complete the order by clicking Finish
    Then the order should be placed successfully

  # ─────────────────── CART VALIDATION ─────────────────────────────

  @regression
  Scenario: Remove item from cart before checkout
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Fleece Jacket" to the cart
    And I navigate to the shopping cart
    Then the cart should have 2 item(s)
    When I remove "Sauce Labs Backpack" from the cart
    Then the cart should have 1 item(s)
    And the cart should contain "Sauce Labs Fleece Jacket"

  # ─────────────────── CHECKOUT VALIDATION ─────────────────────────

  @regression
  Scenario: Checkout fails when First Name is missing
    When I add "Sauce Labs Backpack" to the cart
    And I navigate to the shopping cart
    And I proceed to checkout
    And I enter checkout information with first name "" last name "Doe" and postal code "10001"
    And I click continue on the checkout form
    Then I should see a checkout error "First Name is required"

  @regression
  Scenario: Checkout fails when Last Name is missing
    When I add "Sauce Labs Backpack" to the cart
    And I navigate to the shopping cart
    And I proceed to checkout
    And I enter checkout information with first name "John" last name "" and postal code "10001"
    And I click continue on the checkout form
    Then I should see a checkout error "Last Name is required"

  @regression
  Scenario: Checkout fails when Postal Code is missing
    When I add "Sauce Labs Backpack" to the cart
    And I navigate to the shopping cart
    And I proceed to checkout
    And I enter checkout information with first name "John" last name "Doe" and postal code ""
    And I click continue on the checkout form
    Then I should see a checkout error "Postal Code is required"

  # ─────────────────── DATA DRIVEN ─────────────────────────────────

  @regression
  Scenario Outline: Complete checkout with various customer details
    When I add "<product>" to the cart
    And I navigate to the shopping cart
    And I proceed to checkout
    And I proceed through checkout with details "<firstName>" "<lastName>" "<postalCode>"
    Then I should see the order summary
    When I complete the order by clicking Finish
    Then the order should be placed successfully

    Examples:
      | product                  | firstName | lastName | postalCode |
      | Sauce Labs Backpack      | Ahmed     | Khan     | 54000      |
      | Sauce Labs Bike Light    | Sara      | Ali      | 75500      |
      | Sauce Labs Fleece Jacket | Omar      | Sheikh   | 44000      |
