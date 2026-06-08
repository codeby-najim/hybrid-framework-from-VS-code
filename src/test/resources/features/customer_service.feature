Feature: Customer Service and Newsletter
  As a customer
  I want to subscribe to newsletter and access customer service
  So that I can stay updated with promotions and get help when needed

  Scenario: User can subscribe to newsletter from homepage
    Given user is on the Ashley Furniture home page
    When user enters email "customer@example.com" in newsletter section
    And user clicks "Subscribe"
    Then subscription confirmation message should be displayed
    And user should receive confirmation email

  Scenario: Newsletter email validation
    Given user is on the Ashley Furniture home page
    When user enters invalid email "notanemail" in newsletter section
    And user clicks "Subscribe"
    Then validation error "Please enter a valid email" should be shown
    And subscription should not be completed

  Scenario: User can access FAQ
    Given user is on the Ashley Furniture home page
    When user clicks on "FAQ" link
    Then FAQ page should be displayed
    And common questions should be listed

  Scenario: User can access Store Locator
    Given user is on the Ashley Furniture home page
    When user clicks on "Store Locations" link
    Then Store Locator page should be displayed
    And user should see store addresses and phone numbers

  Scenario: User can access warranty information
    Given user is on the Ashley Furniture home page
    When user clicks on "Warranty Information" link
    Then Warranty page should be displayed

  Scenario: User can access return policy
    Given user is on the Ashley Furniture home page
    When user clicks on "Returns" link
    Then Returns Policy page should be displayed
    And return procedures should be explained

  Scenario: User can access shipping information
    Given user is on the Ashley Furniture home page
    When user clicks on "Shipping and Delivery" link
    Then Shipping page should be displayed
    And delivery timeframes should be shown
