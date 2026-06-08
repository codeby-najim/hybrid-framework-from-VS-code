Feature: Login Functionality

  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I click on the login button
    Then I should be redirected to the home page
    And I should see a welcome message

  Scenario: Unsuccessful login with invalid credentials
    Given I am on the login page
    When I enter invalid username and password
    And I click on the login button
    Then I should see an error message

  Scenario: Login page elements are displayed
    Given I am on the login page
    Then I should see the username field
    And I should see the password field
    And I should see the login button

  Scenario: Password field is hidden
    Given I am on the login page
    Then the password field should be hidden

  Scenario: Remember me checkbox functionality
    Given I am on the login page
    When I check the remember me checkbox
    Then the checkbox should be checked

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