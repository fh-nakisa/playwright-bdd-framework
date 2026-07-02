# =============================================================================
#  Feature  : User Authentication — Login
#  App      : SauceDemo (https://www.saucedemo.com)
#  Author   :  Farhan Hameed
#  Tags     : @login @smoke @regression
# =============================================================================

@login
Feature: User Authentication — Login

  As a registered user
  I want to be able to login to the application
  So that I can access the product inventory

  Background:
    Given I am on the login page

  # ─────────────────── POSITIVE SCENARIOS ─────────────────────────

  @smoke @critical
  Scenario: Successful login with valid standard user credentials
    When I login with valid credentials
    Then I should be redirected to the inventory page
    And the inventory page title should be "Products"

  @smoke
  Scenario Outline: Login with valid credentials for different user types
    When I login with username "<username>" and password "<password>"
    Then I should be redirected to the inventory page

    Examples:
      | username                | password     |
      | standard_user           | secret_sauce |
      | performance_glitch_user | secret_sauce |

  # ─────────────────── NEGATIVE SCENARIOS ─────────────────────────

  @regression
  Scenario: Login with invalid credentials shows error message
    When I login with username "invalid_user" and password "wrong_password"
    Then I should see an error message "Username and password do not match"
    And I should remain on the login page

  @regression
  Scenario: Login with locked out user account
    When I login with username "locked_out_user" and password "secret_sauce"
    Then I should see an error message "Sorry, this user has been locked out"
    And I should remain on the login page

  @regression
  Scenario: Login attempt without entering any credentials
    When I submit the login form without entering any credentials
    Then I should see an error message "Username is required"
    And I should remain on the login page

  @regression
  Scenario: Login attempt with username only — no password
    When I enter username "standard_user"
    And I submit the login form without entering a password
    Then I should see an error message "Password is required"

  @regression
  Scenario: Login attempt with empty username
    When I enter username ""
    And I enter password "secret_sauce"
    And I click the login button
    Then I should see an error message "Username is required"

  # ─────────────────── UI VALIDATION ───────────────────────────────

  @regression
  Scenario: Login page displays all required UI elements
    Then the login page should display all required elements

  @regression
  Scenario: Login page has correct title
    Then the page title should be "Swag Labs"
