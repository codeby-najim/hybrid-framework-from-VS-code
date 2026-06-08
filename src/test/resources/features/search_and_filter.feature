@regression @functional @ui
Feature: Product Search, Filtering and Sorting Functionality
  As a customer
  I want to search, filter, and sort products
  So that I can find the furniture that matches my preferences

  Background:
    Given user is on the Ashley Furniture homepage
    And page is fully loaded

  @smoke @search
  Scenario: Search for product by keyword
    When user enters "sofa" in the search box
    And user clicks search button
    Then search results should display
    And results should contain sofa products
    And total result count should be greater than zero

  @smoke @search
  Scenario: Search returns no results for invalid product
    When user enters "XYZNONEXISTENTPRODUCT12345" in search box
    And user clicks search button
    Then no results message should display
    And "No products found" message should show
    And "Try another search" suggestion should appear

  @filter @functional
  Scenario: Filter products by price range
    Given user is on product listing page for sofas
    When user sets minimum price filter to "$1000"
    And user sets maximum price filter to "$5000"
    And user applies filters
    Then filtered results should display
    And all products should be between $1000 and $5000
    And filter badge should show applied filter

  @filter @functional
  Scenario: Filter products by color
    Given user is on product listing page
    When user clicks on color filter "Black"
    Then only black products should display
    And product count should update
    And active filter should be highlighted

  @filter @functional
  Scenario: Filter products by material
    Given user is on product listing page
    When user selects material filter "Leather"
    Then only leather products should display
    And material filter badge should appear

  @filter @functional
  Scenario: Filter by style/collection
    Given user is on product listing page
    When user selects style filter "Modern"
    Then modern style products should display
    And product thumbnails should show modern design

  @sort @functional
  Scenario: Sort products by price ascending
    Given user has viewed product listing
    When user selects sort option "Price: Low to High"
    Then products should be sorted in ascending price order
    And lowest price product should appear first

  @sort @functional
  Scenario: Sort products by price descending
    Given user has viewed product listing
    When user selects sort option "Price: High to Low"
    Then products should be sorted in descending price order
    And highest price product should appear first

  @sort @functional
  Scenario: Sort by newest products
    Given user has viewed product listing
    When user selects sort option "Newest"
    Then newest products should appear first
    And most recent items should display at top

  @sort @functional
  Scenario: Sort by customer rating
    Given user has viewed product listing
    When user selects sort option "Highest Rated"
    Then products should be sorted by rating
    And highest rated items should appear first
    And rating stars should display correctly

  @filter @functional
  Scenario: Combine multiple filters
    Given user is on product listing page
    When user applies price filter "$2000" to "$8000"
    And user selects color "Gray"
    And user selects material "Fabric"
    Then results should match all filter criteria
    And all applied filters should show as badges

  @filter @negative
  Scenario: Clear all filters
    Given user has applied multiple filters
    When user clicks "Clear All Filters" button
    Then all filters should be removed
    And full product list should display again
    And filter badges should disappear

  @filter @functional
  Scenario: Filter by customer reviews
    Given user is on product listing page
    When user selects "4+ Stars" review filter
    Then only products with 4+ star ratings should display
    And review count should show for each product

  @ui @functional
  Scenario: Product pagination works correctly
    Given user is viewing search results
    When user clicks on "Next" page button
    Then next set of products should load
    And page number should update
    When user clicks "Previous"
    Then previous products should display
