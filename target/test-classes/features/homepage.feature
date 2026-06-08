@regression @smoke @ui
Feature: Ashley Furniture Homepage Navigation and Core Functionality
  As a customer
  I want to navigate and interact with the Ashley Furniture website
  So that I can browse furniture and explore product categories

  Background:
    Given user is on the Ashley Furniture homepage
    And page is fully loaded

  @smoke @homepage
  Scenario: Verify homepage loads successfully
    Then homepage should display main banner
    And navigation menu should be visible
    And search functionality should be available
    And shopping cart icon should be displayed

  @smoke @navigation
  Scenario: Navigate to Living Room category
    When user clicks on Living Room category
    Then user should see Living Room products page
    And products should display correctly
    And product filters should be available

  @smoke @navigation
  Scenario: Navigate to Bedroom category
    When user clicks on Bedroom category
    Then user should see Bedroom products page
    And bedroom furniture items should be displayed

  @navigation
  Scenario: Navigate to Dining category
    When user clicks on Dining category
    Then user should see Dining products page
    And dining furniture items should be listed

  @navigation
  Scenario: Navigate to Sofas category
    When user clicks on Sofas category
    Then sofas should be displayed in product listing
    And sofa-specific filters should appear

  @navigation
  Scenario: Navigate to Sectionals category
    When user clicks on Sectionals category
    Then sectional products should be displayed
    And user can filter by size and color

  @ui @navigation
  Scenario: Access Sale section
    When user clicks on Sale section
    Then sale products should be displayed
    And discount prices should show
    And original price should be crossed out

  @ui @navigation
  Scenario: Access Clearance section
    When user clicks on Clearance section
    Then clearance items should display
    And clearance badge should be visible on products
    And limited quantity message should appear

  @ui @navigation
  Scenario: Store Locator is accessible from footer
    When user scrolls to footer
    And user clicks on Store Locator link
    Then Store Locator page should load
    And user should see store search functionality

  @ui @navigation
  Scenario: Help & Support is accessible
    When user clicks on Help & Support link in footer
    Then support page should display
    And customer service options should be visible

  @ui
  Scenario: Newsletter subscription with valid email
    When user scrolls to newsletter section
    And user enters email "customer@example.com" in newsletter field
    And user clicks Subscribe button
    Then subscription confirmation should display
    And success message should appear

  @ui @negative
  Scenario: Newsletter subscription with invalid email
    When user scrolls to newsletter section
    And user enters email "notanemail" in newsletter field
    And user clicks Subscribe button
    Then validation error should appear
    And email format error message should display
