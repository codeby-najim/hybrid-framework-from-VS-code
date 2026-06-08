@regression @functional @ui
Feature: Product Details Display and Wishlist Management
  As a customer
  I want to view detailed product information
  So that I can make informed purchase decisions

  Background:
    Given user is on the Ashley Furniture homepage
    And page is fully loaded

  @smoke @product
  Scenario: View product details page
    Given user is browsing Living Room products
    When user clicks on product "Modern Sectional Sofa"
    Then product details page should load
    And product title should display correctly
    And product price should show
    And product images should display
    And product rating should show

  @product @functional
  Scenario: Product images display with zoom functionality
    Given user is on product details page
    Then main product image should display
    And thumbnail images should show
    When user clicks on thumbnail image
    Then main image should update to selected thumbnail
    When user clicks on main image
    Then zoom modal should open
    And user should view enlarged image

  @product @functional
  Scenario: Product description and specifications display
    Given user is on product details page
    Then product title should be visible
    And product description should display
    And specification section should show:
      | Dimension      |
      | Material       |
      | Color options  |
      | Weight         |
      | Warranty       |

  @product @functional
  Scenario: Product color and size options available
    Given user is on product details page for sectional
    Then color selection options should display
    When user clicks color "Gray"
    Then color should be selected
    And product image should update to show gray version
    When user clicks color "Charcoal"
    Then product image should update
    And price might adjust if variant price differs

  @product @functional
  Scenario: Product availability status displays
    Given user is on product details page
    When product is in stock
    Then "In Stock" badge should display
    And "Add to Cart" button should be enabled
    When product is out of stock
    Then "Out of Stock" badge should display
    And "Add to Cart" button should be disabled
    And "Notify When Available" button should appear

  @product @functional
  Scenario: Related products display
    Given user is on product details page for sofa
    Then related products section should display
    And related items should show (e.g., ottoman, coffee table)
    When user clicks related product
    Then user should navigate to that product page

  @product @functional
  Scenario: Customer reviews section displays
    Given user is on product details page
    Then reviews section should display
    And average rating should show
    And review count should display
    And user should see individual customer reviews

  @product @functional
  Scenario: Add product to cart from details page
    Given user is on product details page
    When user selects color "Black"
    And user sets quantity to 1
    And user clicks "Add to Cart"
    Then product should add to cart
    And success notification should display
    And cart count should increase

  @product @functional
  Scenario: Add product to wishlist
    Given user is on product details page
    When user clicks heart icon or "Add to Wishlist"
    Then product should be saved to wishlist
    And heart icon should highlight
    And confirmation message should display

  @product @functional
  Scenario: Remove product from wishlist
    Given user has added product to wishlist
    And heart icon is highlighted
    When user clicks heart icon
    Then product should be removed from wishlist
    And heart icon should unhighlight
    And confirmation message should display

  @product @functional
  Scenario: View wishlist items
    Given user has added products to wishlist
    When user clicks Wishlist icon
    Then wishlist page should load
    And all saved products should display
    And wish count should match added items

  @product @functional
  Scenario: Empty wishlist message
    Given user has not added any wishlist items
    When user clicks Wishlist icon
    Then empty wishlist message should display
    And "Start Shopping" button should appear

  @product @functional
  Scenario: Remove item from wishlist page
    Given user is viewing wishlist with items
    When user clicks remove button on product
    Then product should be removed from wishlist
    And page should update
    And wishlist count should decrease

  @product @functional
  Scenario: Add wishlist item to cart
    Given user is viewing wishlist
    When user clicks "Add to Cart" on wishlist product
    Then product should be added to shopping cart
    And product should remain in wishlist

  @product @functional
  Scenario: Share wishlist functionality
    Given user is viewing wishlist
    When user clicks "Share Wishlist" button
    Then share options should appear
    And user should see social media sharing options
    And email sharing option should appear

  @product @functional
  Scenario: Compare products functionality
    Given user is browsing products page
    When user selects "Compare" checkbox for product A
    And user selects "Compare" checkbox for product B
    Then compare button should activate
    When user clicks "Compare"
    Then comparison page should load
    And products specifications should display side by side

  @product @negative
  Scenario: Out of stock product notification
    Given product is out of stock
    When user is viewing product details
    Then out of stock badge should display
    And "Notify Me When Available" option should appear
    When user enters email for notification
    Then email should be captured
    And confirmation should appear

  @product @functional
  Scenario: Product delivery information
    Given user is on product details page
    Then delivery information should display
    And estimated delivery date should show
    And shipping options should display
    And assembly information should show

  @product @functional
  Scenario: Financing options display
    Given user is on product details page for expensive item
    Then financing options should display
    And monthly payment options should show
    And "Learn More" about financing should appear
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