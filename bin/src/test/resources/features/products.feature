Feature: Product Functionality

  Scenario: User adds a product to the cart
    Given the user is on the home page
    When the user selects a product
    And the user adds the product to the cart
    Then the product should be added to the cart successfully

  Scenario: User views product details
    Given the user is on the home page
    When the user selects a product
    Then the user should see the product details

  Scenario: User searches for a product
    Given the user is on the home page
    When the user enters a product name in the search bar
    And the user clicks the search button
    Then the user should see the search results

  Scenario: User filters products by category
    Given the user is on the home page
    When the user selects a category from the filter options
    Then the user should see products belonging to that category

  Scenario: User sorts products by price
    Given the user is on the home page
    When the user selects the "Sort by Price" option
    Then the products should be sorted by price

  Scenario: User adds multiple products to the cart
    Given the user is on the home page
    When the user selects multiple products
    And the user adds them to the cart
    Then all selected products should be added to the cart

  Scenario: User removes a product from the cart
    Given the user has added a product to the cart
    When the user removes the product from the cart
    Then the product should no longer be in the cart

  Scenario: User checks product availability
    Given the user is on the product details page
    When the user checks the availability status
    Then the user should see the availability information

  Scenario: User views related products
    Given the user is on the product details page
    When the user scrolls to the related products section
    Then the user should see a list of related products

  Scenario: User navigates back to the home page
    Given the user is on the product details page
    When the user clicks the home button
    Then the user should be redirected to the home page