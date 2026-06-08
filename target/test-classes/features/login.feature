Feature: User Login and Authentication
  As a customer
  I want to login to my account
  So that I can access my orders and saved preferences

  Background:
    Given user is on the login page

  Scenario: User can login with valid credentials
    When user enters email "customer@example.com"
    And user enters password "Password123"
    And user clicks "Sign In" button
    Then user should be logged in successfully
    And user account page should be displayed

  Scenario: Login fails with invalid credentials
    When user enters email "invalid@example.com"
    And user enters password "WrongPassword"
    And user clicks "Sign In" button
    Then error message "Invalid credentials" should be displayed
    And user should remain on login page

  Scenario: User can use Remember Me option
    When user enters email "customer@example.com"
    And user enters password "Password123"
    And user checks "Remember Me" checkbox
    And user clicks "Sign In" button
    Then user should be logged in successfully

  Scenario: User can reset password
    When user clicks "Forgot Password" link
    Then password reset page should be displayed
    When user enters email "customer@example.com"
    And user clicks "Reset Password"
    Then password reset confirmation message should be displayed

  Scenario: User can create new account
    When user clicks "Create Account" link
    Then user registration page should be displayed

  Scenario: Login validation errors
    When user clicks "Sign In" without entering credentials
    Then validation error messages should be displayed
    And "Email is required" message should be shown

  Scenario: Login button is disabled when fields are empty
    Given I am on the login page
    Then the login button should be disabled

  Scenario: Login with empty username
    Given I am on the login page
    When I enter an empty username and a valid password
    And I click on the login button
    Then I should see an error message

  Scenario: Login with empty password
    Given I am on the login page
    When I enter a valid username and an empty password
    And I click on the login button
    Then I should see an error message

  Scenario: Logout functionality
    Given I am logged in
    When I click on the logout button
    Then I should be redirected to the login page

  Scenario: Redirect to login page when session expires
    Given I am logged in
    When my session expires
    Then I should be redirected to the login page